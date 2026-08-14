package com.example.ui

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class PatronViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = PatronRepository(application.applicationContext)
    private val prefs = application.getSharedPreferences("patron_prefs", Context.MODE_PRIVATE)

    // Age Gating & Onboarding
    private val _isAgeVerified = MutableStateFlow(prefs.getBoolean("age_verified", false))
    val isAgeVerified: StateFlow<Boolean> = _isAgeVerified.asStateFlow()

    // App Localisation State ("es" for es-MX, "en" for en-US)
    private val _currentLanguage = MutableStateFlow(prefs.getString("app_lang", "es") ?: "es")
    val currentLanguage: StateFlow<String> = _currentLanguage.asStateFlow()

    // Navigation state
    private val _currentTab = MutableStateFlow(Tab.INICIO)
    val currentTab: StateFlow<Tab> = _currentTab.asStateFlow()

    // Dynamic Database Content
    val products = repository.getAllProducts().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    val cocktails = repository.getAllCocktails().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    val experiences = repository.getAllExperiences().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    val reservations = repository.getAllReservations().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    val venues = repository.getAllVenues().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    val favorites = repository.getAllFavorites().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    val tastingNotes = repository.getAllTastingNotes().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    // Selected product for the "Digital Bottle Experience"
    private val _selectedProductId = MutableStateFlow("silver")
    val selectedProductId: StateFlow<String> = _selectedProductId.asStateFlow()

    private val _bottleRotationAngle = MutableStateFlow(0f)
    val bottleRotationAngle: StateFlow<Float> = _bottleRotationAngle.asStateFlow()

    // Selected Agave Process step (0 to 7)
    private val _selectedProcessStep = MutableStateFlow(0)
    val selectedProcessStep: StateFlow<Int> = _selectedProcessStep.asStateFlow()

    // Selected Jalisco Map Hotspot ID
    private val _selectedMapHotspot = MutableStateFlow<String?>("distillery")
    val selectedMapHotspot: StateFlow<String?> = _selectedMapHotspot.asStateFlow()

    // Cocktail Engine Filters
    private val _selectedProfile = MutableStateFlow<String?>(null)
    val selectedProfile: StateFlow<String?> = _selectedProfile.asStateFlow()

    private val _selectedIngredients = MutableStateFlow<Set<String>>(emptySet())
    val selectedIngredients: StateFlow<Set<String>> = _selectedIngredients.asStateFlow()

    // Bar Mode State
    private val _isBarMode = MutableStateFlow(false)
    val isBarMode: StateFlow<Boolean> = _isBarMode.asStateFlow()

    private val _batchMultiplier = MutableStateFlow(1)
    val batchMultiplier: StateFlow<Int> = _batchMultiplier.asStateFlow()

    // Simulated AR state
    private val _isArCameraActive = MutableStateFlow(false)
    val isArCameraActive: StateFlow<Boolean> = _isArCameraActive.asStateFlow()

    private val _arDetectedTarget = MutableStateFlow<ArTarget?>(null)
    val arDetectedTarget: StateFlow<ArTarget?> = _arDetectedTarget.asStateFlow()

    // User Location Permission State
    private val _locationPermissionGranted = MutableStateFlow(false)
    val locationPermissionGranted: StateFlow<Boolean> = _locationPermissionGranted.asStateFlow()

    init {
        // Automatically default selected product to the first loaded product when available
        viewModelScope.launch {
            products.collect { list ->
                if (list.isNotEmpty() && _selectedProductId.value.isEmpty()) {
                    _selectedProductId.value = list.first().id
                }
            }
        }
    }

    // Actions
    fun verifyAge(verified: Boolean) {
        prefs.edit().putBoolean("age_verified", verified).apply()
        _isAgeVerified.value = verified
    }

    fun setLanguage(lang: String) {
        prefs.edit().putString("app_lang", lang).apply()
        _currentLanguage.value = lang
    }

    fun setTab(tab: Tab) {
        _currentTab.value = tab
    }

    fun selectProduct(id: String) {
        _selectedProductId.value = id
        _bottleRotationAngle.value = 0f
    }

    fun rotateBottle(delta: Float) {
        _bottleRotationAngle.value = (_bottleRotationAngle.value + delta) % 360f
        if (_bottleRotationAngle.value < 0f) {
            _bottleRotationAngle.value += 360f
        }
    }

    fun selectProcessStep(step: Int) {
        if (step in 0..7) {
            _selectedProcessStep.value = step
        }
    }

    fun selectMapHotspot(hotspotId: String?) {
        _selectedMapHotspot.value = hotspotId
    }

    fun toggleProfileFilter(profile: String) {
        if (_selectedProfile.value == profile) {
            _selectedProfile.value = null
        } else {
            _selectedProfile.value = profile
        }
    }

    fun toggleIngredientFilter(ingredient: String) {
        val current = _selectedIngredients.value
        if (current.contains(ingredient)) {
            _selectedIngredients.value = current - ingredient
        } else {
            _selectedIngredients.value = current + ingredient
        }
    }

    fun clearCocktailFilters() {
        _selectedProfile.value = null
        _selectedIngredients.value = emptySet()
    }

    fun setBarMode(enabled: Boolean) {
        _isBarMode.value = enabled
    }

    fun setBatchMultiplier(multiplier: Int) {
        if (multiplier in 1..50) {
            _batchMultiplier.value = multiplier
        }
    }

    fun setArCameraActive(active: Boolean) {
        _isArCameraActive.value = active
        if (!active) {
            _arDetectedTarget.value = null
        }
    }

    fun detectArTarget(target: ArTarget?) {
        _arDetectedTarget.value = target
    }

    fun setLocationPermissionGranted(granted: Boolean) {
        _locationPermissionGranted.value = granted
    }

    // Toggle favorite
    fun toggleFavorite(itemId: String, type: String) {
        viewModelScope.launch {
            val isFav = repository.isFavorite(itemId).firstOrNull() ?: false
            if (isFav) {
                repository.removeFavorite(itemId)
            } else {
                repository.addFavorite(itemId, type)
            }
        }
    }

    fun isItemFavorite(itemId: String): Flow<Boolean> {
        return repository.isFavorite(itemId)
    }

    // Save tasting notes
    fun saveTastingNote(
        tequilaId: String,
        tequilaName: String,
        rating: Int,
        color: String,
        aroma: String,
        palate: String,
        finish: String,
        notes: String
    ) {
        viewModelScope.launch {
            val note = TastingNoteEntity(
                tequilaId = tequilaId,
                tequilaName = tequilaName,
                rating = rating,
                color = color,
                aroma = aroma,
                palate = palate,
                finish = finish,
                notes = notes
            )
            repository.saveTastingNote(note)
        }
    }

    fun deleteTastingNote(note: TastingNoteEntity) {
        viewModelScope.launch {
            repository.deleteTastingNote(note)
        }
    }

    // Save Reservation
    fun bookExperience(
        experienceId: String,
        experienceName: String,
        date: String,
        time: String,
        name: String,
        email: String,
        quantity: Int
    ) {
        viewModelScope.launch {
            val reservation = ReservationEntity(
                experienceId = experienceId,
                experienceName = experienceName,
                date = date,
                time = time,
                name = name,
                email = email,
                quantity = quantity
            )
            repository.saveReservation(reservation)
        }
    }

    // Local CMS management simulation
    fun addOrUpdateProduct(product: ProductEntity) {
        viewModelScope.launch {
            repository.updateProduct(product)
        }
    }

    fun addOrUpdateCocktail(cocktail: CocktailEntity) {
        viewModelScope.launch {
            repository.updateCocktail(cocktail)
        }
    }

    enum class Tab {
        INICIO, TEQUILA, CÓCTELES, DESTILERÍA, EXPERIENCIAS, MI_PATRÓN
    }

    enum class ArTarget {
        AGAVE, BOTTLE, COCKTAIL
    }
}

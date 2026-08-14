package com.example.data

import android.content.Context
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PatronRepository(context: Context) {
    private val db = AppDatabase.getDatabase(context)
    private val productDao = db.productDao()
    private val cocktailDao = db.cocktailDao()
    private val tastingNoteDao = db.tastingNoteDao()
    private val experienceDao = db.experienceDao()
    private val reservationDao = db.reservationDao()
    private val venueDao = db.venueDao()
    private val favoriteDao = db.favoriteDao()

    init {
        // Safe asynchronous seed of local database
        CoroutineScope(Dispatchers.IO).launch {
            seedDatabaseIfEmpty()
        }
    }

    private suspend fun seedDatabaseIfEmpty() {
        val products = productDao.getAllProducts().firstOrNull()
        if (products.isNullOrEmpty()) {
            productDao.insertProducts(AppDatabase.getPreloadedProducts())
            cocktailDao.insertCocktails(AppDatabase.getPreloadedCocktails())
            experienceDao.insertExperiences(AppDatabase.getPreloadedExperiences())
            venueDao.insertVenues(AppDatabase.getPreloadedVenues())
        }
    }

    // Products
    fun getAllProducts(): Flow<List<ProductEntity>> = productDao.getAllProducts()
    fun getProductsByCategory(category: String): Flow<List<ProductEntity>> = productDao.getProductsByCategory(category)
    suspend fun getProductById(id: String): ProductEntity? = withContext(Dispatchers.IO) {
        productDao.getProductById(id)
    }

    // Cocktails
    fun getAllCocktails(): Flow<List<CocktailEntity>> = cocktailDao.getAllCocktails()
    suspend fun getCocktailById(id: String): CocktailEntity? = withContext(Dispatchers.IO) {
        cocktailDao.getCocktailById(id)
    }

    // Tasting Notes
    fun getAllTastingNotes(): Flow<List<TastingNoteEntity>> = tastingNoteDao.getAllTastingNotes()
    suspend fun saveTastingNote(note: TastingNoteEntity) = withContext(Dispatchers.IO) {
        tastingNoteDao.insertTastingNote(note)
    }
    suspend fun deleteTastingNote(note: TastingNoteEntity) = withContext(Dispatchers.IO) {
        tastingNoteDao.deleteTastingNote(note)
    }

    // Experiences
    fun getAllExperiences(): Flow<List<ExperienceEntity>> = experienceDao.getAllExperiences()

    // Reservations
    fun getAllReservations(): Flow<List<ReservationEntity>> = reservationDao.getAllReservations()
    suspend fun saveReservation(reservation: ReservationEntity) = withContext(Dispatchers.IO) {
        reservationDao.insertReservation(reservation)
    }

    // Venues
    fun getAllVenues(): Flow<List<VenueEntity>> = venueDao.getAllVenues()

    // Favorites
    fun getAllFavorites(): Flow<List<FavoriteEntity>> = favoriteDao.getAllFavorites()
    fun isFavorite(itemId: String): Flow<Boolean> = favoriteDao.isFavorite(itemId)
    suspend fun addFavorite(itemId: String, type: String) = withContext(Dispatchers.IO) {
        favoriteDao.addFavorite(FavoriteEntity(itemId = itemId, type = type))
    }
    suspend fun removeFavorite(itemId: String) = withContext(Dispatchers.IO) {
        favoriteDao.removeFavorite(itemId)
    }

    // Dynamic CMS Update simulation (allows local updates)
    suspend fun updateProduct(product: ProductEntity) = withContext(Dispatchers.IO) {
        productDao.insertProducts(listOf(product))
    }
    suspend fun updateCocktail(cocktail: CocktailEntity) = withContext(Dispatchers.IO) {
        cocktailDao.insertCocktails(listOf(cocktail))
    }
}

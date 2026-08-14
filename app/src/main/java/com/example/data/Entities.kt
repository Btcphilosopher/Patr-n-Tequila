package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey val id: String,
    val name: String,
    val category: String, // BLANCO, REPOSADO, ANEJO, CRISTALINO, ESPECIAL
    val imageResName: String,
    val descriptionEs: String,
    val descriptionEn: String,
    val aromaEs: String,
    val aromaEn: String,
    val palateEs: String,
    val palateEn: String,
    val finishEs: String,
    val finishEn: String,
    val productionEs: String,
    val productionEn: String,
    val suggestedServeEs: String,
    val suggestedServeEn: String,
    val foodPairingEs: String,
    val foodPairingEn: String,
    val provenanceEs: String,
    val provenanceEn: String,
    val alcoholContent: String = "40%"
)

@Entity(tableName = "cocktails")
data class CocktailEntity(
    @PrimaryKey val id: String,
    val name: String,
    val profiles: String, // comma-separated: DULCE, CITRICO, FRESCO, SECO, AHUMADO, INTENSO
    val ingredientsList: String, // comma-separated: LIMON, TORONJA, NARANJA, AGAVE, CHILE, MENTA, JENGIBRE
    val descriptionEs: String,
    val descriptionEn: String,
    val timeEs: String,
    val timeEn: String,
    val difficultyEs: String,
    val difficultyEn: String,
    val ingredientsEs: String, // Bullet points or multiline
    val ingredientsEn: String,
    val preparationEs: String, // Multiline steps
    val preparationEn: String,
    val glasswareEs: String,
    val glasswareEn: String,
    val garnishEs: String,
    val garnishEn: String,
    val imageResName: String = "",
    val isBarMode: Boolean = false
)

@Entity(tableName = "tasting_notes")
data class TastingNoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val tequilaId: String,
    val tequilaName: String,
    val rating: Int,
    val color: String,
    val aroma: String,
    val palate: String,
    val finish: String,
    val notes: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "experiences")
data class ExperienceEntity(
    @PrimaryKey val id: String,
    val nameEs: String,
    val nameEn: String,
    val descriptionEs: String,
    val descriptionEn: String,
    val imageResName: String,
    val date: String,
    val locationEs: String,
    val locationEn: String,
    val durationEs: String,
    val durationEn: String,
    val priceEs: String,
    val priceEn: String,
    val availableSlots: Int
)

@Entity(tableName = "reservations")
data class ReservationEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val experienceId: String,
    val experienceName: String,
    val date: String,
    val time: String,
    val name: String,
    val email: String,
    val quantity: Int,
    val statusEs: String = "Confirmada",
    val statusEn: String = "Confirmed",
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "venues")
data class VenueEntity(
    @PrimaryKey val id: String,
    val name: String,
    val typeEs: String, // Bar de cócteles, Restaurante, Boutique
    val typeEn: String,
    val address: String,
    val lat: Double,
    val lng: Double,
    val phone: String,
    val distance: String = "1.2 km"
)

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey val itemId: String, // product or cocktail ID
    val type: String, // PRODUCT or COCKTAIL
    val timestamp: Long = System.currentTimeMillis()
)

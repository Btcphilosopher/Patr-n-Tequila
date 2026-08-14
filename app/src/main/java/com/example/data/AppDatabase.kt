package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        ProductEntity::class,
        CocktailEntity::class,
        TastingNoteEntity::class,
        ExperienceEntity::class,
        ReservationEntity::class,
        VenueEntity::class,
        FavoriteEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun cocktailDao(): CocktailDao
    abstract fun tastingNoteDao(): TastingNoteDao
    abstract fun experienceDao(): ExperienceDao
    abstract fun reservationDao(): ReservationDao
    abstract fun venueDao(): VenueDao
    abstract fun favoriteDao(): FavoriteDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "patron_luxury_db"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }

        // Helper to get pre-populated data if DB is empty
        fun getPreloadedProducts(): List<ProductEntity> {
            return listOf(
                ProductEntity(
                    id = "silver",
                    name = "Patrón Silver",
                    category = "BLANCO",
                    imageResName = "img_patron_bottles",
                    descriptionEs = "El tequila ultra premium original. Elaborado con el mejor agave azul tequilana Weber, destilado en pequeñas cantidades en la Hacienda Patrón.",
                    descriptionEn = "The original ultra-premium tequila. Crafted from the finest Weber Blue Agave, distilled in small batches at Hacienda Patrón.",
                    aromaEs = "Fruta fresca, cítricos y agave horneado de manera natural.",
                    aromaEn = "Fresh fruit, citrus and natural baked agave aromas.",
                    palateEs = "Suave y dulce con notas de agave fresco, lima y un toque de pimienta negra.",
                    palateEn = "Smooth and sweet with fresh agave notes, lime, and a hint of black pepper.",
                    finishEs = "Limpio, ligero, elegante y naturalmente agaveño.",
                    finishEn = "Clean, light, elegant, with a natural agave finish.",
                    productionEs = "Destilación artesanal en alambiques de cobre y molienda mixta (tahona y molino).",
                    productionEn = "Artisanal distillation in copper pot stills and mixed milling (tahona and roller mill).",
                    suggestedServeEs = "Servido solo en copa de degustación o en una refrescante Paloma de lujo.",
                    suggestedServeEn = "Served neat in a tasting glass or in a refreshing luxury Paloma.",
                    foodPairingEs = "Ceviche de pescado blanco, tacos de camarón, ostras frescas o guacamole de autor.",
                    foodPairingEn = "White fish ceviche, shrimp tacos, fresh oysters, or signature guacamole.",
                    provenanceEs = "Atotonilco el Alto, Los Altos de Jalisco, México.",
                    provenanceEn = "Atotonilco el Alto, Highlands of Jalisco, Mexico."
                ),
                ProductEntity(
                    id = "reposado",
                    name = "Patrón Reposado",
                    category = "REPOSADO",
                    imageResName = "img_patron_bottles",
                    descriptionEs = "Envejecido con sutileza para lograr el equilibrio perfecto entre el agave fresco de Patrón Silver y las notas amaderadas del roble.",
                    descriptionEn = "Subtly aged to achieve the perfect balance between the fresh agave of Patrón Silver and the woody notes of oak wood.",
                    aromaEs = "Agave cocido, madera ligera, vainilla suave y un dejo cítrico.",
                    aromaEn = "Cooked agave, light wood, soft vanilla, and a citrus note.",
                    palateEs = "Suave, dulce, con destellos de miel silvestre, madera y vainilla.",
                    palateEn = "Smooth, sweet, with hints of wild honey, fresh wood, and vanilla.",
                    finishEs = "Ligero matiz de jengibre, pimienta y miel.",
                    finishEn = "Light nuance of ginger, black pepper, and warm honey.",
                    productionEs = "Madurado en barricas de roble durante un promedio de tres a cinco meses.",
                    productionEn = "Matured in oak barrels for an average of three to five months.",
                    suggestedServeEs = "Perfecto en las rocas con una rodaja de naranja, o en un Margarita Reposado.",
                    suggestedServeEn = "Perfect on the rocks with an orange wheel, or in a Reposado Margarita.",
                    foodPairingEs = "Cochinita pibil, pollo al mole poblano, quesos maduros y pescados grasos como el salmón.",
                    foodPairingEn = "Cochinita pibil, mole poblano chicken, aged cheeses, and fatty fish like salmon.",
                    provenanceEs = "Atotonilco el Alto, Los Altos de Jalisco, México.",
                    provenanceEn = "Atotonilco el Alto, Highlands of Jalisco, Mexico."
                ),
                ProductEntity(
                    id = "anejo",
                    name = "Patrón Añejo",
                    category = "AÑEJO",
                    imageResName = "img_patron_bottles",
                    descriptionEs = "Un tequila sofisticado envejecido en barricas de roble que ofrece un paladar cálido y complejo ideal para saborear lentamente.",
                    descriptionEn = "A sophisticated oak-aged tequila offering a warm and complex palate, ideal for slow sipping.",
                    aromaEs = "Roble elegante, vainilla caramelizada, pasas y notas de miel silvestre.",
                    aromaEn = "Elegant oak, caramelized vanilla, raisins, and wild honey notes.",
                    palateEs = "Cálido y redondo, con vainilla, uva pasa, miel y toques de madera tostada.",
                    palateEn = "Warm and round, featuring vanilla, raisins, honey, and toasted oak hints.",
                    finishEs = "Persistente con notas de caramelo y humo suave de roble.",
                    finishEn = "Persistent with notes of sweet caramel and smooth oak smoke.",
                    productionEs = "Mezcla de tequilas envejecidos por más de 12 meses en barricas de roble francés, americano y húngaro.",
                    productionEn = "Blend of tequilas aged for over 12 months in French, American, and Hungarian oak barrels.",
                    suggestedServeEs = "Servido solo en vaso old-fashioned o con un solo cubo de hielo grande de piedra volcánica.",
                    suggestedServeEn = "Served neat in an old-fashioned glass or with a single large volcanic-stone ice cube.",
                    foodPairingEs = "Cortes de carne asada, mole negro, chocolates amargos con alto porcentaje de cacao.",
                    foodPairingEn = "Grilled steaks, black mole, dark artisan chocolates with a high cocoa percentage.",
                    provenanceEs = "Atotonilco el Alto, Los Altos de Jalisco, México.",
                    provenanceEn = "Atotonilco el Alto, Highlands of Jalisco, Mexico."
                ),
                ProductEntity(
                    id = "cristalino",
                    name = "Patrón Cristalino",
                    category = "CRISTALINO",
                    imageResName = "img_patron_bottles",
                    descriptionEs = "La máxima expresión de claridad y suavidad. Un añejo de gran cuerpo que ha sido filtrado con carbón activado para revelar notas de agave dulce.",
                    descriptionEn = "The ultimate expression of clarity and smoothness. A full-bodied añejo filtered with activated charcoal to reveal sweet agave notes.",
                    aromaEs = "Agave horneado, notas florales silvestres y roble sutil maduro.",
                    aromaEn = "Baked agave, wild floral notes, and subtle mature oak.",
                    palateEs = "Extremadamente suave, con notas de miel silvestre, vainilla, agave cocido y mantequilla.",
                    palateEn = "Extremely smooth, with notes of wild honey, vanilla, cooked agave, and butter.",
                    finishEs = "Sedoso, fresco y de final prolongado con dulzura herbal.",
                    finishEn = "Silky, fresh, and long-lasting finish with herbal sweetness.",
                    productionEs = "Añejo madurado pacientemente y filtrado de forma artesanal para extraer el color sin perder complejidad.",
                    productionEn = "Patiently matured añejo, meticulously filtered using charcoal to remove color while preserving depth.",
                    suggestedServeEs = "En copa champañera helada con un twist de cáscara de toronja fresca.",
                    suggestedServeEn = "In a chilled champagne flute with a fresh grapefruit peel twist.",
                    foodPairingEs = "Tartar de atún, sushi premium, postres de coco o frutas tropicales frescas.",
                    foodPairingEn = "Tuna tartare, premium sushi, coconut-infused desserts, or fresh tropical fruits.",
                    provenanceEs = "Atotonilco el Alto, Los Altos de Jalisco, México.",
                    provenanceEn = "Atotonilco el Alto, Highlands of Jalisco, Mexico."
                ),
                ProductEntity(
                    id = "burdeos",
                    name = "Gran Patrón Burdeos",
                    category = "EDICIONES ESPECIALES",
                    imageResName = "img_patron_bottles",
                    descriptionEs = "Un tequila de lujo insuperable. Destilado dos veces y terminado en las mejores barricas de vino tinto de Burdeos, Francia.",
                    descriptionEn = "An unparalleled luxury tequila. Distilled twice and finished in the finest vintage Bordeaux red wine casks from France.",
                    aromaEs = "Rico vino tinto, madera noble tostada, vainilla, cacao y frutos secos.",
                    aromaEn = "Rich red wine, toasted noble oak, vanilla, cocoa, and dried fruits.",
                    palateEs = "Sedoso y de cuerpo pleno con vainilla caramelizada, pasas, vino de Burdeos y jerez.",
                    palateEn = "Silky and full-bodied, featuring caramelized vanilla, raisins, Bordeaux wine, and sherry.",
                    finishEs = "Excepcionalmente largo, aterciopelado con notas intensas de madera y frutos oscuros.",
                    finishEn = "Exceptionally long and velvety with intense wood and dark berry notes.",
                    productionEs = "Envejecido en barricas de roble americano y francés, terminado en barricas de vino Grand Cru de Burdeos.",
                    productionEn = "Aged in French and American oak, finished in Grand Cru Bordeaux wine barrels.",
                    suggestedServeEs = "Servido estrictamente solo en copa balón a temperatura ambiente.",
                    suggestedServeEn = "Served strictly neat in a snifter glass at room temperature.",
                    foodPairingEs = "Cortes Wagyu, quesos de trufa, postres finos de higo o puros de alta gama.",
                    foodPairingEn = "Wagyu steaks, truffled cheeses, fine fig desserts, or high-end cigars.",
                    provenanceEs = "Hacienda Patrón, Atotonilco el Alto, Jalisco, México.",
                    provenanceEn = "Hacienda Patron, Atotonilco el Alto, Jalisco, Mexico."
                )
            )
        }

        fun getPreloadedCocktails(): List<CocktailEntity> {
            return listOf(
                CocktailEntity(
                    id = "paloma",
                    name = "Paloma Patrón",
                    profiles = "FRESCO,CITRICO",
                    ingredientsList = "TORONJA,LIMON,AGAVE",
                    descriptionEs = "El clásico cóctel de Jalisco, elevado con la suavidad sin igual de Patrón Silver y toronja fresca de temporada.",
                    descriptionEn = "The classic Jalisco cocktail, elevated with the unmatched smoothness of Patrón Silver and fresh seasonal grapefruit.",
                    timeEs = "3 min",
                    timeEn = "3 mins",
                    difficultyEs = "Fácil",
                    difficultyEn = "Easy",
                    ingredientsEs = "- 50 ml Patrón Silver\n- 15 ml Jugo de limón fresco\n- 90 ml Refresco o soda de toronja rosa de alta gama\n- Hielo de cantera o roca pura\n- Escarcha de sal marina de Colima\n- Rodaja o gajo de toronja fresca para decorar",
                    ingredientsEn = "- 50 ml Patrón Silver\n- 15 ml Fresh lime juice\n- 90 ml Premium sparkling pink grapefruit soda\n- Artisanal rock ice\n- Colima sea salt rim\n- Fresh grapefruit wheel or wedge for garnish",
                    preparationEs = "1. Escarcha el borde de un vaso alto con sal de Colima fresca y llénalo con abundante hielo.\n2. Añade los 50 ml de Patrón Silver y el jugo de limón.\n3. Completa el vaso con el refresco de toronja rosa.\n4. Mezcla con suavidad utilizando una cuchara de bar para integrar los sabores de forma uniforme sin perder burbuja.\n5. Decora con un gajo de toronja fresca.",
                    preparationEn = "1. Rim a highball glass with fresh Colima sea salt and fill it with abundant rock ice.\n2. Add 50 ml Patrón Silver and fresh lime juice.\n3. Top with sparkling pink grapefruit soda.\n4. Stir gently with a bar spoon to integrate the flavors uniformly without losing carbonation.\n5. Garnish with a fresh grapefruit wedge.",
                    glasswareEs = "Vaso Highball Tall de Cristal Artesanal",
                    glasswareEn = "Artisanal Crafted Highball Glass",
                    garnishEs = "Gajo de toronja rosa de Jalisco y sal de Colima",
                    garnishEn = "Jalisco pink grapefruit wedge and Colima salt",
                    imageResName = "img_paloma_cocktail"
                ),
                CocktailEntity(
                    id = "margarita",
                    name = "Margarita de Autor",
                    profiles = "CITRICO,INTENSO",
                    ingredientsList = "LIMON,AGAVE",
                    descriptionEs = "Un clásico de la hospitalidad mexicana preparado con ingredientes puramente naturales y miel de agave orgánica.",
                    descriptionEn = "A classic of Mexican hospitality prepared with purely natural ingredients and organic agave nectar.",
                    timeEs = "4 min",
                    timeEn = "4 mins",
                    difficultyEs = "Fácil",
                    difficultyEn = "Easy",
                    ingredientsEs = "- 50 ml Patrón Silver\n- 25 ml Jugo de limón recién exprimido\n- 15 ml Néctar de agave azul orgánico\n- Rodaja de limón deshidratado para decorar\n- Escarcha de sal fina de gusano de maguey u orgánica",
                    ingredientsEn = "- 50 ml Patrón Silver\n- 25 ml Freshly squeezed lime juice\n- 15 ml Organic blue agave nectar\n- Dehydrated lime wheel for garnish\n- Fine agave worm salt rim or organic sea salt rim",
                    preparationEs = "1. Agrega Patrón Silver, jugo de limón y néctar de agave en una coctelera con bastante hielo.\n2. Agita con fuerza durante 15 segundos para enfriar y airear la mezcla de forma adecuada.\n3. Escarcha la mitad del borde de una copa martinera o coupée fría con sal.\n4. Cuela finamente sobre la copa.\n5. Coloca la rodaja de limón como decoración sutil.",
                    preparationEn = "1. Combine Patrón Silver, lime juice, and agave nectar in a shaker with plenty of ice.\n2. Shake vigorously for 15 seconds to chill and aerate the mixture beautifully.\n3. Rim half of a chilled coupe glass with salt.\n4. Strain finely into the glass.\n5. Gently place a lime wheel for garnish.",
                    glasswareEs = "Copa Coupée de Diseño Contemporáneo",
                    glasswareEn = "Contemporary Design Coupe Glass",
                    garnishEs = "Rodaja de limón deshidratado y media escarcha de sal de gusano",
                    garnishEn = "Dehydrated lime wheel and half rim of worm salt",
                    imageResName = "img_paloma_cocktail"
                ),
                CocktailEntity(
                    id = "jalisco_mule",
                    name = "Jalisco Mule",
                    profiles = "FRESCO,AHUMADO",
                    ingredientsList = "LIMON,JENGIBRE,MENTA",
                    descriptionEs = "La refrescante combinación de jengibre y cítricos combinados con la riqueza y el sutil dulzor de Patrón Reposado.",
                    descriptionEn = "A refreshing blend of ginger and citrus combined with the richness and subtle sweetness of Patrón Reposado.",
                    timeEs = "3 min",
                    timeEn = "3 mins",
                    difficultyEs = "Fácil",
                    difficultyEn = "Easy",
                    ingredientsEs = "- 50 ml Patrón Reposado\n- 15 ml Jugo de limón fresco\n- 100 ml Cerveza de jengibre (Ginger Beer) de buena calidad\n- Hojas de menta fresca\n- Rodaja de limón y rama de menta para decorar",
                    ingredientsEn = "- 50 ml Patrón Reposado\n- 15 ml Fresh lime juice\n- 100 ml Premium ginger beer\n- Fresh mint leaves\n- Lime wheel and mint sprig for garnish",
                    preparationEs = "1. Llena un vaso o taza de cobre pulido con hielo triturado.\n2. Vierte los 50 ml de Patrón Reposado y el jugo de limón.\n3. Rellena lentamente con ginger beer de alta calidad.\n4. Remueve ligeramente para mezclar los ingredientes.\n5. Activa una rama de menta dándole un suave golpe y colócala junto a una rodaja de limón.",
                    preparationEn = "1. Fill a polished copper mug with crushed ice.\n2. Pour 50 ml of Patrón Reposado and fresh lime juice.\n3. Slow-pour premium ginger beer over the top.\n4. Stir lightly to blend ingredients.\n5. Slap a mint sprig to release essential oils and garnish alongside a lime wheel.",
                    glasswareEs = "Taza de Cobre Pulido Artesanal",
                    glasswareEn = "Artisanal Polished Copper Mug",
                    garnishEs = "Rama de menta fresca palmeada y rodaja de limón",
                    garnishEn = "Slapped fresh mint sprig and a lime wheel",
                    imageResName = "img_paloma_cocktail"
                ),
                CocktailEntity(
                    id = "old_fashioned",
                    name = "Old Fashioned de la Hacienda",
                    profiles = "INTENSO,AHUMADO,SECO",
                    ingredientsList = "NARANJA,AGAVE",
                    descriptionEs = "Un homenaje a la mixología clásica donde las barricas de Patrón Añejo son las verdaderas protagonistas.",
                    descriptionEn = "A tribute to classic mixology where the rich oak of Patrón Añejo takes center stage.",
                    timeEs = "5 min",
                    timeEn = "5 mins",
                    difficultyEs = "Medio",
                    difficultyEn = "Medium",
                    ingredientsEs = "- 60 ml Patrón Añejo\n- 5 ml Néctar de agave azul orgánico\n- 2 Golpes de amargo de angostura\n- 1 Golpe de amargo de naranja\n- Cáscara de naranja fresca para aromatizar\n- Hielo esférico de roca volcánica",
                    ingredientsEn = "- 60 ml Patrón Añejo\n- 5 ml Organic blue agave nectar\n- 2 Dashes Angostura bitters\n- 1 Dash orange bitters\n- Fresh orange peel for expressing aromatic oils\n- Spherical ice rock",
                    preparationEs = "1. En un vaso de mezcla vierte el néctar de agave y los amargos.\n2. Añade Patrón Añejo y abundante hielo en cubos macizos.\n3. Remueve suavemente con la cuchara de bar durante unos 30-40 segundos para lograr una dilución y temperatura perfectas.\n4. Cuela sobre un vaso old-fashioned que contenga una esfera grande de hielo transparente.\n5. Exprime los aceites esenciales de una cáscara de naranja sobre el vaso y colócala como decoración.",
                    preparationEn = "1. In a mixing glass, combine the agave nectar and both bitters.\n2. Add Patrón Añejo and plenty of hard solid ice cubes.\n3. Stir gently with a bar spoon for 30-40 seconds for optimal dilution and chilling.\n4. Strain into an old-fashioned glass over a large clear ice sphere.\n5. Express the essential oils of a fresh orange peel over the cocktail and garnish with the peel.",
                    glasswareEs = "Vaso de Cristal Labrado de Fondo Pesado",
                    glasswareEn = "Heavy-Bottom Carved Tumbler Glass",
                    garnishEs = "Cáscara de naranja fresca exprimida e higo deshidratado",
                    garnishEn = "Expressed fresh orange peel and dehydrated fig",
                    imageResName = "img_paloma_cocktail"
                )
            )
        }

        fun getPreloadedExperiences(): List<ExperienceEntity> {
            return listOf(
                ExperienceEntity(
                    id = "tasting_hacienda",
                    nameEs = "Cata Privada de Selección Exclusiva",
                    nameEn = "Exclusive Selection Private Tasting",
                    descriptionEs = "Adéntrate en una cata de alta gama dirigida por un sommelier experto de Patrón, descubriendo los matices ocultos de nuestras ediciones especiales en la Hacienda.",
                    descriptionEn = "Delve into a high-end tasting led by a Patrón expert sommelier, uncovering the hidden notes of our rarest special editions inside the Hacienda.",
                    imageResName = "img_patron_hero",
                    date = "Sábado 22 de Agosto, 2026",
                    locationEs = "Atotonilco el Alto, Jalisco",
                    locationEn = "Atotonilco el Alto, Jalisco",
                    durationEs = "2 horas",
                    durationEn = "2 hours",
                    priceEs = "$3,500 MXN",
                    priceEn = "$175 USD",
                    availableSlots = 6
                ),
                ExperienceEntity(
                    id = "workshop_cocktail",
                    nameEs = "Coctelería Mexicana Contemporánea",
                    nameEn = "Contemporary Mexican Mixology",
                    descriptionEs = "Aprende el arte de servir cócteles premium con ingredientes locales y técnicas contemporáneas en nuestro bar de diseño.",
                    descriptionEn = "Learn the art of serving premium cocktails with organic local ingredients and contemporary bar techniques in our design studio.",
                    imageResName = "img_paloma_cocktail",
                    date = "Viernes 28 de Agosto, 2026",
                    locationEs = "Guadalajara, Jalisco",
                    locationEn = "Guadalajara, Jalisco",
                    durationEs = "3 horas",
                    durationEn = "3 hours",
                    priceEs = "$1,800 MXN",
                    priceEn = "$90 USD",
                    availableSlots = 12
                ),
                ExperienceEntity(
                    id = "distillery_immersive",
                    nameEs = "Recorrido por los Campos y la Destilería",
                    nameEn = "Fields & Distillery Immersive Journey",
                    descriptionEs = "Un viaje desde la tierra roja de Los Altos hasta la destilación en cobre. Conoce de primera mano a nuestros jimadores y artesanos.",
                    descriptionEn = "A journey from the Highlands' red soil to the copper stills. Meet our master jimadores and bottle-crafting artisans first-hand.",
                    imageResName = "img_patron_hero",
                    date = "Jueves 3 de Septiembre, 2026",
                    locationEs = "Hacienda Patrón, Atotonilco el Alto",
                    locationEn = "Hacienda Patron, Atotonilco el Alto",
                    durationEs = "4 horas",
                    durationEn = "4 hours",
                    priceEs = "$4,500 MXN",
                    priceEn = "$225 USD",
                    availableSlots = 8
                )
            )
        }

        fun getPreloadedVenues(): List<VenueEntity> {
            return listOf(
                VenueEntity(
                    id = "v1",
                    name = "Cantina de la Hacienda Patrón",
                    typeEs = "Boutique y Barra Privada",
                    typeEn = "Boutique & Private Bar",
                    address = "Km 3.5 Carretera Atotonilco-Arandas, Atotonilco el Alto",
                    lat = 20.5512,
                    lng = -102.5123,
                    phone = "+52 391 917 5600",
                    distance = "0.0 km"
                ),
                VenueEntity(
                    id = "v2",
                    name = "La Tequila - Cocina de México",
                    typeEs = "Restaurante de Alta Cocina",
                    typeEn = "Fine Dining Restaurant",
                    address = "Av. México 2830, Guadalajara",
                    lat = 20.6756,
                    lng = -103.3854,
                    phone = "+52 33 3640 3440",
                    distance = "112 km"
                ),
                VenueEntity(
                    id = "v3",
                    name = "El Gallo Altanero",
                    typeEs = "Bar de Cócteles de Especialidad",
                    typeEn = "Specialty Cocktail Bar",
                    address = "Calle Marsella 126, Lafayette, Guadalajara",
                    lat = 20.6711,
                    lng = -103.3688,
                    phone = "+52 33 2184 7695",
                    distance = "114 km"
                )
            )
        }
    }
}

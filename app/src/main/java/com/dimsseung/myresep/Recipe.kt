package com.dimsseung.myresep

data class Recipe(
    val id: Int,
    val title: String,
    val difficulty: String,
    val description: String,
    val prepTime: Int,
    val posterResource: Int
)

object RecipeDataSource {
    fun getRecipes(): List<Recipe> {
        return listOf(
            Recipe(
                id = 1,
                title = "Salmon Donburi (Rice Bowl)",
                difficulty = "Sedang",
                prepTime = 25,
                description = "Donburi adalah hidangan nasi yang disajikan dalam mangkuk besar dengan berbagai lauk di atasnya. Recipe ini fokus pada irisan salmon segar atau matang yang ditata cantik di atas nasi dan dibumbui dengan saus sederhana.",
                posterResource = R.drawable.res_donburi
            ),
            Recipe(
                id = 2,
                title = "Okonomiyaki (Savory Pancake)",
                difficulty = "Mudah",
                prepTime = 40,
                description = "Pancake gurih dari Jepang, sering disebut 'pizza Jepang'. Terbuat dari adonan yang dicampur dengan kubis, telur, dan daging, kemudian dipanggang dan dihiasi dengan saus manis, mayones, dan serutan katsuobushi (ikan cakalang kering).",
                posterResource = R.drawable.res_okonomiyaki
            ),
            Recipe(
                id = 3,
                title = "Onigiri (Rice Ball)",
                difficulty = "Mudah",
                prepTime = 15,
                description = "Nasi yang dipadatkan menjadi bentuk segitiga atau bulat, sering dibungkus dengan nori (rumput laut) dan diisi dengan berbagai isian seperti tuna mayones, umeboshi (acar plum), atau salmon panggang. Camilan praktis yang sangat populer.",
                posterResource = R.drawable.res_onigiri
            ),
            Recipe(
                id = 4,
                title = "Ramen (Noodle Soup)",
                difficulty = "Sulit",
                prepTime = 60,
                description = "Mie kuah khas Jepang dengan kaldu kaya rasa (biasanya shoyu, miso, atau tonkotsu) dan berbagai topping seperti irisan chashu (babi), telur rebus, dan daun bawang. Proses memasaknya membutuhkan waktu untuk kaldu.",
                posterResource = R.drawable.res_ramen
            ),
            Recipe(
                id = 5,
                title = "Sushi (Vinegared Rice)",
                difficulty = "Sedang",
                prepTime = 50,
                description = "Hidangan tradisional yang terdiri dari nasi cuka yang dikombinasikan dengan berbagai isian atau topping (neta) seperti makanan laut mentah atau sayuran. Recipe ini fokus pada Nigiri dan Maki Sushi dasar.",
                posterResource = R.drawable.res_sushi
            ),
            Recipe(
                id = 6,
                title = "Takoyaki (Octopus Balls)",
                difficulty = "Sedang",
                prepTime = 35,
                description = "Makanan ringan berbentuk bola-bola kecil yang terbuat dari adonan tepung terigu berbasis kaldu dashi, diisi dengan potongan gurita, daun bawang, dan jahe acar, kemudian dimasak dalam cetakan khusus.",
                posterResource = R.drawable.res_takoyaki
            ),
            Recipe(
                id = 7,
                title = "Tempura (Crispy Batter Fry)",
                difficulty = "Mudah",
                prepTime = 30,
                description = "Makanan laut atau sayuran yang dilapisi adonan tipis lalu digoreng hingga renyah. Kunci tempura yang baik terletak pada adonan yang dingin dan cepat, menciptakan tekstur ringan dan tidak berminyak.",
                posterResource = R.drawable.res_tempura
            ),
        )
    }
}

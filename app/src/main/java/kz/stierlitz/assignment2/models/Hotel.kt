package kz.stierlitz.assignment2.models

import kz.stierlitz.assignment2.R

class Hotel(
    val id: Int = 0,
    val name: String,
    val address: String,
    val stars: Stars,
    val startingPrice: Int,
    val description: String,
    val imageUrls: List<Int>,
    val rooms: List<Room>,
    val country: String,
    val city: String,
    val chipPeculiarity: List<String>
)

enum class Stars (val value: Int) {
    ONE(1), TWO(2), THREE(3), FOUR(4), FIVE(5)
}

val mockHotel = Hotel(
    name = "Steigenberger Makadi",
    address = "Madinat Makadi, Safaga Road, Makadi Bay, Египет",
    stars = Stars.FIVE,
    startingPrice = 134673,
    description = "Отель VIP-класса с собственными гольф полями. Высокий уровнь сервиса. Рекомендуем для респектабельного отдыха. Отель принимает гостей от 18 лет!",
    rooms = allMockRooms,
    country = "Египет",
    city = "Хургада",
    imageUrls = listOf(
        R.drawable.makadi1,
        R.drawable.makadi2,
        R.drawable.makadi3,
        R.drawable.makadi4,
        R.drawable.makadi5,
    ),
    chipPeculiarity = listOf(
        "3-я линия",
        "Платный Wi-Fi в фойе",
        "30 км до аэропорта",
        "1 км до пляжа"
    )
)


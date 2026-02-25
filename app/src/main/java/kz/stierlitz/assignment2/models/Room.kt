package kz.stierlitz.assignment2.models

import kz.stierlitz.assignment2.R

class Room (
    val id: Int = 0,
    val name: String,
    val description: String = "",
    val price: Int,
    val chipPeculiarity: List<String>,
    val imageUrls: List<Int>,
    val days: Int,
    val nutrition: String,
)

val mockRoom1 = Room(
    id = 1,
    name = "Стандартный с видом на бассейн или сад",
    description = "Уютный номер с классическим интерьером. Из окон открывается живописный вид на центральный бассейн отеля или тропический сад. Идеальный выбор для тех, кто ценит спокойствие и комфорт.",
    price = 186600,
    chipPeculiarity = listOf("Все включено", "Кондиционер"),
    days = 7,
    imageUrls = listOf(R.drawable.room1, R.drawable.room2, R.drawable.room3, R.drawable.room4, R.drawable.makadi5),
    nutrition = "Все включено",
)

val mockRoom2 = Room(
    id = 2,
    name = "Стандартный с двумя раздельными кроватями",
    description = "Просторный номер с двумя отдельными кроватями Twin. Современная система климат-контроля и продуманное освещение создают идеальные условия для отдыха после активного дня.",
    price = 194200,
    chipPeculiarity = listOf("Завтрак или ужин", "Кондиционер"),
    days = 7,
    imageUrls = listOf(R.drawable.room2, R.drawable.room4, R.drawable.room1),
    nutrition = "Завтрак или ужин"
)

val mockRoom3 = Room(
    id = 3,
    name = "Семейный номер (Family Room)",
    description = "Превосходный вариант для семейного отдыха. Номер разделен на две независимые спальные зоны, что обеспечивает приватность родителям и детям. Есть большой балкон с зоной отдыха.",
    price = 312800,
    chipPeculiarity = listOf("2 спальни", "Детская кроватка", "Балкон", "Wi-Fi"),
    days = 7,
    imageUrls = listOf(R.drawable.room3, R.drawable.room4, R.drawable.room1),
    nutrition = "Все включено"
)

val mockRoom4 = Room(
    id = 4,
    name = "Эконом в корпусе Annex",
    description = "Бюджетный вариант в отдельном корпусе. Несмотря на компактный размер, в номере есть всё необходимое для комфортного сна и хранения вещей. Отличный выбор для активных путешественников.",
    price = 120500,
    chipPeculiarity = listOf("Кондиционер", "Сейф", "Душ"),
    days = 7,
    imageUrls = listOf(R.drawable.room4, R.drawable.room1),
    nutrition = "Только завтрак"
)

val mockRoom5 = Room(
    id = 5,
    name = "Президентский люкс с террасой",
    description = "Роскошный номер площадью более 100 кв.м. Собственная терраса с джакузи под открытым небом, персональный дворецкий и эксклюзивная мебель. Воплощение статуса и комфорта.",
    price = 850000,
    chipPeculiarity = listOf("Джакузи", "Личный дворецкий", "Трансфер из аэропорта", "Приоритетное обслуживание"),
    days = 7,
    imageUrls = listOf(R.drawable.room2, R.drawable.room4, R.drawable.room3),
    nutrition = "Ultra All Inclusive"
)

val mockRoom6 = Room(
    id = 6,
    name = "Бунгало у лагуны",
    description = "Уединенное бунгало, расположенное прямо у кромки воды. Панорамные окна позволяют наслаждаться закатами, не вставая с постели. Идеально подходит для медового месяца.",
    price = 450000,
    chipPeculiarity = listOf("Выход к воде", "Гамак", "Панорамные окна"),
    days = 7,
    imageUrls = listOf(R.drawable.room2, R.drawable.room3),
    nutrition = "Все включено"
)

val allMockRooms = listOf(mockRoom1, mockRoom2, mockRoom3, mockRoom4, mockRoom5, mockRoom6)
package kz.stierlitz.assignment2.ui.components

import java.util.Locale

fun formattedPrice(price: Int): String {
    return String.format(Locale.FRANCE, "%, d", price).replace(',', ' ')
}
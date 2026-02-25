package kz.stierlitz.assignment2.ui.navigation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kz.stierlitz.assignment2.models.Hotel
import kz.stierlitz.assignment2.models.Room

class SharedNavigationViewModel : ViewModel() {
    var selectedHotel by mutableStateOf<Hotel?>(null)
        private set

    var selectedRoom by mutableStateOf<Room?>(null)

    fun setHotel(hotel: Hotel) {
        selectedHotel = hotel
    }

    fun setRoom(room: Room) {
        selectedRoom = room
    }
}

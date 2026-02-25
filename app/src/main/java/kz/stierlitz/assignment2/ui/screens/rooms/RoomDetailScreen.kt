package kz.stierlitz.assignment2.ui.screens.rooms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import kz.stierlitz.assignment2.models.mockHotel
import kz.stierlitz.assignment2.ui.components.TopBar
import kz.stierlitz.assignment2.ui.navigation.SharedNavigationViewModel

@Composable
fun RoomDetailScreen(
    sharedViewModel: SharedNavigationViewModel,
    onNavigateToBooking: () -> Unit,
    onBackClick: () -> Unit
) {
    val scrollState = rememberScrollState()

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        containerColor = Color.White,

        topBar = {
            TopBar(
                mockHotel.name,
                onBackClick = onBackClick
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(scrollState)
                .background(Color(0xffe9e9ec))
        ) {
            mockHotel.rooms.forEach { room ->
                RoomCompose(
                    room = room,
                    onClick = {
                        sharedViewModel.setRoom((room))
                        onNavigateToBooking()
                    }
                )
            }
        }
    }
}
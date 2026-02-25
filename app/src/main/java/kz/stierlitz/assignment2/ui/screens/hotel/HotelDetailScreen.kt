package kz.stierlitz.assignment2.ui.screens.hotel

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kz.stierlitz.assignment2.models.mockHotel
import kz.stierlitz.assignment2.ui.components.BlueButton
import kz.stierlitz.assignment2.ui.components.Chip
import kz.stierlitz.assignment2.ui.components.ImageCarousel
import kz.stierlitz.assignment2.ui.components.StarsRating
import kz.stierlitz.assignment2.ui.components.formattedPrice

val hotel = mockHotel

@Composable
fun HotelDetailScreen(onNavigateToRooms: () -> Unit) {
    val scrollState = rememberScrollState()

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        containerColor = Color.White,

        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .background(Color.White)
            ) {
                Text(
                    text = "Отель",
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 18.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    textAlign = TextAlign.Center
                )
            }
        },

        bottomBar = {
            Column {
                HorizontalDivider(
                    thickness = 1.dp,
                    color = Color(0x82879626).copy(alpha = 0.15f)
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                ) {                    BlueButton("К выбору номера", onNavigateToRooms)
                }
                Spacer(Modifier.height(22.dp))
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(scrollState)
                .background(Color(0xffe9e9ec))
        ) {
            Column(
                modifier = Modifier
                    .wrapContentHeight()
                    .fillMaxWidth()
                    .background(Color.White, shape = RoundedCornerShape(bottomEnd = 12.dp, bottomStart = 12.dp))
            ) {
                Spacer(Modifier.height(8.dp))
                ImageCarousel(Modifier.padding(horizontal = 16.dp), images = mockHotel.imageUrls)

                Spacer(Modifier.height(16.dp))
                StarsRating(modifier = Modifier.padding(horizontal = 16.dp) ,stars = hotel.stars)
                Spacer(Modifier.height(8.dp))

                Text(
                    text = hotel.name,
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 22.sp,
                    color = Color.Black,
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = hotel.address,
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 14.sp,
                    color = Color(0xff0D72FF),
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                )
                Spacer(Modifier.height(16.dp))
                Row(
                    verticalAlignment = Alignment.Bottom,
                    modifier = Modifier.padding(bottom = 16.dp)
                ) {
                    Text(
                        text = "от ${formattedPrice(hotel.startingPrice)} ₽",
                        style = MaterialTheme.typography.bodyLarge,
                        fontSize = 30.sp,
                        color = Color.Black,
                        modifier = Modifier
                            .padding(start = 16.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "за тур с перелётом",
                        style = MaterialTheme.typography.bodySmall,
                        fontSize = 16.sp,
                        color = Color(0xff828796),
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .wrapContentHeight()
                    .fillMaxWidth()
                    .background(Color.White, shape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp, bottomEnd = 12.dp, bottomStart = 12.dp))
            ) {
                Text(
                    text = "Об отеле",
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 22.sp,
                    color = Color.Black,
                    modifier = Modifier
                        .padding(16.dp)
                )
                FlowRow(
                    modifier = Modifier
                        .padding(start = 8.dp, bottom = 12.dp, end = 8.dp)
                ) {
                    repeat(hotel.chipPeculiarity.size) { iteration ->
                        Chip(modifier = Modifier.padding(4.dp), text = hotel.chipPeculiarity[iteration])
                    }
                }
                Text(
                    text = hotel.description,
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 16.sp,
                    color = Color.Black,
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                )
                Spacer(Modifier.height(16.dp))
                ExpandableDetailCard(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    items = listOf(happyCard, includedCard, excludedCard)
                )
                Spacer(Modifier.height(16.dp))
            }
            Spacer(Modifier.height(11.dp))
        }
    }
}
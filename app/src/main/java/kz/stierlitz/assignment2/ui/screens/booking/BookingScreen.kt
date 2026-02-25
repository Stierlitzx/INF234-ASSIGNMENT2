package kz.stierlitz.assignment2.ui.screens.booking

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kz.stierlitz.assignment2.models.Stars
import kz.stierlitz.assignment2.ui.components.AppTextField
import kz.stierlitz.assignment2.ui.components.BlueButton
import kz.stierlitz.assignment2.ui.components.StarsRating
import kz.stierlitz.assignment2.ui.components.TopBar
import kz.stierlitz.assignment2.ui.components.formattedPrice
import kz.stierlitz.assignment2.ui.navigation.SharedNavigationViewModel

@Composable
fun BookingScreen(
    sharedViewModel: SharedNavigationViewModel,
    onNavigateToSuccess: () -> Unit,
    onBackClick: () -> Unit
) {
    val hotel = sharedViewModel.selectedHotel
    val room = sharedViewModel.selectedRoom
    val scrollState = rememberScrollState()
    val focusManager = LocalFocusManager.current

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectTapGestures(onTap = {
                    focusManager.clearFocus()
                })
            },
        containerColor = Color.White,

        topBar = {
            TopBar(
                name = "Бронирование",
                onBackClick = onBackClick
            )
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
                ) {
                    BlueButton("Оплатить ${formattedPrice(room?.price?.plus(9300)?.plus(2136) ?: 0)} ₽", onNavigateToSuccess)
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
            Spacer(Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .wrapContentHeight()
                    .fillMaxWidth()
                    .background(
                        Color.White,
                        shape = RoundedCornerShape(bottomEnd = 12.dp, bottomStart = 12.dp, topStart = 12.dp, topEnd = 12.dp)
                    )
            ) {
                Spacer(Modifier.height(16.dp))
                StarsRating(modifier = Modifier.padding(horizontal = 16.dp), stars = hotel?.stars ?: Stars.FIVE)
                Spacer(Modifier.height(8.dp))

                Text(
                    text = hotel?.name ?: "null",
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 22.sp,
                    color = Color.Black,
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = hotel?.address ?: "null",
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 14.sp,
                    color = Color(0xff0D72FF),
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                )
                Spacer(Modifier.height(16.dp))
            }
            Spacer(Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .wrapContentHeight()
                    .fillMaxWidth()
                    .background(
                        Color.White,
                        shape = RoundedCornerShape(bottomEnd = 12.dp, bottomStart = 12.dp, topStart = 12.dp, topEnd = 12.dp)
                    )
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                ) {
                    Row() {
                        Text(
                            text = "Вылет из",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color(0xff828796),
                            modifier = Modifier.weight(0.75f)
                        )
                        Text(
                            text = "Санкт-Петербург",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color.Black,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Spacer(Modifier.height(16.dp))
                    Row() {
                        Text(
                            text = "Страна, город",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color(0xff828796),
                            modifier = Modifier.weight(0.75f)
                        )
                        Text(
                            text = "${hotel?.country}, ${hotel?.city}",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color.Black,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Spacer(Modifier.height(16.dp))
                    Row() {
                        Text(
                            text = "Даты",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color(0xff828796),
                            modifier = Modifier.weight(0.75f)
                        )
                        Text(
                            text = "19.09.2023-27.09.2023",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color.Black,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Spacer(Modifier.height(16.dp))
                    Row() {
                        Text(
                            text = "Кол-во ночей",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color(0xff828796),
                            modifier = Modifier.weight(0.75f)
                        )
                        Text(
                            text = "${room?.days} ночей",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color.Black,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Spacer(Modifier.height(16.dp))
                    Row() {
                        Text(
                            text = "Отель",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color(0xff828796),
                            modifier = Modifier.weight(0.75f)
                        )
                        Text(
                            text = hotel?.name ?: "null",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color.Black,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Spacer(Modifier.height(16.dp))
                    Row() {
                        Text(
                            text = "Номер",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color(0xff828796),
                            modifier = Modifier.weight(0.75f)
                        )
                        Text(
                            text = room?.name ?: "null",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color.Black,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Spacer(Modifier.height(16.dp))
                    Row() {
                        Text(
                            text = "Питание",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color(0xff828796),
                            modifier = Modifier.weight(0.75f)
                        )
                        Text(
                            text = room?.nutrition ?: "null",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color.Black,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .wrapContentHeight()
                    .fillMaxWidth()
                    .background(
                        Color.White,
                        shape = RoundedCornerShape(bottomEnd = 12.dp, bottomStart = 12.dp, topStart = 12.dp, topEnd = 12.dp)
                    )
            ) {
                Text(
                    text = "Информация о покупателе",
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 22.sp,
                    color = Color.Black,
                    modifier = Modifier
                        .padding(16.dp)
                )
                Spacer(Modifier.height(4.dp))
                AppTextField(
                    Modifier.padding(horizontal = 16.dp),
                    label = "Номер телефона"
                )
                Spacer(Modifier.height(12.dp))
                AppTextField(
                    Modifier.padding(horizontal = 16.dp),
                    label = "Почта"
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Эти данные никому не передаются. После оплаты мы вышли чек на указанный вами номер и почту",
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 14.sp,
                    color = Color(0xff828796),
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                )
                Spacer(Modifier.height(16.dp))
            }
            Spacer(Modifier.height(8.dp))
            TouristSection()
            Spacer(Modifier.height(8.dp))

            Column(
                modifier = Modifier
                    .wrapContentHeight()
                    .fillMaxWidth()
                    .background(
                        Color.White,
                        shape = RoundedCornerShape(bottomEnd = 12.dp, bottomStart = 12.dp, topStart = 12.dp, topEnd = 12.dp)
                    )
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp),
                ) {
                    Row() {
                        Text(
                            text = "Тур",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color(0xff828796),
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "${formattedPrice(room?.price ?: 0)} ₽",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color.Black,
                        )
                    }
                    Spacer(Modifier.height(16.dp))
                    Row() {
                        Text(
                            text = "Топливный сбор",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color(0xff828796),
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "9 300 ₽",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color.Black,
                        )
                    }
                    Spacer(Modifier.height(16.dp))
                    Row() {
                        Text(
                            text = "Сервисный сбор",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color(0xff828796),
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "2 136 ₽",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color.Black,
                        )
                    }
                    Spacer(Modifier.height(16.dp))
                    Row() {
                        Text(
                            text = "К оплате",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 16.sp,
                            color = Color(0xff828796),
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "${formattedPrice(room?.price?.plus(9300)?.plus(2136) ?: 0)} ₽",
                            style = MaterialTheme.typography.bodyLarge,
                            fontSize = 16.sp,
                            color = Color(0xff0D72FF),
                        )
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}
package kz.stierlitz.assignment2.ui.screens.success

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kz.stierlitz.assignment2.R
import kz.stierlitz.assignment2.ui.components.BlueButton
import kz.stierlitz.assignment2.ui.components.TopBar

@Composable
fun PaymentSuccessScreen(
    onNavigateToHotel: () -> Unit,
    onBackClick: () -> Unit
) {
    Scaffold(

        modifier = Modifier
            .fillMaxSize(),
        containerColor = Color.White,

        topBar = {
            TopBar(
                name = "Заказ оплачен",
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
                    BlueButton("Супер!", onNavigateToHotel)
                }
                Spacer(Modifier.height(22.dp))
            }
        }

    ) { paddingValues ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .background(Color.White),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(Modifier.height(122.dp))
            Box(
                modifier = Modifier
                    .width(100.dp)
                    .height(100.dp)
                    .background(Color(0xffF6F6F9), shape = RoundedCornerShape(100))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.party_popper),
                    contentDescription = "Party Popper",
                    modifier = Modifier
                        .align(Alignment.Center)
                        .scale(1.33f),
                )
            }
            Spacer(Modifier.height(32.dp))
            Text(
                text = "Ваш заказ принят в работу",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                fontSize = 22.sp,
                color = Color.Black,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
            )
            Spacer(Modifier.height(20.dp))
            Text(
                text = "Подтверждение заказа №104893 может занять некоторое время (от 1 часа до суток). Как только мы получим ответ от туроператора, вам на почту придет уведомление.",
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Center,
                fontSize = 16.sp,
                color = Color(0xff828796),
                modifier = Modifier
                    .padding(horizontal = 23.dp)
            )
        }
    }
}
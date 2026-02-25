package kz.stierlitz.assignment2.ui.screens.hotel

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kz.stierlitz.assignment2.R

data class DetailCard(
    val title: String,
    val subtitle: String,
    val description: String,
    val icon: Int,
)

val happyCard = DetailCard(
    title = "Удобства",
    subtitle = "Самое необходимое",
    description = "В номерах и на всей территории отеля доступен высокоскоростной Wi-Fi. К вашим услугам круглосуточный сервис, современный фитнес-центр, кондиционер с индивидуальным управлением и сейф для хранения ценных вещей",
    icon = R.drawable.emoji_happy
)

val includedCard = DetailCard(
    title = "Что включено",
    subtitle = "Самое необходимое",
    description = "Питание по системе «Ultra All Inclusive», доступ ко всем бассейнам и частному пляжу. В стоимость также входят ежедневная анимационная программа, посещение сауны и трансфер от/до аэропорта в комфортабельном автомобиле",
    icon = R.drawable.tick_square
)

val excludedCard = DetailCard(
    title = "Что не включено",
    subtitle = "Самое необходимое",
    description = "Услуги индивидуального гида, аренда снаряжения для дайвинга и SPA-процедуры премиум-класса оплачиваются отдельно. Также в стоимость не входят алкогольные напитки импортного производства и услуги няни по запросу",
    icon = R.drawable.close_square
)

@Composable
fun ExpandableDetailCard(
    modifier: Modifier = Modifier,
    items: List<DetailCard>
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            //.padding(16.dp)
            .clip( RoundedCornerShape(15.dp))
            .background(Color(0xffFBFBFC))
            //.padding(vertical = 7.dp)
    ) {
        //Spacer(Modifier.height(7.dp))
        items.forEachIndexed { index, card ->
            ExpandableRow(items[index], items[index].description)

            if (index < items.size - 1) {
                HorizontalDivider(
                    modifier = Modifier.padding(
                        start = 53.dp,
                        //top = 10.dp,
                        //bottom = 10.dp,
                        end = 15.dp
                    ),
                    thickness = 1.dp,
                    color = Color(0x82879626).copy(alpha = 0.15f)
                )
            }
        }
        //Spacer(Modifier.height(7.dp))
    }
}

@Composable
fun DetailRow(item: DetailCard, rotation: Float) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .wrapContentHeight()
            .padding(start = 15.dp, end = 23.dp)
            .background(Color(0xffFBFBFC))
    ) {
        Image(
            painter = painterResource(item.icon),
            contentDescription = null,
            modifier = Modifier
                .padding(end = 12.dp)
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .wrapContentHeight()
                .padding(bottom = 10.dp, end = 8.dp, top = 15.dp)
        ) {
            Text(
                text = item.title,
                style = MaterialTheme.typography.bodyMedium,
                fontSize = 16.sp,
                color = Color(0xff2C3035)
            )
            Text(
                text = item.subtitle,
                style = MaterialTheme.typography.bodyMedium,
                fontSize = 14.sp,
                color = Color(0xff828796)
            )
        }
        Image(
            painter = painterResource(R.drawable.arrow_right),
            contentDescription = null,
            modifier = Modifier
                .graphicsLayer {
                    rotationZ = rotation
                }
        )
    }
}

@Composable
fun ExpandableRow(item: DetailCard, text: String) {
    var isExpanded by remember { mutableStateOf(false) }
    val interactionSource = remember { MutableInteractionSource() }
    val rotateAngle by animateFloatAsState(
        targetValue = if (isExpanded) 90f else 0f,
        label = "ArrowRotation"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize()
            .clickable(
               interactionSource = interactionSource,
                indication = ripple(
                    bounded = true,
                    radius = 1000.dp,
                    color = Color.Gray.copy(alpha = 0.3f)
                )
            ) {
                isExpanded = !isExpanded
            }
    ) {
        DetailRow(item, rotateAngle)

        if (isExpanded) {
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                fontSize = 14.sp,
                lineHeight = 18.sp,
                color = Color(0xff828796),
                modifier = Modifier.padding(start = 51.dp, end = 15.dp, bottom = 15.dp),
            )
        }
    }
}
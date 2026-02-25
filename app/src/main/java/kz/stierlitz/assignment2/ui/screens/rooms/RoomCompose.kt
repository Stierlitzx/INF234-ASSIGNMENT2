package kz.stierlitz.assignment2.ui.screens.rooms

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kz.stierlitz.assignment2.R
import kz.stierlitz.assignment2.models.Room
import kz.stierlitz.assignment2.ui.components.BlueButton
import kz.stierlitz.assignment2.ui.components.Chip
import kz.stierlitz.assignment2.ui.components.ImageCarousel
import kz.stierlitz.assignment2.ui.components.formattedPrice

@Composable
fun RoomCompose(room: Room, onClick: () -> Unit) {
    var isExpanded by remember { mutableStateOf(false) }
    val interactionSource = remember { MutableInteractionSource() }
    val rotateAngle by animateFloatAsState(
        targetValue = if (isExpanded) 90f else 0f,
        label = "ArrowRotation"
    )

    Spacer(Modifier.height(8.dp))
    Column(
        modifier = Modifier
            .wrapContentHeight()
            .fillMaxWidth()
            .background(
                Color.White,
                shape = RoundedCornerShape(bottomEnd = 12.dp, bottomStart = 12.dp)
            )
    ) {
        Spacer(Modifier.height(16.dp))
        ImageCarousel(
            Modifier.padding(horizontal = 16.dp),
            images = room.imageUrls
        )
        Spacer(Modifier.height(16.dp))

        Text(
            text = room.name,
            style = MaterialTheme.typography.bodyMedium,
            fontSize = 22.sp,
            color = Color.Black,
            modifier = Modifier
                .padding(horizontal = 16.dp)
        )
        Spacer(Modifier.height(4.dp))
        FlowRow(
            modifier = Modifier
                .padding(start = 8.dp, bottom = 8.dp, end = 8.dp)
        ) {
            repeat(room.chipPeculiarity.size) { iteration ->
                Chip(
                    modifier = Modifier
                        .padding(4.dp),
                    text = room.chipPeculiarity[iteration]
                )
            }
        }
        Column(
            modifier = Modifier
                .animateContentSize()
                .padding(horizontal = 16.dp)
                .then(
                    if (isExpanded) Modifier.fillMaxWidth()
                    else Modifier.wrapContentSize()
                )
                .background(
                    Color(0xff0D72FF).copy(alpha = 0.1f),
                    shape = RoundedCornerShape(5.dp)
                )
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
            Row(
                modifier = Modifier
                    .then(
                        if (isExpanded) Modifier.fillMaxWidth()
                        else Modifier.wrapContentSize()
                    )
                    .padding(vertical = 5.dp, horizontal = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Подробнее о номере",
                    color = Color(0xFF0D72FF),
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 16.sp,
                    modifier = Modifier
                        .padding(start = 2.dp)
                        .then(
                            if (isExpanded) Modifier.weight(1f)
                            else Modifier.wrapContentSize()
                        )
                )
                Spacer(Modifier.width(12.dp))
                Image(
                    painter = painterResource(R.drawable.arrow_right),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(top = 3.dp)
                        .graphicsLayer {
                            rotationZ = rotateAngle
                        },
                    colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(
                        Color(0xFF0D72FF)
                    )
                )
            }
            if (isExpanded) {
                Text(
                    text = room.description,
                    style = MaterialTheme.typography.headlineSmall,
                    fontSize = 14.sp,
                    lineHeight = 18.sp,
                    color = Color(0xFF0D72FF),
                    modifier = Modifier.padding(start = 12.dp, end = 20.dp, bottom = 6.dp)
                )
            }
        }
        Spacer(Modifier.height(16.dp))
        Row(
            verticalAlignment = Alignment.Bottom,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text(
                text = "от ${formattedPrice(room.price)} ₽",
                style = MaterialTheme.typography.bodyLarge,
                fontSize = 30.sp,
                color = Color.Black,
                modifier = Modifier
                    .padding(start = 16.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "за ${room.days} ночей с перелётом",
                style = MaterialTheme.typography.bodySmall,
                fontSize = 16.sp,
                color = Color(0xff828796),
            )
        }
        BlueButton("Выбрать номер", onClick)
        Spacer(Modifier.height(8.dp))
    }
}
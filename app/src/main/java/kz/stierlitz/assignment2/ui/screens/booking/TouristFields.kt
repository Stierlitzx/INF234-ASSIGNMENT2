package kz.stierlitz.assignment2.ui.screens.booking

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kz.stierlitz.assignment2.ui.components.AppTextField
import kz.stierlitz.assignment2.ui.components.ExpandArrow

@Composable
fun TouristFields(number: Int) {
    var isExpanded by remember { mutableStateOf(false) }
    val interactionSource = remember { MutableInteractionSource() }
    val rotateAngle by animateFloatAsState(
        targetValue = if (isExpanded) -180f else 0f,
        label = "ArrowRotation"
    )
    val numberList = mutableListOf<String>("Первый", "Второй", "Третий", "Четвертый", "Пятый")

    Column(
        modifier = Modifier
            .wrapContentHeight()
            .fillMaxWidth()
            .background(
                Color.White,
                shape = RoundedCornerShape(12.dp)
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${numberList[number - 1]} турист",
                style = MaterialTheme.typography.bodyMedium,
                fontSize = 22.sp,
                color = Color.Black,
                modifier = Modifier
                    .padding(16.dp)
                    .weight(1f)
            )
            ExpandArrow(
                modifier = Modifier
                    .padding(16.dp),
                isExpanded = isExpanded,
                rotateAngle = rotateAngle,
                onClick = { isExpanded = !isExpanded }
            )
        }
        if (isExpanded){
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AppTextField(label = "Имя")
                AppTextField(label = "Фамилия")
                AppTextField(label = "Дата рождения")
                AppTextField(label = "Гражданство")
                AppTextField(label = "Номер загранпаспорта")
                AppTextField(
                    label = "Срок действия загранпаспорта",
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
        }
    }
}
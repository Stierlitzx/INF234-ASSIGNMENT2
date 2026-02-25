package kz.stierlitz.assignment2.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kz.stierlitz.assignment2.R

@Composable
fun ExpandArrow(modifier: Modifier = Modifier, isExpanded: Boolean, rotateAngle: Float, onClick: () -> Unit) {
    Box(
        modifier = modifier
            .height(32.dp)
            .width(32.dp)
            .background(color = Color(0xff0D72FF).copy(alpha = 0.1f), shape = RoundedCornerShape(6.dp))
            .clickable{ onClick() },
        contentAlignment = Alignment.Center
    ) {
        Image(
            modifier = Modifier.graphicsLayer{
                rotationZ = rotateAngle
            },
            painter = painterResource(
                id = R.drawable.blue_arrow
            ),
            contentDescription = "Expand Arrow",
        )
    }
}
package kz.stierlitz.assignment2.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Chip(modifier: Modifier = Modifier, text: String) {
    Box(
        modifier = modifier
    ) {
        Row(
            modifier = Modifier
                .wrapContentSize()
                .background(Color(0xffFBFBFC), shape = RoundedCornerShape(5.dp))
                .padding(vertical = 5.dp, horizontal = 10.dp)
        ) {
            Text(
                text = text,
                color = Color(0xff828796),
                style = MaterialTheme.typography.bodyMedium,
                fontSize = 16.sp,
                modifier = Modifier
                    .padding(start = 2.dp)
            )
        }
    }
}
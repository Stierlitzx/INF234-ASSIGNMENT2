package kz.stierlitz.assignment2.ui.components

import androidx.compose.foundation.Image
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kz.stierlitz.assignment2.R
import kz.stierlitz.assignment2.models.Stars

var mainColor: Color = Color(0xFFFFC700).copy(alpha = 0.20f)
var secondaryColor: Color = Color(0xFFFFA800)
var text: String = "5 Превосходно"

@Composable
fun StarsRating(modifier: Modifier = Modifier, stars: Stars) {
    Box(
        modifier = modifier
    ) {
        if (stars == Stars.FIVE) {
            Row(
                modifier = Modifier
                    .wrapContentSize()
                    .background(mainColor, shape = RoundedCornerShape(5.dp))
                    .padding(vertical = 5.dp, horizontal = 10.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.star),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(top = 2.dp)
                )
                Text(
                    text = text,
                    color = secondaryColor,
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 16.sp,
                    modifier = Modifier
                        .padding(start = 2.dp)
                )
            }
        }
    }
}


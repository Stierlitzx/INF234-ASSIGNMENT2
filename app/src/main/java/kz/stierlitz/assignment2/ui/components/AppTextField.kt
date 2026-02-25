package kz.stierlitz.assignment2.ui.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kz.stierlitz.assignment2.ui.theme.sfProDisplayFamily

@Composable
fun AppTextField(
    modifier: Modifier = Modifier,
    label: String,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default
) {
    var textFieldState by remember { mutableStateOf("") }
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()

    TextField(
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp)
            .defaultMinSize(minHeight = 52.dp),
        value = textFieldState,
        onValueChange = { textFieldState = it },
        singleLine = true,
        interactionSource = interactionSource,
        shape = RoundedCornerShape(10.dp),
        keyboardOptions = keyboardOptions,
        textStyle = TextStyle(
            fontFamily = sfProDisplayFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            color = Color(0xff14142B)
        ),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color(0xffF6F6F9),
            unfocusedContainerColor = Color(0xffF6F6F9),

            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            errorIndicatorColor = Color.Transparent
        ),
        label = {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                fontSize = if (isFocused ||textFieldState.isNotEmpty()) 12.sp else 16.sp,
                color = Color(0xffA9ABB7)
            )
        }
    )
}
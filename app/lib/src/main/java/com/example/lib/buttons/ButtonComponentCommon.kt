package com.example.lib.buttons

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lib.theme.CustomColors
import com.example.lib.theme.CustomTheme
import com.example.lib.theme.LocalCustomColor
import com.example.lib.theme.caption

@Composable
fun ButtonComponentCommon(
    onClick: () -> Unit,
    buttonState: ButtonState,
    modifier: Modifier = Modifier,
    content: @Composable (TextStyle) -> Unit
) {
    val shape =  RoundedCornerShape(buttonState.radius())
    Button(
        onClick = {onClick()},
        modifier = Modifier
            .width(buttonState.width())
            .height(buttonState.height())
            .border(1.dp, buttonState.buttonBaseState().borderColor, shape)
            .clip(shape),
        colors = ButtonDefaults.buttonColors(
            containerColor = buttonState.buttonBaseState().containerColor,
            contentColor = buttonState.buttonBaseState().contentColors
        )
    ) {
        content(buttonState.typography())
    }
}

@Preview
@Composable
private fun ButtonComponentCommonPreview() {
    ButtonComponentCommon(
        onClick = {},
        buttonState = ButtonState.Chips(
            ButtonBaseState(
                containerColor = CustomTheme.customColors.accentColor,
                contentColors = CustomTheme.customColors.whiteColor,
                borderColor = CustomTheme.customColors.default
            )
        ),
        content = { }
    )
}


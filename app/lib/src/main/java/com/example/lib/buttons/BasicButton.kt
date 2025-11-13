package com.example.lib.buttons

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.lib.theme.CustomTheme

@Composable
fun BasicButton(
    text: String,
    onClick: () -> Unit,
    buttonState: ButtonState,
    modifier: Modifier = Modifier
) {
    ButtonComponentCommon(
        onClick = {onClick()},
        buttonState = buttonState
    ) {
        Text(
            text = text,
            fontSize = buttonState.typography().fontSize,
            fontWeight = buttonState.typography().fontWeight,
            lineHeight = buttonState.typography().lineHeight,
            color = buttonState.typography().color,
            letterSpacing = buttonState.typography().letterSpacing
        )
    }
}

@Preview
@Composable
private fun BasicButtonPrev() {
    BasicButton(
        onClick = {},
        buttonState = ButtonState.Chips(
            ButtonBaseState(
                containerColor = CustomTheme.customColors.accentColor,
                contentColors = CustomTheme.customColors.whiteColor,
                borderColor = CustomTheme.customColors.default
            )
        ),
        text = "Submit"
    )
}
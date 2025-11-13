package com.example.lib.inputs

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ShortSearchComponent(
    text: String,
    onValueChanged: (String) -> Unit,
    inputState: InputState,
    placeHolder: String,
    modifier: Modifier = Modifier
) {
    BasicSearchComponent(
        text = text,
        onValueChanged = onValueChanged,
        inputState = inputState,
        placeHolder = placeHolder,
        isShort = true
    )
}
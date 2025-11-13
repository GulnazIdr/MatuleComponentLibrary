package com.example.lib.inputs

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lib.theme.CustomTheme
import com.example.lib.theme.inputIcon

@Composable
fun InputComponent(
    text: String,
    onValueChanged: (String) -> Unit,
    inputState: InputState,
    isError: Boolean,
    placeHolder: String,
    modifier: Modifier = Modifier
) {
    var isHintVisible by remember { mutableStateOf(false) }
    var isInputFocused by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .width(inputState.width())
            .height(inputState.height())
            .clip(RoundedCornerShape(inputState.radius()))
            .border(
                1.dp,
                if (isError) inputState.errorInputStyle().errorBorderColor()
                else if(isInputFocused) inputState.initialTextFieldStyle().focusedBorderColor()
                else inputState.initialTextFieldStyle().borderColor(),
                RoundedCornerShape(inputState.radius())
            )
            .background(
                if (isError) inputState.errorInputStyle().errorContainerColor()
                else inputState.initialTextFieldStyle().containerColor()
            )
    ){
        BasicTextField(
            value = text,
            onValueChange = { onValueChanged(it) },
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = 4.dp)
                .onFocusChanged{
                    isHintVisible = !it.isFocused
                    isInputFocused = it.isFocused
                },
            textStyle = inputState.textStyle().copy(
                if (isError) inputState.errorInputStyle().errorMessageColor()
                else inputState.initialTextFieldStyle().textColor()
            ),
            singleLine = true
        )

        if (isHintVisible)
            Text(
                text = placeHolder,
                style = inputState.textStyle(),
                color = inputState.initialTextFieldStyle().placeholderColor()
            )
    }
}

@Preview
@Composable
private fun InputComponentPrev() {
    InputComponent(
        text = "hello",
        onValueChanged = {},
        inputState = InputState.TextField(),
        isError = false,
        placeHolder = "Enter"
    )
}
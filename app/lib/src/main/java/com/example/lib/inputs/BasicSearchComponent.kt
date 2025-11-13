package com.example.lib.inputs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lib.R
import com.example.lib.theme.CustomTheme

@Composable
fun BasicSearchComponent(
    text: String,
    onValueChanged: (String) -> Unit,
    inputState: InputState,
    placeHolder: String,
    isShort: Boolean = false,
    modifier: Modifier = Modifier
) {
    var isHintVisible by remember { mutableStateOf(false) }
    var isInputFocused by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .width(
                    if (isInputFocused && !isShort) 257.dp
                    else if (isShort) 265.dp
                    else inputState.width()
                )
                .height(inputState.height())
                .clip(RoundedCornerShape(inputState.radius()))
                .background(inputState.initialSearchFieldStyle().containerColor())
        ) {
            Icon(
                painter = painterResource(R.drawable.search),
                contentDescription = "search icon",
                modifier = Modifier.padding(start = 14.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))

            BasicTextField(
                value = text,
                onValueChange = { onValueChanged(it) },
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .onFocusChanged {
                        isHintVisible = !it.isFocused
                        isInputFocused = it.isFocused
                    },
                textStyle = inputState.textStyle()
                    .copy(inputState.initialSearchFieldStyle().textColor()),
                singleLine = true
            )

            if (isInputFocused) {
                Icon(
                    painter = painterResource(R.drawable.cross),
                    contentDescription = "cross icon"
                )
                Spacer(modifier = Modifier.width(14.dp))
            }


            if (isHintVisible)
                Text(
                    text = placeHolder,
                    style = inputState.textStyle(),
                    color = inputState.initialSearchFieldStyle().placeholderColor()
                )
        }

        if (!isShort){
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = stringResource(R.string.undo),
                style = CustomTheme.customTypography.captionRegular.copy(
                    color = CustomTheme.customColors.accentColor
                )
            )
        }
    }
}

@Preview
@Composable
private fun BasicSearchComponentPrev() {
    BasicSearchComponent(
        text = "hello",
        onValueChanged = {},
        inputState = InputState.SearchField(),
        placeHolder = "Enter"
    )
}
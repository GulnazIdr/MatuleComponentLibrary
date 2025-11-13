package com.example.lib.buttons

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lib.R
import com.example.lib.theme.CustomTheme

@Composable
fun LoginButton(
    text: String,
    onClick: () -> Unit,
    buttonState: ButtonState,
 //   painter: Painter,
    id: Int =0 ,
    modifier: Modifier = Modifier
) {
    ButtonComponentCommon(
        onClick = {onClick()},
        buttonState = buttonState
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
              //  painter = painter,
                painter = painterResource(R.drawable.yandex),
                contentDescription = "app icon",
                modifier = Modifier.size(32.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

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
}

@Preview
@Composable
private fun LoginButtonPrev() {
    LoginButton(
        onClick = {},
        buttonState = ButtonState.Login(
            ButtonBaseState(
                containerColor = CustomTheme.customColors.whiteColor,
                contentColors = CustomTheme.customColors.blackColor,
                borderColor = CustomTheme.customColors.default
            )
        ),
        text = "Submit",
        id = R.drawable.yandex
        //painter = painterResource(R.drawable.yandex)
    )
}
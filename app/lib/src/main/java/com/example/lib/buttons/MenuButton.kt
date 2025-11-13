package com.example.lib.buttons

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lib.R
import com.example.lib.theme.CustomTheme
import com.example.lib.theme.black
import com.example.lib.theme.green

@Composable
fun MenuButton(
    resultCount: Int,
    onClick: () -> Unit,
    buttonState: ButtonState,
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
                painter = painterResource(R.drawable.res),
                contentDescription = "result icon",
                modifier = Modifier.size(32.dp),
                tint = green
            )

            Spacer(modifier = Modifier.width(17.dp))

            Column {
                Text(
                    text = stringResource(R.string.menu_button_title),
                    fontSize = buttonState.typography().fontSize,
                    fontWeight = buttonState.typography().fontWeight,
                    lineHeight = buttonState.typography().lineHeight,
                    color = black,
                    letterSpacing = buttonState.typography().letterSpacing
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "$resultCount новый результат",
                    fontSize = CustomTheme.customTypography.captionRegular.fontSize,
                    fontWeight = CustomTheme.customTypography.captionRegular.fontWeight,
                    lineHeight = CustomTheme.customTypography.captionRegular.lineHeight,
                    color = CustomTheme.customTypography.captionRegular.color,
                    letterSpacing = CustomTheme.customTypography.captionRegular.letterSpacing
                )
            }
        }
    }
}

@Preview
@Composable
fun MenuButtonPrev() {
    MenuButton(
        resultCount = 1,
        onClick = {},
        buttonState = ButtonState.Menu(
            ButtonBaseState(
                containerColor = CustomTheme.customColors.whiteColor,
                contentColors = CustomTheme.customColors.blackColor,
                borderColor = CustomTheme.customColors.default
            )
        )
    )
}
package com.example.lib.buttons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import kotlin.math.absoluteValue

@Composable
fun CartButton(
    onClick: () -> Unit,
    price: Int,
    buttonState: ButtonState,
    modifier: Modifier = Modifier
) {
    ButtonComponentCommon(
        onClick = {onClick()},
        buttonState = buttonState
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.cart),
                    contentDescription = "cart icon",
                    modifier = Modifier.size(20.dp)
                )

                Spacer(modifier = Modifier.width(16.dp))

                Text(
                    text = stringResource(R.string.cart_button_text),
                    fontSize = buttonState.typography().fontSize,
                    fontWeight = buttonState.typography().fontWeight,
                    lineHeight = buttonState.typography().lineHeight,
                    color = buttonState.typography().color,
                    letterSpacing = buttonState.typography().letterSpacing
                )
            }

            Text(
                text = "$price ₽",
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
private fun CartButtonPrev() {
    CartButton(
        onClick = {},
        buttonState = ButtonState.Big(
            ButtonBaseState(
                containerColor = CustomTheme.customColors.accentColor,
                contentColors = CustomTheme.customColors.whiteColor,
                borderColor = CustomTheme.customColors.default
            )
        ),
        price = 500
    )
}
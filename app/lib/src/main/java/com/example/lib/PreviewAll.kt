package com.example.lib

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lib.buttons.BubbleButton
import com.example.lib.buttons.BubbleState
import com.example.lib.buttons.ButtonBaseState
import com.example.lib.buttons.ButtonComponentCommon
import com.example.lib.buttons.ButtonState
import com.example.lib.buttons.CartButton
import com.example.lib.buttons.CartButtonPrev
import com.example.lib.buttons.LoginButton
import com.example.lib.buttons.MenuButton
import com.example.lib.buttons.MenuButtonPrev
import com.example.lib.theme.CustomTheme
import com.example.lib.theme.white

@Composable
fun PreviewAll(
    modifier: Modifier = Modifier
) {
    Column {
        //big active
        ButtonComponentCommon(
            onClick = {},
            buttonState = ButtonState.Big(
                ButtonBaseState(
                    containerColor = CustomTheme.customColors.accentColor,
                    contentColors = CustomTheme.customColors.whiteColor
                )
            )
        ) { textStyle ->
            Text(
                text = stringResource(R.string.submit_text),
                style = textStyle
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        //big inactive
        ButtonComponentCommon(
            onClick = {},
            buttonState = ButtonState.Big(
                ButtonBaseState(
                    containerColor = CustomTheme.customColors.inActive,
                    contentColors = CustomTheme.customColors.whiteColor
                )
            )
        ) { textStyle ->
            Text(
                text = stringResource(R.string.submit_text),
                style = textStyle
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        //big white
        ButtonComponentCommon(
            onClick = {},
            buttonState = ButtonState.Big(
                ButtonBaseState(
                    borderColor = CustomTheme.customColors.accentColor,
                    contentColors = CustomTheme.customColors.accentColor,
                    containerColor = CustomTheme.customColors.whiteColor
                )
            )
        ) { textStyle ->
            Text(
                text = stringResource(R.string.submit_text),
                style = textStyle
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        //medium active
        ButtonComponentCommon(
            onClick = {},
            buttonState = ButtonState.Medium(
                ButtonBaseState(
                    containerColor = CustomTheme.customColors.accentColor,
                    contentColors = CustomTheme.customColors.whiteColor
                )
            )
        ) { textStyle ->
            Text(
                text = stringResource(R.string.add_customer_text),
                style = textStyle
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        //medium white
        ButtonComponentCommon(
            onClick = {},
            buttonState = ButtonState.Medium(
                ButtonBaseState(
                    borderColor = CustomTheme.customColors.accentColor,
                    containerColor = CustomTheme.customColors.whiteColor,
                    contentColors = CustomTheme.customColors.accentColor
                )
            )
        ) { textStyle ->
            Text(
                text = stringResource(R.string.add_project_text),
                style = textStyle
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        //medium inactive
        ButtonComponentCommon(
            onClick = {},
            buttonState = ButtonState.Medium(
                ButtonBaseState(
                    containerColor = CustomTheme.customColors.inputBgColor,
                    contentColors = CustomTheme.customColors.blackColor
                )
            )
        ) { textStyle ->
            Text(
                text = stringResource(R.string.add_project_text),
                style = textStyle
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        //small active
        ButtonComponentCommon(
            onClick = {},
            buttonState = ButtonState.Small(
                ButtonBaseState(
                    containerColor = CustomTheme.customColors.accentColor,
                    contentColors = CustomTheme.customColors.whiteColor
                )
            )
        ) { textStyle ->
            Text(
                text = stringResource(R.string.add),
                style = textStyle
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        //small white
        ButtonComponentCommon(
            onClick = {},
            buttonState = ButtonState.Small(
                ButtonBaseState(
                    containerColor = CustomTheme.customColors.whiteColor,
                    contentColors = CustomTheme.customColors.accentColor,
                    borderColor = CustomTheme.customColors.accentColor
                )
            )
        ) { textStyle ->
            Text(
                text = stringResource(R.string.remove),
                style = textStyle
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        //small inactive
        ButtonComponentCommon(
            onClick = {},
            buttonState = ButtonState.Small(
                ButtonBaseState(
                    containerColor = CustomTheme.customColors.inActive,
                    contentColors = CustomTheme.customColors.whiteColor
                )
            )
        ) { textStyle ->
            Text(
                text = stringResource(R.string.add),
                style = textStyle
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        //chip active
        ButtonComponentCommon(
            onClick = {},
            buttonState = ButtonState.Chips(
                ButtonBaseState(
                    containerColor = CustomTheme.customColors.accentColor,
                    contentColors = CustomTheme.customColors.whiteColor
                )
            )
        ) { textStyle ->
            Text(
                text = stringResource(R.string.popular),
                style = textStyle
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        //chip inactive
        ButtonComponentCommon(
            onClick = {},
            buttonState = ButtonState.Chips(
                ButtonBaseState(
                    containerColor = CustomTheme.customColors.inputBgColor,
                    contentColors = CustomTheme.customColors.descriptionColor
                )
            )
        ) { textStyle ->
            Text(
                text = stringResource(R.string.popular),
                style = textStyle
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        //cart
        CartButtonPrev()

        Spacer(modifier = Modifier.height(30.dp))

        //menu
        MenuButtonPrev()

        Spacer(modifier = Modifier.height(30.dp))

        //login vk
        LoginButton(
            text =  stringResource(R.string.vk_button_text),
            onClick = {},
            buttonState = ButtonState.Login(ButtonBaseState(
                borderColor = CustomTheme.customColors.inputStrokeColor,
                containerColor = white
            ))
        )

        Spacer(modifier = Modifier.height(30.dp))

        //login yandex
        LoginButton(
            text =  stringResource(R.string.yandex_button_text),
            onClick = {},
            buttonState = ButtonState.Login(ButtonBaseState(
                borderColor = CustomTheme.customColors.inputStrokeColor,
                containerColor = white
            ))
        )

        Spacer(modifier = Modifier.height(30.dp))

        //bubble back
        BubbleButton(
            bubbleState = BubbleState.BackButton(),
            onClick = {}
        )

        //bubble filter
        BubbleButton(
            bubbleState = BubbleState.FilterButton(),
            onClick = {}
        )

        //bubble message
        BubbleButton(
            bubbleState = BubbleState.MessageButton(),
            onClick = {}
        )
    }
}

@Preview
@Composable
private fun PreviewAllPreview() {
    PreviewAll()
}
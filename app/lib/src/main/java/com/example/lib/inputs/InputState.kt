package com.example.lib.inputs

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.lib.theme.CustomTheme
import com.example.lib.theme.error
import com.example.lib.theme.error10

interface InputState {
    fun width(): Dp = 335.dp
    fun height(): Dp = 48.dp
    fun radius(): Dp = 10.dp
    fun errorInputStyle(): ErrorInputStyle = ErrorInputStyle()
    @Composable
    fun initialTextFieldStyle(): InitialTextFieldStyle = InitialTextFieldStyle()
    @Composable
    fun initialSearchFieldStyle(): InitialSearchFieldStyle = InitialSearchFieldStyle()
    @Composable
    fun textStyle(): TextStyle

    class TextField(): InputState{
        @Composable
        override fun textStyle(): TextStyle = CustomTheme.customTypography.textRegular
    }
    class SearchField(): InputState{
        @Composable
        override fun textStyle(): TextStyle = CustomTheme.customTypography.headLineRegular
    }
    class SelectorField(): InputState{

        @Composable
        override fun textStyle(): TextStyle = CustomTheme.customTypography.headLineRegular
    }
}

class ErrorInputStyle(){
    fun errorBorderColor() = error
    fun errorContainerColor() = error10
    fun errorMessageColor() = error
}

class InitialTextFieldStyle(){
    @Composable
    fun containerColor() = CustomTheme.customColors.inputBgColor
    @Composable
    fun focusedBorderColor() = CustomTheme.customColors.accentColor
    @Composable
    fun borderColor() = CustomTheme.customColors.inputIconColor
    @Composable
    fun placeholderColor() = CustomTheme.customColors.captionColor
    @Composable
    fun textColor() = CustomTheme.customColors.blackColor
}

class InitialSearchFieldStyle(){
    @Composable
    fun containerColor() = CustomTheme.customColors.inputBgColor
    @Composable
    fun placeholderColor() = CustomTheme.customColors.captionColor
    @Composable
    fun textColor() = CustomTheme.customColors.blackColor
}

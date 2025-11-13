package com.example.lib.buttons

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.lib.theme.CustomTheme

interface ButtonState {
    fun height(): Dp
    fun width(): Dp
    fun buttonBaseState(): ButtonBaseState
    fun radius(): Dp = 10.dp

    @Composable
    fun typography(): TextStyle

    class Big(
        private val buttonBaseState: ButtonBaseState
    ): ButtonState{
        override fun height() = 56.dp
        override fun width() = 335.dp
        override fun buttonBaseState(): ButtonBaseState = buttonBaseState
        override fun radius(): Dp {
            return super.radius()
        }

        @Composable
        override fun typography(): TextStyle = CustomTheme.customTypography.title3Semibold
    }

    class Medium(
        private val buttonBaseState: ButtonBaseState
    ): ButtonState{
        @Composable
        override fun typography(): TextStyle = CustomTheme.customTypography.textRegular
        override fun buttonBaseState(): ButtonBaseState = buttonBaseState
        override fun height(): Dp = 48.dp
        override fun width(): Dp = 335.dp
        override fun radius(): Dp {
            return super.radius()
        }
    }

    class Chips(
        private val buttonBaseState: ButtonBaseState
    ): ButtonState{
        @Composable
        override fun typography(): TextStyle = CustomTheme.customTypography.textMedium
        override fun buttonBaseState(): ButtonBaseState = buttonBaseState
        override fun height(): Dp = 48.dp
        override fun width(): Dp = 126.dp
        override fun radius(): Dp {
            return super.radius()
        }
    }

    class Small(
        private val buttonBaseState: ButtonBaseState
    ): ButtonState{
        @Composable
        override fun typography(): TextStyle = CustomTheme.customTypography.captionSemibold
        override fun buttonBaseState(): ButtonBaseState = buttonBaseState
        override fun height(): Dp = 40.dp
        override fun width(): Dp = 96.dp
        override fun radius(): Dp {
            return super.radius()
        }
    }

    class Login(
        private val buttonBaseState: ButtonBaseState
    ): ButtonState{
        @Composable
        override fun typography(): TextStyle = CustomTheme.customTypography.title3Medium
        override fun buttonBaseState(): ButtonBaseState = buttonBaseState
        override fun height(): Dp = 60.dp
        override fun width(): Dp = 335.dp
        override fun radius(): Dp = 12.dp
    }

    class Menu (
        private val buttonBaseState: ButtonBaseState
    ): ButtonState{
        @Composable
        override fun typography(): TextStyle = CustomTheme.customTypography.title3Medium
        override fun buttonBaseState(): ButtonBaseState = buttonBaseState
        override fun height(): Dp = 64.dp
        override fun width(): Dp = 335.dp
        override fun radius(): Dp = 0.dp
    }
}

data class ButtonBaseState(
    val containerColor: Color = Color.Unspecified,
    val contentColors: Color = Color.Unspecified,
    val borderColor: Color = Color.Unspecified
)
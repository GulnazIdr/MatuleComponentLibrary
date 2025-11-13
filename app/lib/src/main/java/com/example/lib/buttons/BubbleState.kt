package com.example.lib.buttons

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.lib.R
import com.example.lib.theme.CustomTheme

interface BubbleState {
    fun width(): Dp
    fun height(): Dp
    fun icon(): Int
    fun radius(): Dp = 10.dp
    @Composable
    fun containerColor(): Color = CustomTheme.customColors.inputBgColor

    class BackButton(): BubbleState{
        override fun width(): Dp = 32.dp
        override fun height(): Dp = 32.dp
        override fun icon(): Int = R.drawable.back_icon
        @Composable
        override fun containerColor(): Color = super.containerColor()
        override fun radius(): Dp = super.radius()
    }

    class FilterButton(): BubbleState{
        override fun width(): Dp = 48.dp
        override fun height(): Dp = 48.dp
        override fun icon(): Int = R.drawable.filter_icon
        @Composable
        override fun containerColor(): Color = super.containerColor()
        override fun radius(): Dp = super.radius()
    }

    class MessageButton(): BubbleState{
        override fun width(): Dp = 48.dp
        override fun height(): Dp = 48.dp
        override fun icon(): Int = R.drawable.message_icon
        @Composable
        override fun containerColor(): Color = super.containerColor()
        override fun radius(): Dp = super.radius()
    }
}
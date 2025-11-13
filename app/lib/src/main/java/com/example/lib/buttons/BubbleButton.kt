package com.example.lib.buttons

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import com.example.lib.R

@Composable
fun BubbleButton(
    bubbleState: BubbleState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = Modifier
            .width(bubbleState.width())
            .height(bubbleState.height())
            .clip(RoundedCornerShape(bubbleState.radius()))
            .background(bubbleState.containerColor())
            .clickable(onClick = {onClick()})
    ){
        Icon(
            painter = painterResource(bubbleState.icon()),
            contentDescription = "icon"
        )
    }
}
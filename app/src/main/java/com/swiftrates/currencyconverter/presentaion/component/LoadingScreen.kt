package com.swiftrates.currencyconverter.presentaion.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.swiftrates.currencyconverter.R


@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Column(
        modifier
            .fillMaxSize()
            .background(color = colorResource(R.color.red))
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AutoSizeText(
            text = stringResource(R.string.preparing_your_app_please_wait_a_moment),
            style = TextStyle(
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            ), maxTextSize = 22.sp, minTextSize = 12.sp, modifierForText = Modifier.fillMaxWidth()
        )
//        Text(
//            text = "Preparing your app...Please wait a moment", style = TextStyle(
//                fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White
//            ), textAlign = TextAlign.Center
//        )

        CircularProgressIndicator(
            modifier = Modifier
                .padding(top = 16.dp),
            color = Color.White
        )

    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLoading(modifier: Modifier = Modifier) {
    LoadingScreen()
}
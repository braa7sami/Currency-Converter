package com.swiftrates.currencyconverter.presentaion.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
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
fun ErrorScreen(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier
            .fillMaxSize()
            .background(color = colorResource(R.color.red))
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AutoSizeText(
            text = stringResource(R.string.this_app_requires_an_internet_connection_on_the_first_launch),
            style = TextStyle(
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            ),
            alignment = Alignment.Center,
            maxTextSize = 22.sp,
            minTextSize = 12.sp,
            modifierForText = Modifier.fillMaxWidth()
        )
//        Text(
//            text = "The app needs internet connection in first launch", style = TextStyle(
//                fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White
//            ), textAlign = TextAlign.Center
//        )

        Button(
            onClick = onClick, colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = colorResource(R.color.red)
            ), modifier = Modifier.padding(top = 8.dp)
        ) {
            Text(
                text = "try again".uppercase()
            )
        }

    }
}

@Preview(showBackground = true)
@Composable
fun PreviewError(modifier: Modifier = Modifier) {
    ErrorScreen("of", onClick = {})
}
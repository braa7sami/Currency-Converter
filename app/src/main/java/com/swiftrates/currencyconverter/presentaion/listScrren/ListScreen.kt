package com.swiftrates.currencyconverter.presentaion.listScrren

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.swiftrates.currencyconverter.R
import com.swiftrates.currencyconverter.presentaion.component.AutoSizeText
import com.swiftrates.currencyconverter.presentaion.component.CircularImage
import com.swiftrates.currencyconverter.presentaion.component.getDrawableResIdByName
import com.swiftrates.currencyconverter.presentaion.homeScrren.CurrenciesViewModel
import com.swiftrates.currencyconverter.presentaion.navigation.Screens
import com.swiftrates.currencyconverter.util.Constant.Companion.BASE


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    name: String?,
    navController: NavController = rememberNavController(),
    modifier: Modifier = Modifier,
    viewModel: CurrenciesViewModel,
) {
    var textFieldState by remember {
        mutableStateOf("")
    }
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = colorResource(R.color.red)
                )
                .padding(8.dp)
        ) {

            Column(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Currencies",
                    style = TextStyle(
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    ),
                    modifier = Modifier
                )

                Spacer(modifier = Modifier.height(26.dp))
                OutlinedTextField(
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                            tint = Color.Gray
                        )
                    },
                    placeholder = {
                        AutoSizeText(
                            text = "Country or Currency name...", color = Color.Gray,
                            modifier = Modifier.fillMaxWidth(),
                            maxTextSize = 20.sp,
                            minTextSize = 10.sp,
                            maxLines = 1,
                            alignment = Alignment.CenterStart,
                            style = TextStyle(textAlign = TextAlign.End)
                        )
                    },
                    onValueChange = { textFieldState = it },
                    value = textFieldState,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .background(
                            color = Color.White, shape = RoundedCornerShape(16.dp)
                        ),
                    singleLine = true,
                    textStyle = TextStyle(
                        color = Color.Black,
                        textAlign = TextAlign.Start,
                        fontSize = 18.sp,
                    ), colors = TextFieldDefaults.outlinedTextFieldColors(
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent,
                        cursorColor = Color.Gray,
                        focusedLabelColor = Color.White,
                        unfocusedLabelColor = Color.White
                    ), keyboardOptions = KeyboardOptions()
                )

            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White)
        ) {
            if (viewModel.filter(textFieldState).isEmpty()) {
                item(null) {
                    Text(
                        text = "Not Found",
                        style = TextStyle(
                            fontSize = 18.sp,
                            color = Color.Gray
                        ),
                        textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth()
                    )
                }
            } else {
                items(items = viewModel.filter(textFieldState), key = { it.first }) { stringPair ->

                    val imageResId = getDrawableResIdByName(
                        viewModel.getResIdFromViewModel(stringPair.first).toString(),
                        R.drawable.defaultcurrency
                    )
                    if (stringPair.second.isNotEmpty()) {
                        ListItem(
                            painterResource(imageResId),
                            currencyName = stringPair.second,
                            currencyRate = stringPair.first
                        ) {
                            if (name == BASE) {
                                viewModel.getBaseStateName(it)
                            } else {
                                viewModel.getChangeStateName(it)
                            }
                            viewModel.calculateAfterSelectionFromCountriesList()

                            navController.navigate(Screens.HomeScreen.route) {
                                popUpTo(navController.graph.startDestinationId)
                                launchSingleTop = true
                            }
                        }
                    }

                }
            }

        }
    }

}


@Composable
fun ListItem(
    painter: Painter,
    currencyName: String,
    currencyRate: String,
    modifier: Modifier = Modifier,
    onClick: (String) -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 8.dp)
            .clickable { onClick(currencyRate) },
        verticalAlignment = Alignment.CenterVertically
    ) {
        CircularImage(painter, modifier = Modifier.size(40.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = currencyName,
            style = TextStyle(
                fontSize = 20.sp,
            ),
            maxLines = 1,
            overflow = TextOverflow.Clip,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 4.dp)
        )
        Text(
            text = currencyRate.uppercase(), style = TextStyle(
                fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Gray
            ), maxLines = 1
        )
    }

}


@Preview
@Composable
fun ListItemPreview() {
    ListItem(
        painterResource(R.drawable.br),
        currencyName = "Al sudan",
        currencyRate = "usd"
    )
}
//
//@Preview(showBackground = true)
//@Composable
//fun ListScreenPreview() {
//    ListScreen(
//        "usd"
//    )
//}
package com.swiftrates.currencyconverter.presentaion.homeScrren


import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.android.play.core.review.ReviewManagerFactory
import com.swiftrates.currencyconverter.R
import com.swiftrates.currencyconverter.data.local.dataStore.DataStoreManager
import com.swiftrates.currencyconverter.presentaion.component.AppList
import com.swiftrates.currencyconverter.presentaion.component.AutoSizeText
import com.swiftrates.currencyconverter.presentaion.component.CircularImage
import com.swiftrates.currencyconverter.presentaion.component.MenuViewModel
import com.swiftrates.currencyconverter.presentaion.navigation.Screens
import com.swiftrates.currencyconverter.ui.theme.lightRed
import com.swiftrates.currencyconverter.ui.theme.red
import com.swiftrates.currencyconverter.util.Constant.Companion.BASE
import com.swiftrates.currencyconverter.util.Constant.Companion.CHANGE


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: CurrenciesViewModel,
    menuViewModel: MenuViewModel,
    navController: NavController
) {

    val baseResId = viewModel.getResIdFromViewModel(viewModel.baseStateName.value)
    val changeResId = viewModel.getResIdFromViewModel(viewModel.changeStateName.value)


    ConversationScreen(
        modifier = modifier,
        basePainter = painterResource(baseResId),
        changePainter = painterResource(changeResId),
        baseCurrencyNumber = viewModel.baseStateNumber.value,
        changeCurrencyNumber = viewModel.changeStateNumber.value,
        baseCurrencyName = viewModel.baseStateName.value,
        changeCurrencyName = viewModel.changeStateName.value,
        currency1 = viewModel.baseStateName.value,
        currency2 = viewModel.changeStateName.value,
        textTwo = viewModel.oneRateAgainstOneRate.value,
        baseOnClick = {
            navController.navigate(Screens.ListScreen.route + "/$BASE")
        },
        changeOnClick = {
            navController.navigate(Screens.ListScreen.route + "/$CHANGE")
        },
        innerSectionOnClick = { viewModel.changeRateAgainstRate() },
        viewModel = viewModel, textOne = 1, menuViewModel = menuViewModel
    )

}

fun Context.findActivity(): Activity? {
    return when (this) {
        is Activity -> this
        is ContextWrapper -> baseContext.findActivity()
        else -> null
    }
}

@Composable
fun ConversationScreen(
    basePainter: Painter,
    baseCurrencyName: String,
    baseCurrencyNumber: String,
    changePainter: Painter,
    changeCurrencyName: String,
    changeCurrencyNumber: String,
    textOne: Int,
    textTwo: String,
    currency1: String,
    currency2: String,
    baseOnClick: () -> Unit = {},
    changeOnClick: () -> Unit = {},
    innerSectionOnClick: () -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: CurrenciesViewModel, menuViewModel: MenuViewModel
) {
    val context = LocalContext.current
    val dataStoreManager = DataStoreManager(context)
    var counter by remember { mutableStateOf(0) }
    var showRatingPormpt by rememberSaveable { mutableStateOf(false) }
    val activity = context.findActivity()

    LaunchedEffect(Unit) {
        val count = dataStoreManager.getLaunchCount()
        counter = count
    }

    if (counter in listOf(2, 5, 20, 50)) {
        showRatingPormpt = true
    }
    LaunchedEffect(showRatingPormpt) {
        if (showRatingPormpt && counter in listOf(2, 5, 20, 50)) {
            showRatingPormpt = false
            val manager = ReviewManagerFactory.create(context)
            val request = manager.requestReviewFlow()
            request.addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val reviewInfo = task.result
                    manager.launchReviewFlow(activity!!, reviewInfo)
                }
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()

            .background(color = Color.White)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.34f)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.882f)
                    .background(color = colorResource(R.color.red))
                    .padding(horizontal = 16.dp),
                Alignment.BottomCenter,
            ) {

            }
            BaseConversationSection(
                currencyNumber = baseCurrencyNumber,
                currencyName = baseCurrencyName,
                painter = basePainter,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 80.dp)
            ) {
                baseOnClick()
            }

            InnerSection(
                text1 = textOne,
                text2 = textTwo,
                currency1 = currency1,
                currency2 = currency2,
                modifier = Modifier.align(Alignment.BottomCenter)
            ) {
                innerSectionOnClick()
            }

            AppList(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(horizontal = 8.dp),

                base = viewModel.baseStateName.value,
                change = viewModel.changeStateName.value,

                onRateUsClicked = { menuViewModel.onRateUsClicked(context) },
                onShareClicked = { menuViewModel.onShareClicked(context) },
                onAddRateClicked = {
                    val id = viewModel.returnEntityRateIfExist().id
                    if (viewModel.oneRateAgainstOneRate.value.replace(",", "") != it.toString()) {
                        if (id != -1) {
                            viewModel.getRateFromUser(number = it, id = id)

                        } else {
                            viewModel.getRateFromUser(number = it)

                        }
                    }
                },
                onFeedbackClicked = { menuViewModel.onFeedbackClicked(context) },
                onRemoveClicked = {
                    val id = viewModel.returnEntityRateIfExist().id
                    viewModel.deleteRateFromUser(id = id)
                },
                hint = viewModel.oneRateAgainstOneRate.value,
                isExist = if (viewModel.returnEntityRateIfExist().id != -1) {
                    true
                } else {
                    false
                }
            )

        }
        Spacer(modifier = Modifier.height(15.dp))
        ChangeConversationSection(
            currencyNumber = changeCurrencyNumber,
            currencyName = changeCurrencyName,
            painter = changePainter,
            modifier = Modifier
                .padding(horizontal = 16.dp)
        ) {
            changeOnClick()
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Column(modifier = Modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                AddNumberButton(number = '7') { viewModel.getNumbersFromUser(it) }
                AddNumberButton(number = '4') { viewModel.getNumbersFromUser(it) }
                AddNumberButton(number = '1') { viewModel.getNumbersFromUser(it) }
                AddNumberButton(number = '.') { viewModel.getNumbersFromUser(it) }
            }

            Column(modifier = Modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                AddNumberButton(number = '8') { viewModel.getNumbersFromUser(it) }
                AddNumberButton(number = '5') { viewModel.getNumbersFromUser(it) }
                AddNumberButton(number = '2') { viewModel.getNumbersFromUser(it) }
                AddNumberButton(number = '0') { viewModel.getNumbersFromUser(it) }
            }

            Column(modifier = Modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                AddNumberButton(number = '9') { viewModel.getNumbersFromUser(it) }
                AddNumberButton(number = '6') { viewModel.getNumbersFromUser(it) }
                AddNumberButton(number = '3') { viewModel.getNumbersFromUser(it) }
                DeleteNumberButton(
                    onClick = { viewModel.deleteNumber() },
                    onLongClick = { viewModel.deleteAllNumber() })
            }
        }

    }

}

@Composable
fun BaseConversationSection(
    painter: Painter,
    currencyName: String,
    currencyNumber: String,
    modifier: Modifier = Modifier,
    onClickBaseConver: () -> Unit = {}
) {
    Row(
        modifier = modifier
            .shadow(elevation = 8.dp, shape = RoundedCornerShape(20.dp))
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White)
            .clickable { onClickBaseConver() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier, horizontalAlignment = Alignment.CenterHorizontally) {
            CircularImage(painter)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = currencyName.uppercase(), style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                ), maxLines = 1,
                color = colorResource(R.color.red)
            )
        }
        Spacer(modifier = Modifier.width(4.dp))

        AutoSizeText(
            text = currencyNumber,
            color = colorResource(R.color.red),
            maxLines = 1,
            maxTextSize = 30.sp,
            minTextSize = 12.sp,
            fontWeight = FontWeight.Bold,
            alignment = Alignment.CenterEnd,
            style = TextStyle(textAlign = TextAlign.End), modifier = Modifier.fillMaxWidth()
        )
    }

}


@Composable
fun ChangeConversationSection(
    painter: Painter,
    currencyName: String,
    currencyNumber: String,
    modifier: Modifier = Modifier,
    onClickChangeConver: () -> Unit = {}
) {
    Row(
        modifier = modifier
            .shadow(elevation = 8.dp, shape = RoundedCornerShape(20.dp))
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable { onClickChangeConver() }
            .background(color = colorResource(R.color.red))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier, horizontalAlignment = Alignment.CenterHorizontally) {
            CircularImage(painter)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = currencyName.uppercase(), style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                ), maxLines = 1,
                color = Color.White
            )
        }
        Spacer(modifier = Modifier.width(4.dp))


        AutoSizeText(
            text = currencyNumber,
            maxLines = 1,
            color = Color.White,
            maxTextSize = 30.sp,
            minTextSize = 12.sp,
            fontWeight = FontWeight.Bold,
            alignment = Alignment.CenterEnd,
            style = TextStyle(textAlign = TextAlign.End), modifier = Modifier.fillMaxWidth()
        )
    }

}

@Composable
fun AddNumberButton(
    number: Char,
    modifier: Modifier = Modifier,
    onClick: (Char) -> Unit = {}
) {

    Button(
        onClick = { onClick(number) },
        modifier = modifier
            .size(80.dp)
            .shadow(shape = CircleShape, elevation = 4.dp)
            .clip(CircleShape), colors = ButtonDefaults.buttonColors(
            containerColor = lightRed,
            contentColor = red
        )
    ) {
        Text(
            text = number.toString(), style = TextStyle(
                fontSize = 26.sp, textAlign = TextAlign.Center
            )
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun DeleteNumberButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    onLongClick: () -> Unit
) {

    Box(
        modifier = modifier
            .size(80.dp)
            .shadow(shape = CircleShape, elevation = 4.dp)
            .clip(CircleShape)
            .background(color = red)
            .combinedClickable(onLongClick = onLongClick, onClick = onClick),

        ) {
        Image(
            painter = painterResource(R.drawable.baseline_backspace),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.Center)
                .padding(end = 4.dp)
        )

    }

}

@Composable
fun InnerSection(
    text1: Int,
    currency1: String,
    text2: String,
    currency2: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Row(
        modifier = modifier
            .shadow(elevation = 8.dp, shape = RoundedCornerShape(50.dp), clip = false)
            .fillMaxHeight(0.235f)
            .clip(RoundedCornerShape(50.dp))
            .background(color = Color.White)
            .clickable { onClick() }
            .padding(8.dp)
            .padding(horizontal = 16.dp)
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .background(
                    color = colorResource(R.color.red),
                    shape = CircleShape
                )
                .size(40.dp), contentAlignment = Alignment.Center
        ) {
            Image(
                modifier = Modifier
                    .clickable {
                        onClick()
                    }
                    .size(30.dp),
                painter = painterResource(R.drawable.currency_exchange),
                contentDescription = null,
            )

        }

        Spacer(Modifier.width(4.dp))

        AutoSizeText(
            "$text1 ${currency1.uppercase()} = $text2 ${currency2.uppercase()}",
            style = TextStyle(fontWeight = FontWeight.Bold, color = red),
            maxTextSize = 16.sp,
            minTextSize = 12.sp
        )

    }
}


@Preview(showBackground = true)
@Composable
fun Preview(modifier: Modifier = Modifier) {
    BaseConversationSection(
        painter = painterResource(R.drawable.br),
        currencyName = "usd",
        currencyNumber = "4"
    )
}


@Preview(showBackground = true)
@Composable
fun PreviewButton(modifier: Modifier = Modifier) {
    AddNumberButton('5')
}
//
//@Preview(showBackground = true)
//@Composable
//fun PreviewScreen(modifier: Modifier = Modifier) {
//    ConversationScreen(
//        basePainter = painterResource(R.drawable.br),
//        baseCurrencyName = "usd",
//        baseCurrencyNumber = "20",
//        changePainter = painterResource(R.drawable.br),
//        changeCurrencyName = "eur",
//        changeCurrencyNumber = "10",
//        textOne = 1,
//        textTwo = "1.0",
//        currency1 = "usd",
//        currency2 = "eur"
//    )
//}


@Preview(showBackground = true)
@Composable
fun PreviewDeleteButton(modifier: Modifier = Modifier) {
    DeleteNumberButton(onClick = {}) {}
}

@Preview(showBackground = true)
@Composable
fun PreviewInner(modifier: Modifier = Modifier) {
    InnerSection(
        text1 = 1,
        text2 = "2.0",
        currency1 = "usd",
        currency2 = "eur",
        onClick = {}, modifier = Modifier.height(75.dp)
    )
}

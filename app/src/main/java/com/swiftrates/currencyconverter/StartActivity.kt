package com.swiftrates.currencyconverter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowInsetsControllerCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.swiftrates.currencyconverter.data.local.dataStore.DataStoreManager
import com.swiftrates.currencyconverter.presentaion.component.MenuViewModel
import com.swiftrates.currencyconverter.presentaion.homeScrren.CurrenciesViewModel
import com.swiftrates.currencyconverter.presentaion.navigation.Navigation
import com.swiftrates.currencyconverter.ui.theme.Currency_ConverterTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@AndroidEntryPoint
class StartActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // this change the systemBar item color to white
        WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = false

        val dataStoreManager = DataStoreManager(this)
        CoroutineScope(Dispatchers.IO).launch {
            dataStoreManager.incrementLaunchCount()
        }
        setContent {
            Currency_ConverterTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    val navController = rememberNavController()
                    val viewModel: CurrenciesViewModel = hiltViewModel()
                    val menuViewModel: MenuViewModel = hiltViewModel()
                    Navigation(
                        navController = navController,
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding), menuViewModel = menuViewModel
                    )
//                    AnimateFromBottomStartToTopEnd(Modifier.padding(innerPadding))
//
                }
            }
        }
    }
}

@Composable
fun AnimateFromBottomStartToTopEnd(modifier: Modifier = Modifier) {
    // Coroutine scope for animation
    val scope = rememberCoroutineScope()
    var itemOffset1 by remember { mutableStateOf<Offset?>(null) }
    var itemOffset2 by remember { mutableStateOf<Offset?>(null) }

    val animatedOffset1 = remember {
        androidx.compose.animation.core.Animatable(
            Offset.Zero,
            Offset.VectorConverter
        )
    }

    val animatedOffset2 = remember {
        androidx.compose.animation.core.Animatable(
            Offset.Zero,
            Offset.VectorConverter
        )
    }

    LaunchedEffect(itemOffset1) {
        itemOffset1.let {
            animatedOffset1.snapTo(it!!)
        }

    }

    LaunchedEffect(itemOffset2) {
        itemOffset2.let {
            animatedOffset2.snapTo(it!!)
        }

    }
    Box(modifier = modifier.fillMaxSize()) {
        Box(
            modifier
                .align(Alignment.TopCenter)
                .size(80.dp)
                .background(color = Color.Red)
                .onGloballyPositioned {
                    val positionInRoot = it.positionInRoot()
                    if (itemOffset1 == null) {
                        itemOffset1 = positionInRoot
                    }

                }
                .offset {
                    IntOffset(
                        animatedOffset1.value.x.roundToInt(),
                        animatedOffset1.value.y.roundToInt()
                    )
                }) {
            Text(
                text = "${itemOffset1?.x},${itemOffset1?.y}", style = TextStyle(
                    color = Color.White,
                    fontSize = 25.sp, fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.align(Alignment.Center)
            )

        }

        Button({
            scope.launch(Dispatchers.Main) {
                animatedOffset1.animateTo(
                    itemOffset2!!,
                    animationSpec = tween(durationMillis = 1000)
                )
                animatedOffset2.animateTo(
                    itemOffset1!!,
                    animationSpec = tween(durationMillis = 1000)
                )
            }

        }, modifier = Modifier.align(Alignment.Center)) { Text(text = "Swap") }

        Box(
            modifier
                .align(Alignment.BottomCenter)
                .size(80.dp)
                .background(color = Color.Red)
                .onGloballyPositioned {
                    val positionInRoot = it.positionInRoot()
                    if (itemOffset2 == null) {
                        itemOffset2 = positionInRoot
                    }
                }
                .offset {
                    IntOffset(
                        animatedOffset2.value.x.roundToInt(),
                        animatedOffset2.value.y.roundToInt()
                    )
                }) {
            Text(
                text = "${itemOffset2?.x},${itemOffset2?.y}", style = TextStyle(
                    color = Color.White,
                    fontSize = 25.sp, fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.align(Alignment.Center)
            )
        }

    }
}

fun Offset.toIntOffSet(): IntOffset = IntOffset(x.toInt(), y.toInt())

@Preview
@Composable
fun AnimationPreview(modifier: Modifier = Modifier) {
    AnimateFromBottomStartToTopEnd()
}
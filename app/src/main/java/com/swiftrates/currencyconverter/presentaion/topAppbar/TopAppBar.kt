package com.swiftrates.currencyconverter.presentaion.topAppbar

import androidx.compose.foundation.background
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarWithCustomMenu(onShareClicked: () -> Unit, onSettingClicked: () -> Unit) {
    var expand by remember {
        mutableStateOf(false)
    }

    TopAppBar(modifier = Modifier.background(color = Color.Transparent),
        title = { Text("Converter") }, actions = {
            IconButton(onClick = { expand = true }) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = null,
                    tint = Color.Black
                )
            }
            DropdownMenu(expanded = expand, onDismissRequest = { expand = false }) {
                DropdownMenuItem(
                    text = { Text("Share") },
                    onClick = {
                        expand = false
                        onShareClicked()
                    },
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.Share, contentDescription = null)
                    })
                DropdownMenuItem(
                    text = { Text("Setting") },
                    onClick = {
                        expand = false
                        onSettingClicked()
                    },
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.Settings, contentDescription = null)
                    })

            }
        }

    )
}
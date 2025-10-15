package com.swiftrates.currencyconverter.presentaion.component

import android.annotation.SuppressLint
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MenuViewModel @Inject constructor() : ViewModel() {
    fun onShareClicked(context: Context) {
        val packageName = context.packageName
        val shareBody =
            "Check out swiftRates:https://play.google.com/store/apps/details?id=$packageName"
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "My app")
            putExtra(Intent.EXTRA_TEXT, shareBody)
        }
        context.startActivity(Intent.createChooser(intent, "share via"))
    }

    fun onRateUsClicked(context: Context) {
        val packageName = context.packageName
        val uri = Uri.parse("market://details?id=$packageName")
        val goToMarketIntent = Intent(Intent.ACTION_VIEW, uri)
        val fallBackUri = Uri.parse("https://play.google.com/store/apps/details?id=$packageName")
        val fallBackIntent = Intent(Intent.ACTION_VIEW, fallBackUri)
        try {
            context.startActivity(goToMarketIntent)
        } catch (e: ActivityNotFoundException) {
            context.startActivity(fallBackIntent)
        }
    }


    @SuppressLint("QueryPermissionsNeeded")
    fun onFeedbackClicked(context: Context) {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:")
            putExtra(Intent.EXTRA_EMAIL, arrayOf("braasami20@gamil.com"))
            putExtra(Intent.EXTRA_SUBJECT, "App feedback")
            putExtra(Intent.EXTRA_TEXT, "Hi i have a feedback about your app...")
        }
        if (intent.resolveActivity(context.packageManager) != null) {
            context.startActivity(intent)
        } else {
            Toast.makeText(context, "No email app found", Toast.LENGTH_LONG).show()
        }

    }

}
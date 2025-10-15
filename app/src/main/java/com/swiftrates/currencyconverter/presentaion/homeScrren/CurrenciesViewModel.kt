package com.swiftrates.currencyconverter.presentaion.homeScrren

import android.annotation.SuppressLint
import android.icu.text.NumberFormat
import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.swiftrates.currencyconverter.R
import com.swiftrates.currencyconverter.data.mapper.toDomain
import com.swiftrates.currencyconverter.doamin.model.Countries
import com.swiftrates.currencyconverter.doamin.model.OwnRate
import com.swiftrates.currencyconverter.doamin.repository.CurrencyRepository
import com.swiftrates.currencyconverter.doamin.useCase.GetCurrenciesRatesFromRemoteUesCase
import com.swiftrates.currencyconverter.presentaion.component.getDrawableResIdByName
import com.swiftrates.currencyconverter.util.CountriesCodes
import com.swiftrates.currencyconverter.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.math.BigDecimal
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class CurrenciesViewModel @Inject constructor(
    private val getCurrenciesRatesFromRemoteUesCase: GetCurrenciesRatesFromRemoteUesCase,
    val repository: CurrencyRepository
) : ViewModel() {

    // list the save the number that user enter to show result
    val chars: MutableList<Char> = mutableListOf('0')

    // list has all the saved rate from user
    private var ownRate: List<OwnRate> = listOf()

    //  -------------All the base rate code---------------

    private val _baseStateNumber: MutableState<String> = mutableStateOf("0")
    val baseStateNumber: State<String> = _baseStateNumber

    private val _baseStateName: MutableState<String> = mutableStateOf("usd")
    val baseStateName: State<String> = _baseStateName


    private fun getBaseStateNumber(number: String) {
        _baseStateNumber.value = formatBaseNumber(number)
    }

    fun getBaseStateName(name: String) {
        _baseStateName.value = name
    }

    //  -------------All the change rate code---------------


    private val _changeStateNumber: MutableState<String> = mutableStateOf("0.00")
    val changeStateNumber: State<String> = _changeStateNumber


    private val _changeStateName: MutableState<String> = mutableStateOf("eur")
    val changeStateName: State<String> = _changeStateName

    fun getChangeStateName(name: String) {
        _changeStateName.value = name
    }

    private fun getChangeStateNumber(number: String) {
        if (formatDecimalNumber(BigDecimal(number).toPlainString()) == "") {
            _changeStateNumber.value = formatChangeNumber(number).replace("$", "")
        } else {
            _changeStateNumber.value = formatDecimalNumber(BigDecimal(number).toPlainString())
        }
    }

    // ----------All show one rate against rate----------

    private val _oneRateAgainstOneRate: MutableState<String> = mutableStateOf("0.0")
    val oneRateAgainstOneRate = _oneRateAgainstOneRate

    private fun showRateAgainstRate(number: String) {
        if (formatDecimalNumber(BigDecimal(number).toPlainString()) != "") {
            _oneRateAgainstOneRate.value =
                formatDecimalNumber(BigDecimal(number).toPlainString()).replace("$", "")

        } else {
            _oneRateAgainstOneRate.value = formatChangeNumber(number).replace("$", "")
        }
    }

    fun changeRateAgainstRate() {
        val base = baseStateName.value
        val change = changeStateName.value
        _baseStateName.value = change
        _changeStateName.value = base
        val changeNumber = calculateChangeStateNumber(baseStateNumber.value.replace(",", ""))
        getChangeStateNumber(changeNumber)
    }

    // -----all function that calculate the numbers-----

    fun getNumbersFromUser(text: Char) {
        val baseNumber = adjustNumberFormUser(text)
        getBaseStateNumber(baseNumber)
        val changeNumber = calculateChangeStateNumber(baseNumber)
        getChangeStateNumber(changeNumber)
    }

    private fun adjustNumberFormUser(text: Char): String {
        if (chars.size <= 15) {
            when (text) {
                '0' -> {
                    if (chars.first() != '0') chars.add(text) else {
                        if (chars.size > 1) {
                            chars.add(text)
                        }
                    }
                }

                '.' -> {
                    if ('.' !in chars.joinToString("")) {
                        chars.add(text)
                    }
                }

                else -> {
                    if (chars.size == 1 && chars.first() == '0') {
                        chars.removeAt(0)
                        chars.add(text)
                    } else {
                        chars.add(text)
                    }
                }
            }
        }
        return chars.joinToString("")
    }

    private fun calculateChangeStateNumber(baseNumber: String): String {

        var changeStateValue = 0.0

        var isNotExist = true

        if (ownRate.isNotEmpty()) {
            Log.d("THIS", ownRate.toString())

            ownRate.forEach { entity ->
                if ((entity.base == baseStateName.value || entity.base == changeStateName.value) && (entity.change == baseStateName.value || entity.change == changeStateName.value)) {

                    isNotExist = false

                    if (entity.base == baseStateName.value) {
                        changeStateValue = baseNumber.toDouble() * entity.rate
                        showRateAgainstRate(entity.rate.toString())

                    } else {
                        val number = baseNumber.toDouble() / entity.rate
                        val newRate = 1 / entity.rate
                        changeStateValue = number
                        showRateAgainstRate(newRate.toString())
                    }
                }
            }

            if (isNotExist) {
                when (baseStateName.value) {
                    "usd" -> {
                        val rate = rates.value[changeStateName.value]
                        changeStateValue = rate!! * baseNumber.toDouble()
                        showRateAgainstRate(rate.toString())
                    }

                    else -> {
                        if (changeStateName.value == "usd") {
                            val rate = rates.value[baseStateName.value]
                            val newRate = 1 / rate!!
                            changeStateValue = newRate * baseNumber.toDouble()
                            showRateAgainstRate(newRate.toString())

                        } else {
                            val baseRate = rates.value[baseStateName.value]
                            val newRate = 1 / baseRate!!
                            val changeRate = rates.value[changeStateName.value]
                            changeStateValue = newRate * changeRate!! * baseNumber.toDouble()
                            val rate = newRate * changeRate
                            showRateAgainstRate(rate.toString())

                        }
                    }
                }
            }
        } else {
            when (baseStateName.value) {
                "usd" -> {
                    val rate = rates.value[changeStateName.value]
                    changeStateValue = rate!! * baseNumber.toDouble()
                    showRateAgainstRate(rate.toString())
                }

                else -> {
                    if (changeStateName.value == "usd") {
                        val rate = rates.value[baseStateName.value]
                        val newRate = 1 / rate!!
                        changeStateValue = newRate * baseNumber.toDouble()
                        showRateAgainstRate(newRate.toString())

                    } else {
                        val baseRate = rates.value[baseStateName.value]
                        val newRate = 1 / baseRate!!
                        val changeRate = rates.value[changeStateName.value]
                        changeStateValue = newRate * changeRate!! * baseNumber.toDouble()
                        val rate = newRate * changeRate
                        showRateAgainstRate(rate.toString())

                    }
                }
            }

        }
        return changeStateValue.toString()
    }

    fun deleteNumber() {
        var numberAfterDelete = ""
        if (chars.size > 1) {
            chars.removeAt(chars.lastIndex)
            numberAfterDelete = chars.joinToString("")
            getBaseStateNumber(numberAfterDelete)
            getChangeStateNumber(calculateChangeStateNumber(numberAfterDelete))

        } else if (chars.size == 1) {
            if (chars.first() != '0') {
                chars.removeAt(0)
                chars.add('0')
                numberAfterDelete = chars.joinToString("")
                getBaseStateNumber(numberAfterDelete)
                getChangeStateNumber(calculateChangeStateNumber(numberAfterDelete))

            }
        }
    }

    fun deleteAllNumber() {
        Log.d("THIS", "AKSLKS")
        var numberAfterDelete = ""
        chars.clear()
        chars.add('0')
        numberAfterDelete = chars.joinToString("")
        getBaseStateNumber(numberAfterDelete)
        getChangeStateNumber(calculateChangeStateNumber(numberAfterDelete))
    }

    fun calculateAfterSelectionFromCountriesList() {
        val number = chars.joinToString("")
        val changeNumber = calculateChangeStateNumber(number)
        getChangeStateNumber(changeNumber)
    }

    // -------All functions that add and delete rate from user--------
    // used to get the saved rate form database
    private fun extractOwnRate() {
        viewModelScope.launch {
            repository.getYourOwnRate().collect {
                ownRate = it.map { it.toDomain() }
            }
        }
    }


    // used to get rate form user and save it to database
    fun getRateFromUser(
        base: String = baseStateName.value,
        change: String = changeStateName.value,
        number: Double, id: Int = 0
    ) {
        viewModelScope.launch {
            repository.getRateFromUser(
                base = base,
                change = change,
                number = number,
                id = id
            )
            delay(500L)
            calculateAfterSelectionFromCountriesList()
        }
    }

    // used to delete rate  that saved form the database
    fun deleteRateFromUser(
        base: String = baseStateName.value,
        change: String = changeStateName.value,
        number: Double = 0.0, id: Int = 0
    ) {
        viewModelScope.launch {
            repository.deleteYourOwnRate(
                base = base,
                change = change,
                number = number,
                id = id
            )
            delay(500L)
            calculateAfterSelectionFromCountriesList()
        }
    }

    // used to check if an entity if exist in the list by return id = -1 if not exist
    fun returnEntityRateIfExist(): OwnRate {
        var ownRateEntity = OwnRate(-1, "a", "b", 1.2)
        ownRate.forEach { entity ->
            if ((entity.base == baseStateName.value || entity.base == changeStateName.value) && (entity.change == baseStateName.value || entity.change == changeStateName.value)) {
                ownRateEntity = entity
            }
        }
        return ownRateEntity
    }

    // ------the result from the api call the rates and the countries state---------

    private val _state: MutableStateFlow<UiState> = MutableStateFlow(UiState.Loading)
    val state: StateFlow<UiState> = _state.asStateFlow()

    private var _rates: MutableState<Map<String, Double>> = mutableStateOf(emptyMap())
    private val rates: State<Map<String, Double>> = _rates

    private var _countries: MutableState<Map<String, String>> = mutableStateOf(emptyMap())
    val countries: State<Map<String, String>> = _countries
    private fun getCountriesFromDataBase() {
        viewModelScope.launch {
            repository.getLocalCountries().collect() { countries ->
                getCountries(countries.toDomain())
            }
        }
    }

    private fun getCountries(countries: Countries) {
        _countries.value = countries.countries
    }


    init {
        prepareAppDataInFirstLaunch()
    }


    // the function that used in the first launch for the app
    fun prepareAppDataInFirstLaunch() {
        viewModelScope.launch {
            extractOwnRate()
            getCurrenciesRatesFromRemoteUesCase.invoke().collect {
                when (it) {
                    is Resource.Error -> {
                        _state.value = UiState.Error(it.message!!)
                    }

                    is Resource.Loading -> {
                        _state.value = UiState.Loading
                    }

                    is Resource.Success -> {
                        _state.value = UiState.Success()
                        _rates.value = it.data.usdRates
                        calculateChangeStateNumber(baseStateNumber.value)
                        getCountriesFromDataBase()
                    }
                }
            }

        }
    }


    // ---------helper functions --------

    @Composable
    fun getResIdFromViewModel(name: String): Int {
        val imageName = CountriesCodes.currencyToCountryMap[name.uppercase()] ?: ""
        val resId = getDrawableResIdByName(imageName.toString(), R.drawable.defaultcurrency)
        return resId
    }

    fun filter(s: String): List<Pair<String, String>> {
        val filteredList = if (s.isEmpty()) (countries.value.toList()) else {
            countries.value.toList().filter { pair ->
                pair.first.contains(s, ignoreCase = true) || pair.second.contains(
                    s,
                    ignoreCase = true
                )
            }


        }
        return filteredList
    }

    // ----------------functions used to format the string number---------
    @SuppressLint("NewApi")
    private fun formatCurrencyNumber(number: String): String {
        val formatter = NumberFormat.getNumberInstance(Locale.US)
        return formatter.format(number.toDoubleOrNull()) ?: "0"
    }

    private fun formatBaseNumber(input: String): String {
        if (input.isEmpty()) {
            return ""
        }
        val parts = input.split('.')
        val integerPart = parts[0]
        val formattedInteger = formatCurrencyNumber(integerPart)
        return if (parts.size > 1) {
            "$formattedInteger.${parts[1]}"
        } else {
            formattedInteger
        }

    }

    // it used to format number to show all the decimal part
    private fun formatDecimalNumber(number: String): String {
        val n = ""
        if (number.isNotEmpty() && number.length > 3) {
            if (number.first() == '0') {
                for (i in 2..number.length) {
                    if (number[i] == '0') {
                        continue
                    } else {
                        if (i < number.length - 1) {
                            return number.slice(0..i + 1)
                        } else if (number[i] != '0' && i == number.length - 1) {
                            return number.slice(0..i)
                        }
                    }
                }
            } else {
                return n
            }
        } else {
            return n
        }
        return n
    }

    @SuppressLint("NewApi")
    private fun formatChangeNumber(number: String): String {
        val formatter = NumberFormat.getCurrencyInstance(Locale.US)
        return formatter.format(number.toDoubleOrNull()) ?: "0"
    }

}


sealed class UiState() {
    data object Loading : UiState()
    data class Success(val data: Boolean = true) : UiState()
    data class Error(val message: String) : UiState()
}

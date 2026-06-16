package com.example.mausamapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mausamapp.data.WeatherResponse
import com.example.mausamapp.network.RetrofitInstance
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {

    var weather by mutableStateOf<WeatherResponse?>(null)
        private set

    var loading by mutableStateOf(false)
        private set

    var error by mutableStateOf("")
        private set

    fun getWeather(city: String) {

        viewModelScope.launch {

            loading = true

            try {

                weather = RetrofitInstance.api.getWeather(
                    city,
                    "2c5c112795d021fd91a396643fce05c1"
                )

                error = ""

            } catch (e: Exception) {

                error = e.message ?: "Error"

            }

            loading = false
        }
    }
}
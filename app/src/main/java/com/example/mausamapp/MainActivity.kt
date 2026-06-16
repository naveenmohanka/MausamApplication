package com.example.mausamapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mausamapp.ui.theme.MausamAppTheme
import com.example.mausamapp.viewmodel.WeatherViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MausamAppTheme {
                WeatherScreen()
            }
        }
    }
}

@Composable
fun WeatherScreen(
    vm: WeatherViewModel = viewModel()
) {

    var city by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF4FACFE),
                        Color(0xFF00F2FE)
                    )
                )
            )
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "🌦 Mausam App",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(30.dp))

        OutlinedTextField(
            value = city,
            onValueChange = {
                city = it
            },
            label = {
                Text("Enter City")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

                if (city.isBlank()) {
                    return@Button
                }

                vm.getWeather(city)
            }
        ) {
            Text("Get Weather")
        }

        Spacer(modifier = Modifier.height(30.dp))

        when {

            vm.loading -> {
                CircularProgressIndicator()
            }

            vm.error.isNotEmpty() -> {
                Text(vm.error)
            }

            vm.weather != null -> {

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = vm.weather!!.name,
                            style = MaterialTheme.typography.headlineSmall
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text("🌡 Temperature: ${vm.weather!!.main.temp} °C")

                        Text("💧 Humidity: ${vm.weather!!.main.humidity}%")
                    }
                }
            }
        }
    }
}
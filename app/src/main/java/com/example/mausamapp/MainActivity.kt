package com.example.mausamapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
fun WeatherInfoRow(
    title: String,
    value: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement =
            Arrangement.SpaceBetween
    ) {

        Text(
            text = title,
            color = Color.White
        )

        Text(
            text = value,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}
@Composable
fun WeatherScreen(
    vm: WeatherViewModel = viewModel()
) {

    var city by remember {
        mutableStateOf("")
    }

    val weatherCondition =
        vm.weather?.weather?.firstOrNull()?.main ?: ""

    val gradientColors =
        when (weatherCondition) {

            "Clear" -> listOf(
                Color(0xFFFFB75E),
                Color(0xFFED8F03)
            )

            "Rain" -> listOf(
                Color(0xFF314755),
                Color(0xFF26A0DA)
            )

            "Clouds" -> listOf(
                Color(0xFF757F9A),
                Color(0xFFD7DDE8)
            )

            else -> listOf(
                Color(0xFF0F172A),
                Color(0xFF1E3A8A),
                Color(0xFF38BDF8)
            )
        }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = gradientColors
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(40.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "🌤️",
                    fontSize = 70.sp
                )

                Text(
                    text = "Mausam App",
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Text(
                    text = "Live Weather Forecast",
                    color = Color.White.copy(alpha = 0.7f)
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            OutlinedTextField(
                value = city,
                onValueChange = { city = it },
                leadingIcon = {
                    Icon(
                        Icons.Default.Search,
                        contentDescription = null,
                        tint = Color.White
                    )
                },
                label = {
                    Text(
                        "Search City",
                        color = Color.White.copy(alpha = 0.8f)
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(24.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.White,
                    unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {

                    if (city.isNotBlank()) {
                        vm.getWeather(city)
                    }

                },
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    "Get Weather",
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            when {

                vm.loading -> {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        CircularProgressIndicator(
                            color = Color.White
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text(
                            "Fetching weather...",
                            color = Color.White
                        )
                    }
                }

                vm.error.isNotEmpty() -> {

                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Color.Red.copy(alpha = 0.2f)
                        )
                    ) {

                        Text(
                            text = vm.error,
                            modifier = Modifier.padding(16.dp),
                            color = Color.White
                        )
                    }
                }
                vm.weather == null -> {

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(30.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White.copy(alpha = 0.08f)
                        )
                    ) {

                        Column(
                            modifier = Modifier.padding(30.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            Text(
                                text = "🌎",
                                fontSize = 90.sp
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "Welcome to Mausam App",
                                color = Color.White,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Search any city to get live weather updates",
                                color = Color.White.copy(alpha = 0.8f)
                            )
                        }
                    }
                }

                vm.weather != null -> {

                    val weather = vm.weather!!

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(30.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFF1E293B)
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 12.dp
                        )
                    ) {

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            val emoji =
                                when (weatherCondition) {

                                    "Clear" -> "☀️"
                                    "Rain" -> "🌧️"
                                    "Clouds" -> "☁️"
                                    "Thunderstorm" -> "⛈️"
                                    else -> "🌤️"
                                }

                            Text(
                                text = emoji,
                                fontSize = 72.sp
                            )

                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )

                            Text(
                                text = weather.name,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )

                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )

                            Text(
                                text = "${weather.main.temp}°C",
                                fontSize = 48.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )

                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )

                            Text(
                                text = weatherCondition,
                                color = Color.White,
                                fontSize = 18.sp
                            )

                            Spacer(
                                modifier = Modifier.height(24.dp)
                            )

                            HorizontalDivider(
                                color = Color.White.copy(alpha = 0.3f)
                            )

                            Spacer(
                                modifier = Modifier.height(20.dp)
                            )

                            WeatherInfoRow(
                                "🌡 Temp",
                                "${weather.main.temp} °C"
                            )

                            WeatherInfoRow(
                                "🤒 Feels Like",
                                "${weather.main.feels_like} °C"
                            )

                            WeatherInfoRow(
                                "💧 Humidity",
                                "${weather.main.humidity}%"
                            )

                            WeatherInfoRow(
                                "📊 Pressure",
                                "${weather.main.pressure} hPa"
                            )

                            WeatherInfoRow(
                                "🌬 Wind",
                                "${weather.wind.speed} m/s"
                            )
                        }
                    }
                }
            }
        }
    }
}

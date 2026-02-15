package com.example.week5.data.repository

import com.example.week5.data.model.WeatherResponse
import com.example.week5.data.remote.RetrofitClient
import com.example.week5.util.Result
import retrofit2.HttpException
import java.io.IOException
import com.example.week5.BuildConfig

class WeatherRepository {
    private val apiService = RetrofitClient.weatherApiService
    private val apiKey = BuildConfig.OPENWEATHER_API_KEY

    suspend fun getWeather(city: String): Result<WeatherResponse> {
        return try {
            val response = apiService.getWeather(city, apiKey)
            Result.Success(response)
        } catch (e: IOException) {
            Result.Error(Exception("Internet error: ${e.message}"))
        } catch (e: HttpException) {
            Result.Error(Exception("Server error: ${e.code()}"))
        } catch (e: Exception) {
            Result.Error(Exception("Unknown error: ${e.message}"))
        }
    }
}
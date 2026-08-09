package com.example.icetask1opsc
/*
St10447955 & ST10461896 icetask1opsc
 */
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * RETROFIT SINGLETON: Provides a single instance of Retrofit throughout the app
 */
object RetrofitInstance {
    private const val BASE_URL = "https://jsonplaceholder.typicode.com/"

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
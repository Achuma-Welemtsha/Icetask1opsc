package com.example.icetask1opsc
/*
St10447955 & ST10461896 icetask1opsc
 */
import retrofit2.http.GET

/**
 * WEB SERVICE INTERFACE: Defines the endpoints for the API
 */
interface ApiService {
    @GET("posts/1") // Fetch a single dummy post
    suspend fun getPost(): Post
}
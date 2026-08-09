package com.example.icetask1opsc
/*
St10447955 & ST10461896 icetask1opsc
 */
import com.google.gson.annotations.SerializedName

/**
 * DATA MODEL: Represents a JSON object from the Web Service (JSONPlaceholder API)
 */
data class Post(
    val userId: Int,
    val id: Int,
    val title: String,
    @SerializedName("body")
    val content: String
)
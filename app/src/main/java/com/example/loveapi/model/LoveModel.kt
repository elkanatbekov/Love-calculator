package com.example.loveapi.model

import java.io.Serializable

data class LoveModel(
    val data: Data,
    val error: String,
    val status: String,
) : Serializable
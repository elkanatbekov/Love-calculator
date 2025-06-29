package com.example.loveapi.network

import com.example.loveapi.model.LoveModel
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface LoveApi {
    @GET("lovecalculator")
    fun getPercentage(
        @Query("name1") firstName: String,
        @Query("name2") secondName: String,
        @Header("x-rapidapi-key") key: String = "d14f6cb89amsh7e583337cc4c5b1p16f055jsnc108eaa2483f",
        @Header("x-rapidapi-host") host: String = "love-compatibility-calculator-api-apiverve.p.rapidapi.com",
    ): Call<LoveModel>
}
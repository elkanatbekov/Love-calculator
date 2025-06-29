package com.example.loveapi.di

import android.content.Context
import android.content.SharedPreferences
import com.example.loveapi.Utils
import com.example.loveapi.network.LoveApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun providerPreferences(@ApplicationContext context: Context): SharedPreferences {
        return context.getSharedPreferences("My pref", Context.MODE_PRIVATE)
    }

    @Provides
    @Singleton
    fun provideApi(): LoveApi {
        return Retrofit.Builder()
            .baseUrl("https://love-compatibility-calculator-api-apiverve.p.rapidapi.com/v1/")
            .addConverterFactory(GsonConverterFactory.create()).build().create(LoveApi::class.java)
    }

    @Provides
    @Singleton
    fun providerUtils(): Utils {
        return Utils()
    }
}
package com.ebc.horoscopo_basic.network

import retrofit2.Retrofit
import retrofit2.converter.scalars.ScalarsConverterFactory

object Network {
    private const val BASE_URL = "https://loteriasvarias.onrender.com/"

    val api: HoroscopoApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(ScalarsConverterFactory.create())
            .build()
            .create(HoroscopoApi::class.java)
    }
}
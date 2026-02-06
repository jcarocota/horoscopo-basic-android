package com.ebc.horoscopo_basic.network

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface HoroscopoApi  {
    @GET("horoscopo/fecha")
    suspend fun getHoroscopoPorFecha(
        @Query("dia") dia: Int,
        @Query("mes") mes: Int
    ): Response<String>
}
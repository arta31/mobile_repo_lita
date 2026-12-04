package com.example.lita_3tif.data.api

import com.example.lita_3tif.data.model.CatFactModel
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PATCH
import retrofit2.http.POST

interface CatFactApiService {
    @GET("fact")
    suspend fun getCatFact(): CatFactModel
}
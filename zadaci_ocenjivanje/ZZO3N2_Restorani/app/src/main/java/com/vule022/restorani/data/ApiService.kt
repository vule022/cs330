package com.vule022.restorani.data

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {

    @GET("restorani")
    suspend fun getRestorani(): List<Restoran>

    @POST("restorani")
    suspend fun addRestoran(@Body restoran: Restoran): Restoran

    @PUT("restorani/{id}")
    suspend fun updateRestoran(@Path("id") id: String, @Body restoran: Restoran): Restoran

    @DELETE("restorani/{id}")
    suspend fun deleteRestoran(@Path("id") id: String): Response<Unit>
}

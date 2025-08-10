package com.example.retrofitforassessment.Retrofit

import com.example.retrofitforassessment.Model.Product
import retrofit2.http.GET

interface ApiService {
    @GET("products")
    suspend fun getProducts(): List<Product>
}
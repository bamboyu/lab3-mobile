package com.example.myapplication

import com.google.android.datatransport.BuildConfig
import retrofit2.http.GET
import retrofit2.http.Query

interface PixabayApiService {
    @GET("api/")
    suspend fun searchImages(
        @Query("key") apiKey: BuildConfig.PIXABAY_KEY,
        @Query("q") query: String = "nature",
        @Query("image_type") imageType: String = "photo",
        @Query("page") page: Int,
        @Query("per_page") perPage: Int = 20
    ): PixabayResponse
}
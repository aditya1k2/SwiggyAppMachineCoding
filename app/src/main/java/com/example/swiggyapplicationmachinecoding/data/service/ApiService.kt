package com.example.swiggyapplicationmachinecoding.data.service

import com.example.swiggyapplicationmachinecoding.data.modals.MoviesList
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    companion object {
        const val BASE_URL = "https://www.omdbapi.com/"
        const val END_POINT = ""
        const val API_KEY = "9b205240"
    }

    @GET
    fun fetchMoviesList(
        @Query("apikey") apiKey: String = API_KEY,
        @Query("s") searchKey: String,
        @Query("page") pageNo: Int = 1
    ): Response<MoviesList>

    fun fetchMovieDetails()
}
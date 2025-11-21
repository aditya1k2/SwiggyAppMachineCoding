package com.example.swiggyapplicationmachinecoding.data.modals

import com.google.gson.annotations.SerializedName


//import kotlinx.parcelize.Parcelize

data class MoviesList(
    @SerializedName("Response")
    val response: String? = null,
    @SerializedName("Search")
    val search: List<Search>? = null,
    @SerializedName("totalResults")
    val totalResults: String? = null
)
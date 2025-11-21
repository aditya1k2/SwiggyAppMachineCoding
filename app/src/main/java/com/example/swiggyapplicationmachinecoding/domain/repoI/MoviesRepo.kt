package com.example.swiggyapplicationmachinecoding.domain.repoI

import com.example.swiggyapplicationmachinecoding.data.modals.MoviesList
import com.example.swiggyapplicationmachinecoding.data.repoImpl.ApiResult
import kotlinx.coroutines.flow.Flow

interface MoviesRepo {
    suspend fun fetchMoviesList(searchKey: String): Flow<ApiResult<MoviesList>>
}
package com.example.swiggyapplicationmachinecoding.data.repoImpl

import com.example.swiggyapplicationmachinecoding.data.modals.MoviesList
import com.example.swiggyapplicationmachinecoding.data.service.ApiService
import com.example.swiggyapplicationmachinecoding.domain.repoI.MoviesRepo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class MoviesRepoImpl @Inject constructor(private val apiService: ApiService) : MoviesRepo {

    override suspend fun fetchMoviesList(searchKey: String): Flow<ApiResult<MoviesList>> {
        return flow {
            try {
                emit(ApiResult.Loading())
                val result = apiService.fetchMoviesList(searchKey = searchKey)
                if (result.isSuccessful) {
                    val data = result.body()
                    emit(ApiResult.Success(data = data))
                } else {
                    emit(ApiResult.Error(error = "Something went wrong"))
                }
            } catch (e: Exception) {
                emit(ApiResult.Error(error = "Something went wrong"))
            }
        }.flowOn(Dispatchers.IO)
    }
}

sealed class ApiResult<T>(val data: T? = null, val errorMsg: String? = "") {
    class Success<T>(data: T?) : ApiResult<T>(data = data)
    class Error<T>(error: String) : ApiResult<T>(errorMsg = error)
    class Loading<T>() : ApiResult<T>()
}
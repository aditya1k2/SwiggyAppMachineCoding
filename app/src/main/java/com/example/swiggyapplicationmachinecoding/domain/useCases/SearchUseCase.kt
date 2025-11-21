package com.example.swiggyapplicationmachinecoding.domain.useCases

import com.example.swiggyapplicationmachinecoding.data.modals.MoviesList
import com.example.swiggyapplicationmachinecoding.data.repoImpl.ApiResult
import com.example.swiggyapplicationmachinecoding.domain.repoI.MoviesRepo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchUseCase @Inject constructor(private val searchRepo: MoviesRepo) {
    suspend fun fetchMoviesList(searchKey: String) = searchRepo.fetchMoviesList(searchKey)
}
package com.example.swiggyapplicationmachinecoding.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.swiggyapplicationmachinecoding.data.modals.MoviesList
import com.example.swiggyapplicationmachinecoding.data.repoImpl.ApiResult
import com.example.swiggyapplicationmachinecoding.domain.useCases.SearchUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MoviesViewModel @Inject constructor(private val searchUseCase: SearchUseCase) : ViewModel() {


    private val _movies: MutableStateFlow<ApiResult<MoviesList>> = MutableStateFlow(ApiResult.Loading())
    val movies = _movies.asStateFlow()

    fun fetchMovies(searchKey: String) {
        viewModelScope.launch {
            searchUseCase.fetchMoviesList(searchKey).collect {
                _movies.value = it
            }
        }
    }

}
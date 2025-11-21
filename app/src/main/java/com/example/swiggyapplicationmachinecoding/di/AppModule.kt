package com.example.swiggyapplicationmachinecoding.di

import com.example.swiggyapplicationmachinecoding.data.repoImpl.MoviesRepoImpl
import com.example.swiggyapplicationmachinecoding.data.service.ApiService
import com.example.swiggyapplicationmachinecoding.domain.repoI.MoviesRepo
import com.example.swiggyapplicationmachinecoding.domain.useCases.SearchUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providesRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("")
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build()
    }


    @Provides
    @Singleton
    fun providesOkhttp(): OkHttpClient {
        return OkHttpClient.Builder().build()
    }

    @Provides
    @Singleton
    fun providesApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }


    @Provides
    @Singleton
    fun proviesMoviesRepo(apiService: ApiService): MoviesRepo {
        return MoviesRepoImpl(apiService)
    }


    @Provides
    @Singleton
    fun providesSearchUseCase(moviesRepo: MoviesRepo): SearchUseCase {
        return SearchUseCase(moviesRepo)
    }

}
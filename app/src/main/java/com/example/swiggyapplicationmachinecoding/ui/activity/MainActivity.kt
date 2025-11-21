package com.example.swiggyapplicationmachinecoding.ui.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.swiggyapplicationmachinecoding.R
import com.example.swiggyapplicationmachinecoding.data.repoImpl.ApiResult
import com.example.swiggyapplicationmachinecoding.databinding.ActivityMainBinding
import com.example.swiggyapplicationmachinecoding.ui.adapter.MoviesAdapter
import com.example.swiggyapplicationmachinecoding.ui.viewModel.MoviesViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var mBinding: ActivityMainBinding

    private val mViewModel: MoviesViewModel by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        mBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(mBinding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initView()

        collectData()
    }


    private fun initView() {
        mBinding.searchBtn.setOnClickListener {
            if (mBinding.searchET.text.isNotEmpty() && mBinding.searchET.text.length >= 3) {
                mViewModel.fetchMovies(mBinding.searchET.text.toString())
            }
        }
    }

    private fun collectData() {
        lifecycleScope.launch {
            mViewModel.movies.collect {
                when (it) {
                    is ApiResult.Error -> {}
                    is ApiResult.Loading<*> -> {}
                    is ApiResult.Success -> {
                        mBinding.moviesRV.adapter = MoviesAdapter(it.data?.search ?: emptyList())
                    }
                }
            }
        }
    }
}
package com.example.myapplication

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn

class GalleryViewModel(application: Application) : AndroidViewModel(application) {
    private val analyzer = ImageAnalyzer(application)

    val images = Pager(
        config = PagingConfig(pageSize = 20),
        pagingSourceFactory = {
            GalleryPagingSource(service = RetrofitClient.apiService, analyzer = analyzer)
        }
    ).flow.cachedIn(viewModelScope)
}
package com.example.myapplication

import androidx.paging.PagingSource
import androidx.paging.PagingState

class GalleryPagingSource(
    private val service: PixabayApiService,
    private val analyzer: ImageAnalyzer,
    private val apiKey: String = "55351667-8c9ac5a7079887e33f68d6779",
    private val query: String = "nature"
) : PagingSource<Int, ProcessedImage>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, ProcessedImage> {
        return try {
            val page = params.key ?: 1

            val response = service.searchImages(
                apiKey = apiKey,
                query = query,
                page = page,
                perPage = params.loadSize
            )

            val processedImages = response.hits.map { imageItem ->
                val aiTags = analyzer.analyzeImage(imageItem.webformatURL)
                ProcessedImage(imageItem, aiTags)
            }

            LoadResult.Page(
                data = processedImages,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (response.hits.isEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, ProcessedImage>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }
}
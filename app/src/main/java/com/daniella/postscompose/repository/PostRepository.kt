package com.daniella.postscompose.repository

import com.daniella.postscompose.api.ApiClient
import com.daniella.postscompose.api.ApiInterface
import com.daniella.postscompose.model.Post
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.Dispatcher
import retrofit2.Response

class PostRepository {
    val retrofit = ApiClient.buildApiClient(ApiInterface::class.java)

    suspend fun fetchPosts(): Response<List<Post>>{
        return withContext(Dispatchers.IO){
            retrofit.fetchPosts()
        }
    }
}
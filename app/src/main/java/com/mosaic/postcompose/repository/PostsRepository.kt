package com.mosaic.postcompose.repository


import com.mosaic.postcompose.api.ApiClient
import com.mosaic.postcompose.api.ApiInterface
import com.mosaic.postcompose.model.Comment
import com.mosaic.postcompose.model.Post
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import perfetto.protos.AndroidLogId
import retrofit2.Response

class PostsRepository {
    val retrofit = ApiClient.buildApiClient(ApiInterface::class.java)


    suspend fun fetchPosts(): Response<List<Post>> {
        return withContext(Dispatchers.IO){
            retrofit.fetchPosts()
        }

    }

    suspend fun fetchPostById(postId: Int): Response <Post>{
        return  withContext(Dispatchers.IO){
            retrofit.fetchPostById(postId)
        }
    }

    suspend fun fetchPostComments(postId: Int): Response<List<Comment>>{
        return  withContext(Dispatchers.IO){
            retrofit.fetchPostsComments(postId)
        }
    }
}







package com.mosaic.postcompose.api


import com.mosaic.postcompose.model.Comment
import com.mosaic.postcompose.model.Post
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiInterface {
    @GET("/posts")
    suspend fun fetchPosts(): Response<List<Post>>

    @GET("/posts/{postId}")
    suspend fun fetchPostById(@Path("postId") postId:Int): Response<Post>


    @GET("/posts/{postId}/comments")
    suspend fun fetchPostsComments(@Path("postId") postId: Int) : Response<List<Comment>>

}
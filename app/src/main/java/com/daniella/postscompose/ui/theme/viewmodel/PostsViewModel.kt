package com.daniella.postscompose.ui.theme.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.daniella.postscompose.model.Post
import com.daniella.postscompose.model.UIState
import com.daniella.postscompose.repository.PostRepository
import kotlinx.coroutines.launch

//Class inherits from ViewModel
class PostsViewModel: ViewModel(){
//    Create instance of our repository
val postsRepository = PostRepository()

    private val _posts = MutableLiveData<List<Post>>()
    val posts: LiveData<List<Post>> = _posts

    private val _uiState = MutableLiveData(UIState())
    val uiState: LiveData<UIState> = _uiState

    fun fetchPosts(){
        viewModelScope.launch {
            _uiState.value = uiState.value?.copy(isLoading = true)
            val response = postsRepository.fetchPosts()
            if (response.isSuccessful){
                _posts.value = response.body()
                _uiState.value = uiState.value?.copy(isLoading = false,
                success = "POsts fetched successfully")
            }else{
                _uiState.value = _uiState.value.copy(isLoading = false,
                    error = response.errorBody()?.string())
            }
        }
    }

}
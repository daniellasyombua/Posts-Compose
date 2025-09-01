package com.daniella.postscompose.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.daniella.postscompose.model.Post
import com.daniella.postscompose.model.UIState
import com.daniella.postscompose.ui.theme.viewmodel.PostsViewModel

@Composable
//Launching our screen triggers an API call
//Composable depends on the viewmodel
fun PostsScreen(viewModel: PostsViewModel = viewModel()){
// viewModel.fetchPosts()  - Causes the api to keep fetching endlessly
    val posts by viewModel.posts.observeAsState()
    val uiState by viewModel.uiState.observeAsState(UIState())

//    Solution for the endless call
//    Endures the call happens once and does not trigger an api call
    LaunchedEffect(Unit){
        viewModel.fetchPosts()
    }

    when{
        uiState.isLoading ->{
            Box(Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center){
                CircularProgressIndicator()
            }
        }

        uiState.success != null ->{
            if(posts!=null){
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp))
                { items(posts!!){post -> PostCard(post)} }
            }


        }
        uiState.error != null ->{
            Box(Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center){
                Text(text = uiState.error.toString())
            }

        }
    }
}


//Creating the UI for the posts on the cards
@Composable
fun PostCard(post: Post){
    Card(modifier = Modifier.fillMaxWidth()) {
        Column (modifier = Modifier.fillMaxWidth().padding(16.dp,8.dp)){
            Text(text = post.title, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = post.body)
        }
    }
}
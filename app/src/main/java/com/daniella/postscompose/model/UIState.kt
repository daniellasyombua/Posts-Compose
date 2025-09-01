package com.daniella.postscompose.model

data class UIState(
    var isLoading: Boolean = false,
    var success: String? = null,
    var error: String? = null
)

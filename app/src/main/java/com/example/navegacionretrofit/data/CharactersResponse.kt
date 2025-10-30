package com.example.navegacionretrofit.data

data class CharactersResponse(
    val items: List<Character>,
    val meta: Meta
)

data class Meta(
    val totalItems: Int,
    val itemCount: Int,
    val itemsPerPage: Int,
    val totalPages: Int,
    val currentPage: Int
)
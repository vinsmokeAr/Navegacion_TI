package com.example.navegacionretrofit.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.navegacionretrofit.data.Character
import com.example.navegacionretrofit.data.Transformation
import com.example.navegacionretrofit.network.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CharacterViewModel : ViewModel() {

    private val _characters = MutableStateFlow<List<Character>>(emptyList())
    val characters: StateFlow<List<Character>> = _characters

    private val _selectedCharacter = MutableStateFlow<Character?>(null)
    val selectedCharacter: StateFlow<Character?> = _selectedCharacter

    private val _selectedTransformation = MutableStateFlow<Transformation?>(null)
    val selectedTransformation: StateFlow<Transformation?> = _selectedTransformation

    private var currentPage = 1
    private var isLoading = false

    init {
        loadMoreCharacters()
    }

    fun loadMoreCharacters() {
        if (isLoading) return

        isLoading = true
        viewModelScope.launch {
            try {
                val newCharacters = RetrofitInstance.api.getCharacters(page = currentPage, limit = 20).items
                _characters.value = _characters.value + newCharacters
                currentPage++
            } catch (e: Exception) {
                // Handle error
            }
            finally {
                isLoading = false
            }
        }
    }

    fun getCharacterById(id: Int) {
        viewModelScope.launch {
            try {
                _selectedCharacter.value = RetrofitInstance.api.getCharacterById(id)
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun getTransformationById(id: Int) {
        viewModelScope.launch {
            try {
                _selectedTransformation.value = RetrofitInstance.api.getTransformationById(id)
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}
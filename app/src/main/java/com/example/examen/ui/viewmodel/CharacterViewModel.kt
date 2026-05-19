package com.example.examen.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen.data.model.Character
import com.example.examen.data.network.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class CharacterUiState {
    data object Loading : CharacterUiState()
    data class Success(
        val characters: List<Character>,
        val isLoadingMore: Boolean = false,
        val searchQuery: String = "",
        val genderFilter: String? = null
    ) : CharacterUiState()
    data class Error(val message: String) : CharacterUiState()
}

class CharacterViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<CharacterUiState>(CharacterUiState.Loading)
    val uiState: StateFlow<CharacterUiState> = _uiState.asStateFlow()

    private val service = RetrofitInstance.service
    private val allCharacters = mutableListOf<Character>()
    private var currentOffset = 0
    private var hasMore = true
    private var searchQuery = ""
    private var genderFilter: String? = null

    companion object {
        private const val PAGE_SIZE = 50
    }

    init {
        fetchCharacters()
    }

    fun fetchCharacters() {
        currentOffset = 0
        allCharacters.clear()
        hasMore = true
        searchQuery = ""
        genderFilter = null
        viewModelScope.launch {
            _uiState.value = CharacterUiState.Loading
            try {
                val chars = service.getCharacters(limit = PAGE_SIZE, skip = 0)
                allCharacters.addAll(chars)
                hasMore = chars.size == PAGE_SIZE
                currentOffset = chars.size
                emitFilteredState()
                preloadRemaining()
            } catch (e: Exception) {
                _uiState.value = CharacterUiState.Error(
                    e.localizedMessage ?: "An unexpected error occurred"
                )
            }
        }
    }

    private suspend fun preloadRemaining() {
        while (hasMore) {
            val chars = service.getCharacters(limit = PAGE_SIZE, skip = currentOffset)
            allCharacters.addAll(chars)
            hasMore = chars.size == PAGE_SIZE
            currentOffset += chars.size
            emitFilteredState()
        }
    }

    private val filteredCharacters: List<Character>
        get() = allCharacters.filter { char ->
            val matchesSearch = searchQuery.isBlank() ||
                char.name.contains(searchQuery, ignoreCase = true)
            val matchesGender = genderFilter == null ||
                char.gender.equals(genderFilter, ignoreCase = true)
            matchesSearch && matchesGender
        }

    private fun emitFilteredState(isLoadingMore: Boolean = false) {
        val filtered = filteredCharacters
        _uiState.value = CharacterUiState.Success(
            characters = filtered,
            isLoadingMore = isLoadingMore,
            searchQuery = searchQuery,
            genderFilter = genderFilter
        )
    }

    fun updateSearchQuery(query: String) {
        searchQuery = query
        emitFilteredState()
    }

    fun updateGenderFilter(gender: String?) {
        genderFilter = gender
        emitFilteredState()
    }

    fun loadMore() {
        if (!hasMore) return
        val currentState = _uiState.value
        if (currentState is CharacterUiState.Success && currentState.isLoadingMore) return
        viewModelScope.launch {
            emitFilteredState(isLoadingMore = true)
            try {
                val chars = service.getCharacters(limit = PAGE_SIZE, skip = currentOffset)
                allCharacters.addAll(chars)
                hasMore = chars.size == PAGE_SIZE
                currentOffset += chars.size
                emitFilteredState()
            } catch (e: Exception) {
                emitFilteredState()
            }
        }
    }
}

package com.example.examen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.examen.ui.screens.CharacterListScreen
import com.example.examen.ui.theme.ExamenTheme
import com.example.examen.ui.viewmodel.CharacterViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExamenTheme {
                val viewModel: CharacterViewModel = viewModel()
                val uiState by viewModel.uiState.collectAsState()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CharacterListScreen(
                        uiState = uiState,
                        onRetry = { viewModel.fetchCharacters() },
                        onLoadMore = { viewModel.loadMore() },
                        onSearchQueryChange = { viewModel.updateSearchQuery(it) },
                        onGenderFilterChange = { viewModel.updateGenderFilter(it) },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

package com.example.techstore

import androidx.compose.runtime.Composable
import com.example.techstore.navigation.AppNavigation
import com.example.techstore.ui.theme.TechStoreTheme

@Composable
fun App() {
    TechStoreTheme {
        AppNavigation()
    }
}
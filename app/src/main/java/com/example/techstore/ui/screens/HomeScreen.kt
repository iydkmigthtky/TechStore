package com.example.techstore.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.techstore.data.ProductCatalog
import com.example.techstore.ui.components.ProductCard
import androidx.compose.foundation.layout.statusBarsPadding

@Composable
fun HomeScreen(
    onProductClick: (Int) -> Unit, // передаем айди нажатого товара
    onFavoritesClick: () -> Unit   // переход в избранное
) {
    Column(
        modifier = Modifier.fillMaxSize().statusBarsPadding().padding(16.dp)
    ) {
        Text(
            text = "Каталог товаров",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Button(
            onClick = onFavoritesClick,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text("Перейти в избранное")
        }

        LazyColumn {
            items(ProductCatalog.products) { product ->
                ProductCard(
                    product = product,
                    onClick = { onProductClick(product.id) }
                )
            }
        }
    }
}
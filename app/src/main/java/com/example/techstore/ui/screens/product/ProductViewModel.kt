package com.example.techstore.ui.screens.product

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import com.example.techstore.data.ProductCatalog
import com.example.techstore.navigation.ProductDetails

class ProductViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    //получаем айди товара из навигации
    private val route = savedStateHandle.toRoute<ProductDetails>()
    val product = ProductCatalog.findById(route.productId)

    //состояние количества
    var quantity by mutableIntStateOf(1)
        private set

    //состояние избранного
    var isFavorite by mutableStateOf(false)
        private set

    //итоговая стоимость (вычисляется автоматически)
    val totalPrice: Int
        get() = (product?.price ?: 0) * quantity

    fun increaseQuantity() {
        quantity++
    }

    fun decreaseQuantity() {
        if (quantity > 1) {
            quantity--
        }
    }

    fun toggleFavorite() {
        isFavorite = !isFavorite
    }
}
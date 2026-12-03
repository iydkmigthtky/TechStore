package com.example.techstore.data

import com.example.techstore.model.Product
import com.example.techstore.R

object ProductCatalog {
    val products = listOf(
        Product(
            id = 1,
            name = "Ноутбук",
            price = 500000,
            description = "Для работы и учёбы",
            imageResId = R.drawable.laptop
        ),
        Product(
            id = 2,
            name = "Смартфон",
            price = 300000,
            description = "Для повседневных задач",
            imageResId = R.drawable.phone
        ),
        Product(
            id = 3,
            name = "Наушники",
            price = 50000,
            description = "Для прослушивания музыки",
            imageResId = R.drawable.headphones
        )
    )

    fun findById(id: Int): Product? { //поиск товара
        return products.find { it.id == id }
    }
}
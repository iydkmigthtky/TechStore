package com.example.techstore.ui.screens.product

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.techstore.model.Product

@Composable
fun ProductScreen(
    product: Product?,
    quantity: Int,
    totalPrice: Int,
    isFavorite: Boolean,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onFavoriteClick: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        if (product == null) {
            Text("Товар не найден", fontSize = 20.sp)
        } else {
            Image(
                painter = painterResource(id = product.imageResId),
                contentDescription = product.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(text = product.name, fontSize = 24.sp)
            Text(text = "${product.price} ₽ за единицу", fontSize = 18.sp)
            Text(text = product.description, modifier = Modifier.padding(vertical = 8.dp))

            Row {
                Button(onClick = onDecrease) { Text("−") }
                Text(
                    text = "$quantity",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
                Button(onClick = onIncrease) { Text("+") }
            }

            Text(text = "Итого: $totalPrice ₽", fontSize = 18.sp)

            Button(
                onClick = onFavoriteClick,
                modifier = Modifier.padding(top = 16.dp)
            ) {
                Text(if (isFavorite) "В избранном" else "В избранное")
            }
        }

        Button(
            onClick = onBack,
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text("Назад")
        }
    }
}
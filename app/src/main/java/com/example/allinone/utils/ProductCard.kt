package com.example.allinone.utils

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.allinone.R
import com.example.allinone.domain.model.Product

@Composable
fun ProductCard(
    product: Product,
    onAddToCart: () -> Unit,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit
) {
    ElevatedCard() {
        Row(modifier = Modifier.padding(10.dp)) {
            AsyncImage(
                model = product.thumbnail,
                contentDescription = null
            )
            Column(modifier = Modifier.padding(10.dp)) {
                Text(product.name)
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("$" + product.price.toString())
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.wrapContentWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (product.quantity > 0) {
                            IconBtn(onIncrement, R.drawable.plus_one)
                            Text(product.quantity.toString())
                            IconBtn(onDecrement, R.drawable.outline_minimize_24)
                        } else
                            IconBtn(
                                onClick = onAddToCart, R.drawable.shopping_cart_24
                            )
                    }
                }
                }
            }
        }

    }

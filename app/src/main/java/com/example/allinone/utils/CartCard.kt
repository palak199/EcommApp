package com.example.allinone.utils

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.allinone.R
import com.example.allinone.data.local.entity.CartObject

@Composable
fun CartCard(cartObject: CartObject, onSubtract: () -> Unit, onAdd: () -> Unit) {
    ElevatedCard() {

        Row(modifier = Modifier.padding(10.dp)) {
            AsyncImage(
                model = cartObject.thumbnail,
                contentDescription = null,
                // onError = painterResource(R.drawable.error_24)
            )
            Column(modifier = Modifier.padding(10.dp)) {
                Text(cartObject.name)
                Text("$" + cartObject.price.toString())
                Row(
                    horizontalArrangement = Arrangement.End,
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconBtn(onAdd, R.drawable.plus_one)
                    Text(cartObject.qty.toString())
                    IconBtn(onSubtract, R.drawable.outline_minimize_24)
                }
            }

        }
    }}

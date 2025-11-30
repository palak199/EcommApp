package com.example.allinone.presentation.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.allinone.presentation.viewmodel.CartListViewModel
import com.example.allinone.ui.theme.Typography
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.allinone.R
import com.example.allinone.data.local.entity.CartObject
import com.example.allinone.utils.CartCard
import com.example.allinone.utils.FullWidthButton
import com.example.allinone.utils.IconBtn

@Composable
fun CartList(
    navController: NavController,
    vm: CartListViewModel = hiltViewModel<CartListViewModel>()) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            bottomBar = {
                FullWidthButton(
                    text = "Checkout",
                    icon = R.drawable.checkout,
                    onClick = { navController.navigate("cartList") },
                )
            }
        ) { padding ->
            val cartState = vm.cartUIState.collectAsState().value
            Column(
                modifier = Modifier.padding(padding)
                    .fillMaxSize()
            ) {
                Text("Cart", style = Typography.headlineLarge)
                if (cartState.isLoading) {
                    CircularProgressIndicator()
                } else if (cartState.message.isNotEmpty()) {
                    Text(cartState.message)
                } else if (cartState.data.isNotEmpty()) {
                    LazyColumn {
                        items(cartState.data) { item ->
                            CartCard(
                                item,
                                onAdd = { vm.onClickAdd(item.productId) },
                                onSubtract = { vm.onClickReduce(item.productId) })
                            Spacer(modifier = Modifier.padding(10.dp))
                        }
                    }
                } else {
                    Text("Cart is empty")
                }
            }
        }
    }


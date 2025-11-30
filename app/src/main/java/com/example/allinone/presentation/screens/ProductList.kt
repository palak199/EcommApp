import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.allinone.R
import com.example.allinone.presentation.viewmodel.CartListViewModel
import com.example.allinone.presentation.viewmodel.ProductListViewModel
import com.example.allinone.utils.FullWidthButton
import com.example.allinone.utils.ProductCard

@Composable
fun ProductList(
    navController: NavController,
    prodVM: ProductListViewModel = hiltViewModel(),
    cartVM: CartListViewModel = hiltViewModel(),
    modifier: Modifier
) {
    val data = prodVM.products.collectAsLazyPagingItems()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            FullWidthButton(
                text = "Go to Cart ($${prodVM.cartSum.collectAsState().value})",
                icon = R.drawable.shopping_cart_24,
                onClick = { navController.navigate("cartList") },
            )
        }
    ) { padding ->
        Column(
            modifier = modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            Text("Products", style = androidx.compose.material3.MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(20.dp))
            when(data.loadState.refresh) {
                is LoadState.Loading -> {
                    // Full screen loading (first load)
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
                }

                is LoadState.Error -> {
                    Text("Error while fetching")
                }
                is LoadState.NotLoading -> {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp)
                            .weight(1f)
                    ) {
                        items(data.itemCount) { idx ->
                            data[idx]?.let { product ->
                                ProductCard(
                                    product,
                                    onAddToCart = { prodVM.onClickAddToCart(product) },
                                    onIncrement = {
                                        cartVM.onClickAdd(product.id)
                                        Log.d("plk", "ProductList: ${product.name} incremented")
                                    },
                                    onDecrement = {
                                        cartVM.onClickReduce(product.id)
                                        Log.d("plk", "ProductList: ${product.name} decremented")
                                    }
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                            }
                        }
                    }
                }
            }

        }
    }
}

package com.example.markeplaceappcompose.presentation.screens


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.markeplaceappcompose.presentation.ui.productcard.ProductList
import com.example.markeplaceappcompose.presentation.ui.searchbar.SearchBar
import com.example.markeplaceappcompose.presentation.viewmodel.product.ProductViewModel



@Composable
fun HomeScreen(
    productViewModel: ProductViewModel,
    navController: NavController
) {
    var searchQuery by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(8.dp)
    ) {
        SearchBar(
            query = searchQuery,
            onQueryChange = { searchQuery = it },
            active = false,
            onActiveChange = {}
        )
        ProductList(
            productViewModel = productViewModel,
            navController = navController,
            searchQuery = searchQuery
        )
    }
}
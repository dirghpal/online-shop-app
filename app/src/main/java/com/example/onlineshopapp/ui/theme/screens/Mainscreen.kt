package com.example.onlineshopapp.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import com.example.onlineshopapp.viewModel.MainViewModel

@Composable
fun Mainscreen(modifier: Modifier = Modifier) {
    val ViewModel = remember{MainViewModel()}

    val banners by ViewModel.banners.observeAsState(emptyList())

    val showbannersloading = banners.isEmpty()

    ConstraintLayout (modifier = modifier.background(Color.White)){
        val (scrollist,BottomMenu) = createRefs()

        LazyColumn(
            modifier = Modifier
            .fillMaxSize()
            .constrainAs(scrollist) {
                top.linkTo(parent.top)
                bottom.linkTo(parent.bottom)
                end.linkTo(parent.start)

            }
        ){
            item{
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 48.dp ,start = 16.dp,end = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Column{
                        Text("Welcome back ", color = Color.Black)
                    }
                }
            }
        }
    }
}









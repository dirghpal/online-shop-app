package com.example.onlineshopapp.viewModel

import androidx.lifecycle.ViewModel
import com.example.onlineshopapp.repository.MainRepository

class MainViewModel () : ViewModel (){
    private val repository = MainRepository()
    val banners = repository.loadBanners()


}
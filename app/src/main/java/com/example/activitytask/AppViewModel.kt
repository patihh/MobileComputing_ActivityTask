package com.example.activitytask

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

data class Item(
    val name: String,
    val quantity: Int
)

class AppViewModel : ViewModel() {
    var username = mutableStateOf("")
    var items = mutableStateListOf<Item>()

    fun addItem(name: String, qty: Int) {
        items.add(Item(name, qty))
    }
}
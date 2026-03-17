package com.android.jetpackapplication

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    var name by mutableStateOf("")
    private set
    var names by  mutableStateOf(listOf<String>())
    private set

    fun onNameChange(newName: String){
        name = newName
    }

    fun addName(){
        val trimmed = name.trim()
        if(trimmed.isNotEmpty()){
            names = names + trimmed
            name = ""
        }
    }
    fun removeName(name: String){
        names = names - name
    }

}
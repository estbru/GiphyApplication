package com.example.giphyapplication.presentation.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.giphyapplication.data.models.Gif

class SharedViewModel : ViewModel() {
    private val _selectedGif = MutableLiveData<Gif?>()
    val selectedGif: LiveData<Gif?> get() = _selectedGif

    fun setSelectedGif(gif: Gif?) {
        _selectedGif.value = gif
    }
}

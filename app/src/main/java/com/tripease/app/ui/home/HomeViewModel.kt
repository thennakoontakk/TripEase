package com.tripease.app.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class HomeViewModel : ViewModel() {

    private val _text = MutableLiveData<String>().apply {
        value = "Welcome to TripEase! \n\nDiscover amazing destinations and plan your perfect trip."
    }
    val text: LiveData<String> = _text
}
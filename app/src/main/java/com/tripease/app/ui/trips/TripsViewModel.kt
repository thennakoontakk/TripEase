package com.tripease.app.ui.trips

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TripsViewModel : ViewModel() {

    private val _text = MutableLiveData<String>().apply {
        value = "My Trips\n\nYour planned and completed trips will appear here."
    }
    val text: LiveData<String> = _text
}
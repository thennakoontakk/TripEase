package com.tripease.app.ui.profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SignupViewModel : ViewModel() {

    private val _text = MutableLiveData<String>().apply {
        value = "Sign Up"
    }
    val text: LiveData<String> = _text
}
package com.example.truthbookapp.viewModel.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.truthbookapp.datastore.TokenManager
import com.example.truthbookapp.viewModel.AuthViewModel

class AuthViewModelFactory(
    private val tokenManager: TokenManager
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {
            return AuthViewModel(tokenManager) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
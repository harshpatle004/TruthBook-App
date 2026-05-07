package com.example.truthbookapp.viewModel

import com.example.truthbookapp.datastore.TokenManager
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.truthbookapp.viewModel.state.AuthState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(private val tokenManager: TokenManager) : ViewModel(){

    private val _authState = MutableStateFlow<AuthState>(AuthState.Loading)
    val authState : StateFlow<AuthState> = _authState

    init {
        checkUser()
    }

  private  fun checkUser(){

      viewModelScope.launch {
          tokenManager.tokenFlow.collect { token ->

            _authState.value =   if(!token.isNullOrEmpty()){
                AuthState.Authenticated
            }else{
                AuthState.Unauthenticated
            }

          }
      }
    }



}
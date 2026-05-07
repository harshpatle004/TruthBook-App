package com.example.truthbookapp.viewModel

import androidx.lifecycle.ViewModel
import com.example.truthbookapp.viewModel.state.LoginState
import com.example.truthbookapp.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    private val _state = MutableStateFlow(LoginState())

    val state = _state.asStateFlow()

    private val repository = AuthRepository()



    fun onIdentifierChange(identifier : String){

        _state.value = _state.value.copy(
            identifier = identifier
        )
    }

    fun onPasswordChange(password : String){
        _state.value = _state.value.copy(
            password = password
        )
    }



    fun login() {

        val currentState = _state.value

        if (currentState.identifier.isBlank()) {

            _state.value = _state.value.copy(
                errorMessage = "Email/username is required"
            )

            return
        }

        if (currentState.password.isBlank()) {

            _state.value = _state.value.copy(
                errorMessage = "Password is required"
            )

            return
        }

        viewModelScope.launch {

            _state.value = _state.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {

                val response = repository.login(
                    identifier = currentState.identifier,
                    password = currentState.password
                )

                if (response.isSuccessful) {

                    _state.value = _state.value.copy(
                        isLoading = false ,
                        isLoggedIn = true
                    )

                } else {

                    _state.value = _state.value.copy(
                        isLoading = false,
                        errorMessage = "Invalid credentials"
                    )

                }

            } catch (e: Exception) {

                _state.value = _state.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                )

            }

        }

    }

}
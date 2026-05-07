package com.example.truthbookapp.viewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.truthbookapp.repository.AuthRepository
import com.example.truthbookapp.viewModel.event.SignupEvent
import com.example.truthbookapp.viewModel.state.SignupState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SignupViewModel {
}
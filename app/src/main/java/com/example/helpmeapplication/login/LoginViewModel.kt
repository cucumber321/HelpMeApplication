package com.example.helpmeapplication.login

import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.launch


class LoginViewModel(private val loginRepo: LoginRepo) : ViewModel() {
    companion object {
        const val TAG = "LoginViewModel"

        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val loginRepo = LoginRepo()
                LoginViewModel(loginRepo = loginRepo)
            }
        }
    }

    var uiState by mutableStateOf(LoginUiState())
        private set

    fun onEmailChange(value: String) {
        val emailError = when {
            value.isBlank() -> "Please fill in your email"
            !android.util.Patterns.EMAIL_ADDRESS.matcher(value).matches() -> "Invalid email format"
            else -> null
        }
        uiState = uiState.copy(email = value, emailError = emailError, errorMessage = null)
    }

    fun resetEmailState(){
        uiState = uiState.copy(emailError = "")
    }

    fun onPasswordChange(value: String) {
        val passwordError = when {
            value.isBlank() -> "Please fill your password"
            else -> null
        }
        uiState = uiState.copy(password = value, passwordError = passwordError, errorMessage = null)
    }

    fun resetPasswordState(){
        uiState = uiState.copy(passwordError = "")
    }

    fun login(email: String,password: String, context: Context) {

        onEmailChange(email)
        onPasswordChange(password)

        if ((uiState.emailError != null) || (uiState.passwordError != null)) {
            uiState = uiState.copy(errorMessage = "Please fix the errors above")
            return
        }

        uiState = uiState.copy(isLoading = true, errorMessage = null)
        Log.i(TAG, "Login initiated for: $email")

         viewModelScope.launch {
             try {
                 loginRepo.loginWithEmailPassword(email, password)
                 uiState = uiState.copy(isLoginSuccess = true)
             }catch(e: Exception){
                 uiState = uiState.copy(errorMessage = e.message)
             }finally {
                 uiState = uiState.copy(isLoading = false)
                 if(uiState.isLoginSuccess) Toast.makeText(context,"Login Success!",Toast.LENGTH_SHORT).show()

             }
        }
    }
}
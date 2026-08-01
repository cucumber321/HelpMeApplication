package com.example.helpmeapplication.signIn

import android.annotation.SuppressLint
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

class SignInViewModel(private val signInRepo: SignInRepo) : ViewModel() {
    companion object {
        const val TAG = "SignInViewModel"

        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val signInRepo = SignInRepo()
                SignInViewModel(signInRepo = signInRepo)
            }
        }
    }

    var uiState by mutableStateOf(SignInUiState())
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
            value.length<8 -> "Password must include at least 8 characters"
            else -> null
        }
        uiState = uiState.copy(password = value, passwordError = passwordError, errorMessage = null)
    }

    fun onConfirmPasswordChange(value: String) {
        val passwordError = when {
            value.isBlank() -> "Please fill your password"
            value.length<8 -> "Password must include at least 8 characters"
            value!=uiState.password -> "Confirm password must be same as password"
            else -> null
        }
        uiState = uiState.copy(confirmPassword = value, confirmPasswordError = passwordError, errorMessage = null)
    }

    @SuppressLint("ShowToast")
    fun signIn(email: String, password: String, context: Context) {

        onEmailChange(email)

        if ((uiState.emailError != null) || (uiState.passwordError != null)) {
            uiState = uiState.copy(errorMessage = "Please fix the errors above")
            return
        }

        uiState = uiState.copy(isLoading = true, errorMessage = null)
        Log.i(TAG, "Login initiated for: $email")

        viewModelScope.launch {
            try {
                signInRepo.signInWithEmailPassword(email, password)
                uiState = uiState.copy(isSignInSuccess = true)
            }catch(e: Exception){
                uiState = uiState.copy(errorMessage = e.message)
            }finally {
                uiState = uiState.copy(isLoading = false)
                if(uiState.isSignInSuccess) Toast.makeText(context,"Sign in Success!",Toast.LENGTH_SHORT).show()
            }
        }
    }
}
package com.example.helpmeapplication.signIn

data class SignInUiState(
    val email: String = "",
    val password: String = "",
    val confirmPassword:String="",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String?=null,
    val isSignInSuccess: Boolean = false,
)
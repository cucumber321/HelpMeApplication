package com.example.helpmeapplication.signIn

import com.example.helpmeapplication.general.supabase
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email

class SignInRepo{
    suspend fun signInWithEmailPassword(userEmail:String, userPassword:String){
        try{
            supabase.auth.signUpWith(Email){
                email=userEmail
                password=userPassword
            }
        }catch(e: Exception){
            throw Exception("Sign in failed: ${e.message}", e)
        }
    }
}
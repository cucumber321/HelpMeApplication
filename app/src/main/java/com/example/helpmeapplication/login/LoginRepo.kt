package com.example.helpmeapplication.login

import com.example.helpmeapplication.general.supabase
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email

class LoginRepo{

    suspend fun loginWithEmailPassword(userEmail:String, userPassword:String){
        try{
            supabase.auth.signInWith(Email){
                email=userEmail
                password=userPassword
            }
        }catch(e: Exception){
            throw Exception("Login failed: ${e.message}", e)
        }
    }
}
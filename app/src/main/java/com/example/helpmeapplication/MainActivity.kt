package com.example.helpmeapplication

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.helpmeapplication.signIn.SignInPage
import com.example.helpmeapplication.ui.theme.HelpMeApplicationTheme
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.exception.AuthRestException
import io.github.jan.supabase.auth.providers.builtin.OTP
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import kotlinx.serialization.Serializable

val supabase = createSupabaseClient(
    supabaseUrl = "https://xcnsqvvuqclsalswuphz.supabase.co",
    supabaseKey = "sb_publishable_vI21jHbJdZr8eGuMWLR7lg_aoN98dRj",
) {
    install(Postgrest)
    install(Auth)
}

@Serializable
data class Test(
    val id:Int=0,
    val value:String=""
)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HelpMeApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SignInPage(
                        modifier=Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    suspend fun sendDataToSupabase(value:String) {
        try {
            // 1. Create data instance
            val newProfile = Test(
                id=0,
                value=value
            )
            // 2. Target the "profiles" table and insert the object
            supabase
                .from("Test")
                .insert(newProfile)

            Log.d("", "eee")
        } catch (e: Exception) {
            e.printStackTrace() // Handle network or parsing exceptions here
        }
    }
    suspend fun signInWithEmailOTP(userEmail:String){
        try {
            supabase.auth.signInWith(OTP) {
                email = userEmail
            }
        } catch (e: AuthRestException) {
            Log.e("MainActivity", "Authentication error: ${e.error}", e)
        } catch (e: Exception) {
            Log.e("MainActivity", "Unknown error during sign in", e)
        }
    }
}


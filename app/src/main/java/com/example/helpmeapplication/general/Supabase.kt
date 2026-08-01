package com.example.helpmeapplication.general

import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

val supabase = createSupabaseClient(
    supabaseUrl = "https://xcnsqvvuqclsalswuphz.supabase.co",
    supabaseKey = "sb_publishable_vI21jHbJdZr8eGuMWLR7lg_aoN98dRj",
) {
    install(Postgrest)
    install(Auth)
}
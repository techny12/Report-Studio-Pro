package com.customreport.generator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContentView
import androidx.core.splashscreen.SplashScreen.Companion.installView
import com.customreport.generator.services.FirebaseAuthService
import com.customreport.generator.ui.MainActivity
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class App : ComponentActivity() {
    @Inject
    lateinit var firebaseAuthService: FirebaseAuthService

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Install splash screen
        val splashScreen = installView(this)

        // Initialize Firebase Auth
        firebaseAuthService.initialize()

        setContentView(R.layout.activity_main)

        // Show splash screen
        splashScreen.apply {
            setKeepOnScreenCondition { firebaseAuthService.isAuthInitialized() }
            setOnExit { () ->
                // Navigate to main activity after auth is initialized
                startActivity(MainActivity.createIntent(this@App))
            }
        }
    }
}

fun App.Companion.createIntent(context: android.content.Context): android.content.Intent {
    return android.content.Intent(context, App::class.java)
}
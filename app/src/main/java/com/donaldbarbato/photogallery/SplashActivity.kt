package com.donaldbarbato.photogallery

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

// Donald Barbato
// SDC 340 - 4.4 Performance Assessment: Photo Gallery
// 12/01/2026

/**
 * Splash screen shown when the app launches.
 * Displays the app logo, the title "My Photo Gallery", and the developer's name,
 * then opens the main gallery screen after a short delay.
 */
class SplashActivity : AppCompatActivity() {

    // How long the splash screen stays visible (milliseconds)
    private val splashDelayMs = 3000L

    private val handler = Handler(Looper.getMainLooper())

    // Opens the main gallery and closes the splash so Back won't return to it
    private val openMainActivity = Runnable {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Hide the action bar so the splash fills the whole screen
        supportActionBar?.hide()

        // Start the timer to move to the main screen
        handler.postDelayed(openMainActivity, splashDelayMs)
    }

    override fun onDestroy() {
        super.onDestroy()
        // Cancel the timer if the user leaves the splash screen early
        handler.removeCallbacks(openMainActivity)
    }
}
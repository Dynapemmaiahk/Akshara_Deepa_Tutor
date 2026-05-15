// FILE: app/src/main/java/com/aksharadeeptutor/ui/activity/SplashActivity.kt
// PURPOSE: Two-second branded launch screen that routes to login or dashboard.
package com.aksharadeeptutor.ui.activity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.aksharadeeptutor.databinding.ActivitySplashBinding
import com.aksharadeeptutor.util.RepositoryProvider
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val userRepository = RepositoryProvider.userRepository(this)
        lifecycleScope.launch {
            delay(2_000L)
            val destination = if (userRepository.isLoggedIn()) MainActivity::class.java else LoginActivity::class.java
            startActivity(Intent(this@SplashActivity, destination))
            finish()
        }
    }
}

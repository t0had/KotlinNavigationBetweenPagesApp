package com.goman.navigationbetweenpagesapp

import android.content.Intent
import com.goman.navigationbetweenpagesapp.databinding.ActivityMainBinding
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupNavigationListeners()
    }

    private fun setupNavigationListeners() {
        // Навигация на существующую LoginActivity
        binding.btnNavigateToLogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

        // Навигация на существующую ProfileActivity с передачей данных
        binding.btnNavigateToProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java).apply {
                putExtra("USER_NAME", "John Doe")
                putExtra("USER_EMAIL", "john@example.com")
            }
            startActivity(intent)
        }

        // Навигация на существующую SettingsActivity с ожиданием результата
        binding.btnNavigateToSettings.setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivityForResult(intent, REQUEST_CODE_SETTINGS)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_CODE_SETTINGS && resultCode == RESULT_OK) {
            val settingsResult = data?.getStringExtra("SETTINGS_RESULT")
            // Обработка результата из существующей SettingsActivity
            showResult(settingsResult)
        }
    }

    companion object {
        private const val REQUEST_CODE_SETTINGS = 1001
    }
}

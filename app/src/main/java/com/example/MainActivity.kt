package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.data.CitizenDatabase
import com.example.data.CitizenRepository
import com.example.ui.BarishalCivicApp
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Support Edge-to-Edge full bleed layout as instructed in standard guidelines!
        enableEdgeToEdge()

        // 1. Initialize local persistent SQLite database with clean architecture pattern
        val database = CitizenDatabase.getDatabase(applicationContext)

        // 2. Initialize the repository pattern to abstract database accesses
        val repository = CitizenRepository(database.citizenDao())

        // 3. Setup central state management via our ViewModel Factory
        val viewModelFactory = CitizenViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, viewModelFactory)[CitizenViewModel::class.java]

        setContent {
            MyApplicationTheme {
                // Launch our beautiful localized divisional citizens app
                BarishalCivicApp(viewModel = viewModel)
            }
        }
    }
}

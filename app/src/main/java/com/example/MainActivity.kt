package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.local.PolyBookDatabase
import com.example.data.local.UserPreferencesStore
import com.example.data.remote.PaymentVerificationService
import com.example.data.repository.PolyBookRepository
import com.example.ui.navigation.PolyBookNavApp
import com.example.ui.theme.PolyBookTheme
import com.example.ui.viewmodel.PolyBookViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = PolyBookDatabase.getInstance(applicationContext)
        val preferencesStore = UserPreferencesStore(applicationContext)
        val paymentService = PaymentVerificationService()
        val repository = PolyBookRepository(
            db = database,
            prefs = preferencesStore,
            paymentService = paymentService
        )

        setContent {
            PolyBookTheme {
                val viewModel: PolyBookViewModel = viewModel(
                    factory = PolyBookViewModel.factory(repository)
                )
                PolyBookNavApp(viewModel = viewModel)
            }
        }
    }
}

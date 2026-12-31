package com.example

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.Coil
import coil.ImageLoader
import coil.decode.SvgDecoder
import com.example.data.local.PolyBookDatabase
import com.example.data.local.UserPreferencesStore
import com.example.data.remote.PaymentVerificationService
import com.example.data.repository.PolyBookRepository
import com.example.domain.model.AppThemeMode
import com.example.ui.navigation.PolyBookNavApp
import com.example.ui.theme.PolyBookTheme
import com.example.ui.viewmodel.PolyBookViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        Coil.setImageLoader(
            ImageLoader.Builder(applicationContext)
                .components {
                    add(SvgDecoder.Factory())
                }
                .crossfade(true)
                .build()
        )

        val database = PolyBookDatabase.getInstance(applicationContext)
        val preferencesStore = UserPreferencesStore(applicationContext)
        val paymentService = PaymentVerificationService()
        val repository = PolyBookRepository(
            db = database,
            prefs = preferencesStore,
            paymentService = paymentService,
            appContext = applicationContext
        )

        setContent {
            val viewModel: PolyBookViewModel = viewModel(
                factory = PolyBookViewModel.factory(repository)
            )
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val systemDark = isSystemInDarkTheme()
            val useDarkTheme = when (uiState.appThemeMode) {
                AppThemeMode.SYSTEM -> systemDark
                AppThemeMode.LIGHT -> false
                AppThemeMode.DARK -> true
            }

            DisposableEffect(useDarkTheme) {
                enableEdgeToEdge(
                    statusBarStyle = if (useDarkTheme) {
                        SystemBarStyle.dark(AndroidColor.TRANSPARENT)
                    } else {
                        SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
                    },
                    navigationBarStyle = if (useDarkTheme) {
                        SystemBarStyle.dark(AndroidColor.TRANSPARENT)
                    } else {
                        SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
                    }
                )
                onDispose {}
            }

            PolyBookTheme(darkTheme = useDarkTheme) {
                PolyBookNavApp(
                    viewModel = viewModel,
                    isDarkTheme = useDarkTheme
                )
            }
        }
    }
}

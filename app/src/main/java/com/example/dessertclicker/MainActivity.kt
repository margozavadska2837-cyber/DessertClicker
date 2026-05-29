package com.example.dessertclicker

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
private const val TAG = "MainActivityLifecycle"

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate викликано - Активність створюється")
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(text = "Стеж за логами в Logcat", fontSize = 20.sp)
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart викликано - Додаток стає видимим")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume викликано - Додаток готовий до взаємодії")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause викликано - Додаток частково втрачає фокус")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop викликано - Додаток сховано")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy викликано - Активність повністю знищена")
    }
}
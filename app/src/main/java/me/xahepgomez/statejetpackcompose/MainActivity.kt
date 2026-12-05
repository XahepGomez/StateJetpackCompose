package me.xahepgomez.statejetpackcompose

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import me.xahepgomez.statejetpackcompose.ui.theme.StateJetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Log.i("my-app", "Crear MainActivity id=${hashCode()}")
        setContent {
            CalculadoraIVA()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.i("my-app", "onStart MainActivity id=${hashCode()}")
    }

    override fun onResume() {
        super.onResume()
        Log.i("my-app", "onResume MainActivity id=${hashCode()}")
    }

    override fun onPause() {
        super.onPause()
        Log.i("my-app", "onPause MainActivity id=${hashCode()}")
    }

    override fun onStop() {
        super.onStop()
        Log.i("my-app", "onStop MainActivity id=${hashCode()}")
    }

    override fun onRestart() {
        super.onRestart()
        Log.i("my-app", "onRestart MainActivity id=${hashCode()}")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i("my-app", "onDestroy MainActivity id=${hashCode()}")
    }
}

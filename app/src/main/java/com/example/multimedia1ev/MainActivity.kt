package com.example.multimedia1ev

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.multimedia1ev.ui.theme.Multimedia1evTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Multimedia1evTheme {
                Reservation()

            }
        }
    }
}

@Composable
fun Reservation() {
   // TODO implementa aquí el ejercicio

}

@Preview(showBackground = true)
@Composable
fun ReservationPreview() {
    Multimedia1evTheme {
        Reservation()
    }
}
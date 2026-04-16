package com.example.myapplicationca

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            DashboardScreen(
                onProfileClick = {
                    val intent = Intent(this, ProfileActivity::class.java)
                    intent.putExtra("NAME", "Lakshita")
                    intent.putExtra("AGE", 20)
                    intent.putExtra("DISEASE", "Fever")
                    startActivity(intent)
                }
            )
        }
    }
}

@Composable
fun DashboardScreen(onProfileClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = onProfileClick, modifier = Modifier.padding(8.dp)) {
            Text("Patient Profile")
        }
        Button(onClick = {}, modifier = Modifier.padding(8.dp)) {
            Text("Appointments")
        }
        Button(onClick = {}, modifier = Modifier.padding(8.dp)) {
            Text("Billing")
        }
    }
}
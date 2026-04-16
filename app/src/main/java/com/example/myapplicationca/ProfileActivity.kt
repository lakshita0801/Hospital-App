package com.example.myapplicationca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class ProfileActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val name = intent.getStringExtra("NAME")
        val age = intent.getIntExtra("AGE", 0)
        val disease = intent.getStringExtra("DISEASE")

        setContent {
            ProfileScreen(name, age, disease)
        }
    }
}

@Composable
fun ProfileScreen(name: String?, age: Int, disease: String?) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        BoxItem("Name: $name")
        BoxItem("Age: $age")
        BoxItem("Disease: $disease")
    }
}
@Composable
fun BoxItem(text: String) {
    Text(
        text = text,
        fontSize = 20.sp,
        modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth(0.8f)
            .border(1.dp, Color.Black)
            .padding(12.dp)
    )
}
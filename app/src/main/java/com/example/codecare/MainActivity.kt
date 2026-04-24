package com.example.codecare

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CodeCareApp()
        }
    }
}
@Composable
fun CodeCareApp() {

    var tip by remember { mutableStateOf("Select a category") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Code Care",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card {
            Text(
                text = tip,
                modifier = Modifier.padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 🔵 CATEGORY BUTTONS

        Button(
            onClick = { fetchTip(1) { tip = it } },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("C++ Tip")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = { fetchTip(2) { tip = it } },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("OOP Tip")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = { fetchTip(3) { tip = it } },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("DBMS Tip")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = { fetchTip(4) { tip = it } },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Android Tip")
        }
    }
}fun fetchTip(id: Int, onResult: (String) -> Unit) {

    RetrofitInstance.api.getPost(id)
        .enqueue(object : retrofit2.Callback<Post> {

            override fun onResponse(
                call: retrofit2.Call<Post>,
                response: retrofit2.Response<Post>
            ) {
                val post = response.body()

                if (post != null) {
                    onResult(post.title + "\n\n" + post.body)
                } else {
                    onResult("No data found")
                }
            }

            override fun onFailure(call: retrofit2.Call<Post>, t: Throwable) {
                onResult("Error: ${t.message}")
            }
        })
}
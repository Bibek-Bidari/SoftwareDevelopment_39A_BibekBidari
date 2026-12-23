package com.example.myapplication.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Factory
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import com.example.myapplication.ui.theme.MyApplicationTheme

class ProfileActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                ProfileBody2()
            }
        }
    }
}

@Composable
fun ProfileBody2() {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(R.drawable.images),
                    contentDescription = null,
                    modifier = Modifier.clip(shape = CircleShape)
                )
                Spacer(modifier = Modifier.width(20.dp))

                Column(

                ) {
                    Text("Bibek", style = TextStyle(fontWeight = FontWeight.Bold))
                    Text("bibek@gmail.com")

                    ElevatedButton(
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Blue
                        ),

                        onClick = {

                        }) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Edit, contentDescription = null)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Edit Profile")
                        }
                    }
                }

            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            )
            {
                Icon(Icons.Default.Factory, contentDescription = null)
                Text(
                    "Favourites", modifier = Modifier
                        .weight(5f)
                        .padding(start = 20.dp)
                )
                Icon(Icons.Default.MoreHoriz, contentDescription = null)
            }
            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            )
            {
                Icon(Icons.Default.Factory, contentDescription = null)
                Text(
                    "Favourites", modifier = Modifier
                        .weight(5f)
                        .padding(start = 20.dp)
                )
                Icon(Icons.Default.MoreHoriz, contentDescription = null)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            )
            {
                Icon(Icons.Default.Factory, contentDescription = null)
                Text(
                    "Favourites", modifier = Modifier
                        .weight(5f)
                        .padding(start = 20.dp)
                )
                Icon(Icons.Default.MoreHoriz, contentDescription = null)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                TextButton(onClick = {}) {
                    Text(
                        "Logout",
                        style = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    )
                }
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileBody2Preview() {
    MyApplicationTheme {
        ProfileBody2()
    }
}
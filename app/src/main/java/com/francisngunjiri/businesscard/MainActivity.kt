package com.francisngunjiri.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold // It's good practice to keep this if you use Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource // Import this
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.francisngunjiri.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BusinessCard(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun BusinessCard(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF26A69A)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.android_logo),
            contentDescription = "Android Logo",
            modifier = Modifier.background(Color(0xFF073042))
        )
        Text(
            text = stringResource(id = R.string.full_name), // Use stringResource()
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = stringResource(id = R.string.title), // Use stringResource()
        )
    }
    Column(
        modifier = modifier.fillMaxSize().padding(bottom = 24.dp), // Consider if you want this Column to also fillMaxSize or adjust its size and padding
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.Start
    ) {
        Row(verticalAlignment = Alignment.CenterVertically,
            modifier = modifier.padding(bottom = 8.dp)){
            Icon(Icons.Default.Phone, contentDescription = "Phone Number")
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = stringResource(id = R.string.phone_number), // Use stringResource()
        )
        }
        Row(verticalAlignment = Alignment.CenterVertically,
            modifier = modifier.padding(bottom = 8.dp)){
            Icon(Icons.Default.Person, contentDescription = "TikTok Handle")
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = stringResource(id = R.string.tiktok_handle_one), // Use stringResource()
        )
        }
        Row(verticalAlignment = Alignment.CenterVertically,
            modifier = modifier.padding(bottom = 8.dp)){
            Icon(Icons.Default.Person, contentDescription = "TikTok Handle")
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = stringResource(id = R.string.tiktok_handle_two), // Use stringResource()
        )
        }
        Row(verticalAlignment = Alignment.CenterVertically,
            modifier = modifier.padding(bottom = 8.dp)){
            Icon(Icons.Default.Email, contentDescription = "Email")
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = stringResource(id = R.string.email), // Use stringResource()
        )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    BusinessCardTheme {
        BusinessCard()
    }
}

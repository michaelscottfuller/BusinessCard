package com.example.mfullerbusicard

import android.content.Context
import android.media.Image
import android.os.Bundle

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.clickable
import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.compose.material3.Icon
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mfullerbusicard.ui.theme.MFullerBusiCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MFullerBusiCardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BusinessCard(
                        name = "Androidsss",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun BusinessCard(name: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        DisplaySection(
            modifier = Modifier.align(Alignment.Center)
        )

        ContactSection(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp))
    }
}


@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    MFullerBusiCardTheme {
        BusinessCard("Androidsss")
    }
}


@Composable
fun DisplaySection(
    modifier: Modifier = Modifier
) {

    val images = listOf(
        R.drawable.godzillaheadshot,
        R.drawable.godzillaheadshot2
    )

    var currentIndex by remember {mutableStateOf(0)}

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(id = images[currentIndex]),
            contentDescription = null,
            modifier = Modifier.clickable{
                currentIndex = (currentIndex + 1) % images.size
            }
        )

        Spacer(Modifier.height(16.dp))

        Text(
            "Michael Fuller",
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp
        )

        Text("Dork Dorkyton")
    }
}


@Composable
fun ContactSection(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.Start
    ) {
        PhoneSection((Modifier),context)
        GitHubSection(Modifier,context)
        EmailSection(Modifier,context)
    }
}


@Composable
fun PhoneSection(
    modifier: Modifier = Modifier, context: Context
){
    Row(
        modifier = Modifier.clickable {
            val intent = Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:9563695022")
            )
            context.startActivity(intent)
        }
    ) {
        Icon(
            imageVector = Icons.Default.Phone,
            contentDescription = "Phone Icon"
        )
        Text("956-369-5022", color = Color.Blue)
    }
}


@Composable
fun GitHubSection(
    modifier: Modifier = Modifier, context: Context
) {
    Row(
        modifier = Modifier.clickable {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://github.com/michaelscottfuller")
            )
            context.startActivity(intent)
        }
    ) {
        Icon(
            imageVector = Icons.Default.Edit,
            contentDescription = "Github"
        )
        Text("github.com/michaelscottfuller",
            color = Color.Blue,
        )
    }
}


@Composable
fun EmailSection(
    modifier: Modifier = Modifier, context: Context
) {
    Row(
        modifier = Modifier.clickable {
            val intent = Intent(
                Intent.ACTION_SENDTO,
                Uri.parse("mailto:michaelscottfuller@gmail.com"))
            context.startActivity(intent)
        }
    ) {
        Icon(
            imageVector = Icons.Default.Email,
            contentDescription = "Email Icon"
        )
        Text("michaelscottfuller@gmail.com",
            color = Color.Blue)
    }
}


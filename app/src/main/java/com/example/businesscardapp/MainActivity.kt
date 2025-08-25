package com.example.businesscardapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscardapp.ui.theme.BusinessCardAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BusinessCardApp()

                }
            }
        }
    }
}

@Composable
fun BusinessCardApp(modifier : Modifier = Modifier) {
    Column(modifier = modifier
        .fillMaxWidth()
        .background(Color(0xFF3ddc84)),
        verticalArrangement = Arrangement.Center
    ) {
        DeveloperIntro(modifier = Modifier.weight(1f))
        DeveloperDescription(modifier = Modifier.weight(1f))
    }
}

@Composable
fun DeveloperIntro(modifier : Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
            .padding(top = 50.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.android_logo),
            contentDescription = "Android logo image",
            modifier = modifier
                .height(100.dp)
                .width(100.dp)
                .padding(top = 50.dp)
                .background(Color.Black)
        )
        Text(
            text = stringResource(R.string.developer_name),
            fontWeight = FontWeight.Bold,
            fontSize = 35.sp,
            modifier = modifier.padding(top = 16.dp)
        )
        Text(
            text = stringResource(R.string.description),
            textAlign = TextAlign.Justify,
            fontSize = 20.sp
        )
    }
}

@Composable
fun DeveloperDescription(modifier : Modifier= Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(bottom = 40.dp),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.phone),
            textAlign = TextAlign.Justify,
        )
        Text(
            text = stringResource(R.string.share),
            textAlign = TextAlign.Justify
        )
        Text(
            text = stringResource(R.string.gmail_address),
            textAlign = TextAlign.Justify
        )

    }
}
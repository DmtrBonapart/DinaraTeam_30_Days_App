package com.example.dinarateam_30_days_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.dinarateam_30_days_app.ui.theme.PPCalendarTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PPCalendarTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Scaffold(
                        topBar = {
                            TopAppBar(
                                title = {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Spacer(modifier = Modifier.width(10.dp))

                                        Image(
                                            painter = painterResource(R.drawable.logo2),
                                            contentDescription = "Логотип приложения",
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier
                                                .size(50.dp)
                                                .clip(CircleShape)
                                                .padding(end = 0.dp)
                                        )

                                        Spacer(modifier = Modifier.width(20.dp))

                                        Text(
                                            text = "NatureFood Calendar",
                                            style = MaterialTheme.typography.headlineMedium,
                                            textAlign = TextAlign.Start,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                },
                                colors = TopAppBarDefaults.topAppBarColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier
                                    .clip(
                                        MaterialTheme.shapes.medium.copy(
                                            topStart = androidx.compose.foundation.shape.CornerSize(0.dp),
                                            topEnd = androidx.compose.foundation.shape.CornerSize(0.dp)
                                        )
                                    )
                            )
                        },
                        content = { paddingValues ->
                            MainScreen(modifier = Modifier.padding(paddingValues))
                        }
                    )
                }
            }
        }
    }
}

// Аналогично обновите Preview функции...
@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun MainActivityLightPreview() {
    PPCalendarTheme(darkTheme = false) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Spacer(modifier = Modifier.width(10.dp))

                                Image(
                                    painter = painterResource(R.drawable.logo2),
                                    contentDescription = "Логотип приложения",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(50.dp)
                                        .clip(CircleShape)
                                        .padding(end = 0.dp)
                                )

                                Spacer(modifier = Modifier.width(20.dp))

                                Text(
                                    text = "NatureFood Calendar",
                                    style = MaterialTheme.typography.headlineMedium,
                                    textAlign = TextAlign.Start,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            titleContentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .clip(
                                MaterialTheme.shapes.medium.copy(
                                    topStart = androidx.compose.foundation.shape.CornerSize(0.dp),
                                    topEnd = androidx.compose.foundation.shape.CornerSize(0.dp)
                                )
                            )
                    )
                },
                content = { paddingValues ->
                    MainScreen(modifier = Modifier.padding(paddingValues))
                }
            )
        }
    }
}
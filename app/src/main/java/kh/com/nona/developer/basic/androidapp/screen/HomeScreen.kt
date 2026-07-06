package kh.com.nona.developer.basic.androidapp.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import kh.com.nona.developer.basic.androidapp.Greeting

@Composable
fun HomeScreen() {
    Scaffold(
        modifier = Modifier.fillMaxSize()
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.primary)
    ) { innerPadding ->
        innerPadding
        Column(
            Modifier.background(
                color = MaterialTheme.colorScheme.primaryContainer
            ),
            verticalArrangement = Arrangement.Center,
        ) {
            Text("PLease Login ")
            Text("Your Account ")
        }
    }
}

@Preview(showBackground = false)
@Composable
fun HomeScreenPreview(){
    HomeScreen()
}

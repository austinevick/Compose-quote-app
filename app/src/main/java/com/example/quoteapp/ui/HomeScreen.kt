package com.example.quoteapp.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quoteapp.R
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = koinViewModel()
) {

    val state = viewModel.uiState.collectAsState().value
    val timeLeft = viewModel.timeLeft.collectAsState().value


    Scaffold(
        containerColor = Color.Black,

        bottomBar = {
            Row(
                modifier = Modifier.fillMaxWidth().navigationBarsPadding(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {

                IconButton(onClick = { viewModel.getRandomQuote() }) {
                    Image(
                        painterResource(R.drawable.arrows_rotate_solid_full),
                        "",
                        colorFilter = ColorFilter.tint(Color.White),
                        modifier = modifier.size(60.dp)
                    )
                }

            }
        }
    ) { innerPadding ->

        Column(modifier = modifier.padding(innerPadding)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painterResource(R.drawable.quote_right_solid_full),
                    "",
                    colorFilter = ColorFilter.tint(Color.White),
                    modifier = modifier.size(100.dp)
                )
                Text(
                    text = String.format("%02d", timeLeft),
                    fontSize = 50.sp,
                    color = Color.White,
                    modifier = Modifier.padding(end = 16.dp),
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(50.dp))

            when (state) {
                is UiState.Loading -> {}

                is UiState.Success -> {
                    Text(
                        text = state.quote.quote,
                        fontSize = 25.sp, fontWeight = FontWeight.W600, color = Color.White
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(text = state.quote.author, fontSize = 20.sp, color = Color.White)

                }

                is UiState.Error -> {}
            }


        }

    }

}

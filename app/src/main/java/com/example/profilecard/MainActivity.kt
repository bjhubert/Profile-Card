package com.example.profilecard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainProfile ()
        }
    }
}

@Composable //used to display profile card
fun MainProfile(){
    Box( // Used to properly align the profile card
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xff888888)),
        contentAlignment = Alignment.Center
    ){
        ProfileCard()
    }
}

@Composable
fun ProfileCard(){
    Column( //column to stack components vertically
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        ProfilePicture() //profile picture, for spacing

        Spacer(modifier = Modifier.height(8.dp))

        Text( //name text
            text = "Ben Hubert",
            fontSize = 36.sp
        )
        Spacer(modifier = Modifier.height(8.dp))

        Text( //biography text
            text = "I was born in Indiana, I've lived in Tennessee most of my life. " +
                    "I enjoy watching my favorite soccer team, Liverpool FC.",
            fontSize = 24.sp,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable //used to display circle profile picture
fun ProfilePicture(){
    Image(
        painter = painterResource(id = R.drawable.me),
        contentDescription = "Profile Picture",
        modifier = Modifier
            .clip(CircleShape)
    )
}

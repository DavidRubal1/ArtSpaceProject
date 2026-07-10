package com.example.artspaceproject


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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsEndWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.contentType
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.artspaceproject.ui.theme.ArtSpaceProjectTheme
import kotlin.enums.enumEntries

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceProjectTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GalleryPreview(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Gallery(modifier: Modifier = Modifier) {
    var imageIndex by remember { mutableIntStateOf(0) }
    val imagePainterInt = when(imageIndex){
        0 -> R.drawable.image1
        1 -> R.drawable.image2
        else -> R.drawable.image3
    }
    val imageDescriptionInt = when(imageIndex) {
        0 -> R.string.image1_description
        1 -> R.string.image2_description
        else -> R.string.image3_description
    }
    val imageDetailsInt = when(imageIndex) {
        0 -> R.string.image1_details
        1 -> R.string.image2_details
        else -> R.string.image3_details
    }
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(30.dp)
    ){
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
                .shadow(elevation = 5.dp)
                .padding(20.dp)
                .weight(1.0F, false)
        ){
            Image(
                painter = painterResource(imagePainterInt),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = modifier
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .shadow(elevation = 5.dp)
                .padding(40.dp)

        ){
            Text(
                text = stringResource(imageDescriptionInt),
                fontWeight = FontWeight.Bold
            )
            Text(
                text = stringResource(imageDetailsInt)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            horizontalArrangement = Arrangement.Center
        ){
            Button(
                onClick = {
                    imageIndex = when(imageIndex){
                        0 -> 2
                        else -> imageIndex - 1
                    }
                }
            ) {
                Text(
                    text = stringResource(R.string.previous)
                )
            }
            Spacer(modifier = Modifier.width(20.dp))
            Button(
                onClick = {
                    imageIndex = when(imageIndex){
                        2 -> 0
                        else -> imageIndex + 1
                    }
                }
            ){
                Text(
                    text = stringResource(R.string.next)
                )
            }
        }
    }

}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GalleryPreview(modifier: Modifier = Modifier) {
    ArtSpaceProjectTheme {
        Gallery(modifier.fillMaxSize())
    }
}
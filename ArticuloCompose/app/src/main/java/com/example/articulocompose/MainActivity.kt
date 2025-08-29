package com.example.articulocompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.articulocompose.ui.theme.ArticuloComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArticuloComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        titulo = stringResource(R.string.titulo),
                        stringResource(R.string.parrafo_uno),
                        stringResource(R.string.parrafo_dos),
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(titulo: String, parrafo1:String, parrafo2:String,modifier: Modifier = Modifier) {
    val imagen= painterResource(R.drawable.bg_compose_background)
    Column (){
        Image(
            painter=imagen,
            contentDescription = null
        )
        Text(
            //text = "Hello $titulo!",
            text=titulo,
            fontSize = 24.sp,
            modifier = modifier
                .padding(16.dp)
        )
        Text(
            text = parrafo1,
            textAlign = TextAlign.Justify,
            modifier=modifier
                .padding(16.dp)
        )

        Text(
            text=parrafo2,
            textAlign = TextAlign.Justify,
            modifier=modifier
                .padding(16.dp)
        )

    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ArticuloComposeTheme {
        Greeting(stringResource(R.string.titulo),
            stringResource(R.string.parrafo_uno),
            stringResource(R.string.parrafo_dos))
    }
}
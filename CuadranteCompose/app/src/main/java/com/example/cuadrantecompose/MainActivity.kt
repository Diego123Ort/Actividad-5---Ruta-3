package com.example.cuadrantecompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cuadrantecompose.ui.theme.CuadranteComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CuadranteComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        titulo1 = stringResource(R.string.titulo_uno),
                        stringResource(R.string.parrafo_uno),
                        stringResource(R.string.titulo_dos),
                        stringResource(R.string.parrafo_dos),
                        stringResource(R.string.titulo_tres),
                        stringResource(R.string.parrafo_tres),
                        stringResource(R.string.titulo_cuatro),
                        stringResource(R.string.parrafo_cuatro),
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(titulo1: String, parrafo1: String,titulo2: String,
             parrafo2: String,titulo3: String, parrafo3: String,
             titulo4: String, parrafo4: String,modifier: Modifier = Modifier)
{
    Column (modifier=Modifier
        .fillMaxWidth()) {
        //--
        Row (modifier=Modifier
            .weight(1f)){
            Column (modifier= Modifier
                .fillMaxSize()
                .background(Color(0xFFEADDFF))
                .padding(16.dp)
                .weight(1f),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally){
                Text(
                    text = titulo1,
                    fontWeight = FontWeight.Bold,
                    modifier = modifier
                        .padding(bottom = 16.dp)
                )
                Text(
                    text = parrafo1,
                    textAlign = TextAlign.Justify,
                    modifier = modifier
                )
            }
            Column (modifier= Modifier
                .fillMaxSize()
                .weight(1f)
                .background(Color(0xFFD0BCFF))
                .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally){
                Text(
                    text = titulo2,
                    fontWeight = FontWeight.Bold,
                    modifier = modifier
                )
                Text(
                    text = parrafo2,
                    textAlign = TextAlign.Justify,
                    modifier = modifier
                )
            }
        }
        //--
        Row (modifier=Modifier
            .weight(1f)) {
            Column (modifier= Modifier
                .fillMaxSize()
                .weight(1f)
                .background(Color(0xFFB69DF8))
                .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally){
                Text(
                    text = titulo3,
                    fontWeight = FontWeight.Bold,
                    modifier = modifier
                )
                Text(
                    text = parrafo3,
                    textAlign = TextAlign.Justify,
                    modifier = modifier
                )
            }
            Column (modifier= Modifier
                .fillMaxSize()
                .weight(1f)
                .background(Color(0xFFF6EDFF))
                .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally){
                Text(
                    text = titulo4,
                    fontWeight = FontWeight.Bold,
                    modifier = modifier
                )
                Text(
                    text = parrafo4,
                    textAlign = TextAlign.Justify,
                    modifier = modifier
                )
            }

        }
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CuadranteComposeTheme {
        Greeting(stringResource(R.string.titulo_uno),
            stringResource(R.string.parrafo_uno),
            stringResource(R.string.titulo_dos),
            stringResource(R.string.parrafo_dos),
            stringResource(R.string.titulo_tres),
            stringResource(R.string.parrafo_tres),
            stringResource(R.string.titulo_cuatro),
            stringResource(R.string.parrafo_cuatro))
    }
}
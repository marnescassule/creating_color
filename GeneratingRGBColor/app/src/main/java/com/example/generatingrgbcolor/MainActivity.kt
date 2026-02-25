package com.example.generatingrgbcolor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt
import com.example.generatingrgbcolor.ui.theme.GeneratingRGBColorTheme
import javax.xml.validation.Validator

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GeneratingRGBColorTheme {
                var redColor by remember { mutableStateOf("") }
                var greenColor by remember { mutableStateOf("") }
                var blueColor by remember { mutableStateOf("") }
                var colorToDisplay by remember { mutableStateOf(Color.White) }
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ){
                        Text("Criação de Cor RGB", fontSize = 24.sp)
                        Text(
                            text = stringResource(id = R.string.introduced_text)
                        )
                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth(),
                            value = redColor,
                            onValueChange = { redColor = it},
                            label = {
                                Text(
                                    text = stringResource(
                                        id = R.string.red_channel
                                    )
                                )
                            }
                        )
                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth(),
                            value = greenColor,
                            onValueChange = { greenColor = it},
                            label = {
                                Text(
                                    text = stringResource(
                                        id = R.string.green_channel
                                    )
                                )
                            }
                        )
                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth(),
                            value = blueColor,
                            onValueChange = { blueColor = it},
                            label = {
                                Text(
                                    text = stringResource(
                                        id = R.string.blue_channel
                                    )
                                )
                            },
                        )
                        Button(
                            modifier = Modifier.fillMaxWidth(),
                            onClick = {
                                if(isValidHexinput(redColor) && isValidHexinput(greenColor) && isValidHexinput(blueColor))
                                {
                                    val colorString = "#$redColor$greenColor$blueColor"
                                    colorToDisplay = Color(colorString.toColorInt())
                                }
                            }){

                        }
                        Text(
                            modifier = Modifier.background(colorToDisplay).padding(24.dp),
                            text = "Cor criada"
                        )
                    }

                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GeneratingRGBColorTheme {
        Greeting("Android")
    }
}

fun isValidHexinput(input: String): Boolean {
    return input.filter {
        it in '0'..'9' || it in 'A'..'F'|| it in 'a'..'f'
    }.length == 2
}
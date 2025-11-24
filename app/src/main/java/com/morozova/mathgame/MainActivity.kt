package com.morozova.mathgame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.morozova.mathgame.ui.theme.MathGameTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MathGameTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    GameScreen()
                }
            }
        }
    }
}

var operation = ""
var num1 = 0
var num2 = 0
var answer = 0
var button1 = 0
var button2 = 0
var button3 = 0
var button4 = 0

@Composable
fun Math() {
    var fake1 = 0
    var fake2 = 0
    var fake3 = 0

    when (Random.nextInt(1, 5)) {
        1 -> operation = "-"
        2 -> operation = "*"
        else -> operation = "+"
    }

    when (operation) {
        "+" -> {
            num1 = Random.nextInt(1, 500)
            num2 = Random.nextInt(1, 500)
            answer = num1 + num2
            fake1 = answer - Random.nextInt(1, 100)
            fake2 = answer - Random.nextInt(1, 100)
            fake3 = answer + Random.nextInt(1, 100)
        }
        "-" -> {
            num1 = Random.nextInt(1, 500)
            num2 = Random.nextInt(1, 500)
            answer = num1 - num2
            fake1 = answer - Random.nextInt(1, 100)
            fake2 = answer + Random.nextInt(1, 100)
            fake3 = answer + Random.nextInt(1, 100)
        }
        "*" -> {
            num1 = Random.nextInt(1, 25)
            num2 = Random.nextInt(1, 25)
            answer = num1 * num2
            fake1 = answer + Random.nextInt(1, 100)
            fake2 = answer - Random.nextInt(1, 100)
            fake3 = answer - Random.nextInt(1, 100)
        }
    }

    val allAnswers = listOf(answer, fake1, fake2, fake3).shuffled()
    button1 = allAnswers[0]
    button2 = allAnswers[1]
    button3 = allAnswers[2]
    button4 = allAnswers[3]
}

@Composable
fun GameScreen() {
    Box(modifier = Modifier.fillMaxSize()) {
        GameImage()
        GameContent()
    }
}

@Composable
fun GameContent(modifier: Modifier = Modifier) {
    var refresh by remember { mutableStateOf(0) }

    if (refresh == 0) {
        Math()
    }

    val onButton1Click = {
        if (button1 == answer) {
            refresh++
        }
    }

    val onButton2Click = {
        if (button2 == answer) {
            refresh++
        }
    }

    val onButton3Click = {
        if (button3 == answer) {
            refresh++
        }
    }

    val onButton4Click = {
        if (button4 == answer) {
            refresh++
        }
    }
    if (refresh > 0) {
        Math()
        refresh = 0
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(150.dp))

        Box(
            modifier = Modifier.size(300.dp, 120.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.text),
                contentDescription = "Поле для задачи",
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            Text(
                text = "$num1 $operation $num2",
                color = Color.Black,
                fontSize = 45.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(60.dp))

        Box(
            modifier = Modifier.size(250.dp, 60.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.text_small),
                contentDescription = "Поле для вариантов",
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            Text(
                text = "Варианты ответа:",
                color = Color.Black,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(120.dp, 80.dp)
                    .clickable(onClick = onButton1Click),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.button_1),
                    contentDescription = "Кнопка 1",
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier.fillMaxSize()
                )
                Text(
                    text = button1.toString(),
                    color = Color.Black,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.size(40.dp))

            Box(
                modifier = Modifier
                    .size(120.dp, 80.dp)
                    .clickable(onClick = onButton2Click),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.button_3),
                    contentDescription = "Кнопка 2",
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier.fillMaxSize()
                )
                Text(
                    text = button2.toString(),
                    color = Color.Black,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(120.dp, 80.dp)
                    .clickable(onClick = onButton3Click),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.button_2),
                    contentDescription = "Кнопка 3",
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier.fillMaxSize()
                )
                Text(
                    text = button3.toString(),
                    color = Color.Black,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.size(40.dp))

            Box(
                modifier = Modifier
                    .size(120.dp, 80.dp)
                    .clickable(onClick = onButton4Click),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.button_4),
                    contentDescription = "Кнопка 4",
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier.fillMaxSize()
                )
                Text(
                    text = button4.toString(),
                    color = Color.Black,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun GameImage() {
    val background = painterResource(R.drawable.background)
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = background,
            contentDescription = "Фон игры",
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    MathGameTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            GameScreen()
        }
    }
}
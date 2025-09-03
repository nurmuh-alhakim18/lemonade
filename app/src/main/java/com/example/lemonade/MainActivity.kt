package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ShapeDefaults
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                LemonadeApp()
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun LemonadeApp() {
    Scaffold(
        topBar = {
            AppHeader(
                Modifier
                    .fillMaxWidth()
                    .background(color = Color.Yellow)
                    .statusBarsPadding(),
            )
        },
    ) { innerPadding ->
        AppBody(
            modifier =
                Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .wrapContentSize(align = Alignment.Center),
        )
    }
}

@Composable
fun AppHeader(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = stringResource(R.string.app_name),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier =
                Modifier
                    .padding(24.dp)
                    .wrapContentSize(align = Alignment.Center),
        )
    }
}

@Composable
fun AppBody(modifier: Modifier = Modifier) {
    var currentStep by remember { mutableStateOf(1) }
    var currentSqueeze by remember { mutableStateOf(0) }
    val squeezeBy = remember { (2..4).random() }
    val (imageResource, contentDescriptionResource, textResource) = stepResources(currentStep)

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        ImageButton(
            imageResource = imageResource,
            contentDescriptionResource = contentDescriptionResource,
            onClick = {
                if (currentStep == 4) {
                    currentStep = 1
                    currentSqueeze = 0
                } else if (currentStep == 2 && currentSqueeze < squeezeBy) {
                    currentSqueeze++
                } else {
                    currentStep++
                }
            },
        )
        Spacer(modifier = Modifier.height(32.dp))
        Text(text = textResource, fontSize = 18.sp)
    }
}

@Composable
fun ImageButton(
    imageResource: Int,
    contentDescriptionResource: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.inversePrimary),
        shape = ShapeDefaults.ExtraLarge,
    ) {
        Image(
            painter = painterResource(imageResource),
            contentDescription = contentDescriptionResource,
            modifier = Modifier.padding(8.dp),
        )
    }
}

@Composable
fun stepResources(currentStep: Int): Triple<Int, String, String> {
    val imageResource =
        when (currentStep) {
            1 -> R.drawable.lemon_tree
            2 -> R.drawable.lemon
            3 -> R.drawable.glass_of_lemon
            else -> R.drawable.empty_glass
        }

    val contentDescriptionResource =
        when (currentStep) {
            1 -> stringResource(R.string.lemon_tree_desc)
            2 -> stringResource(R.string.lemon_desc)
            3 -> stringResource(R.string.glass_of_lemonade_desc)
            else -> stringResource(R.string.empty_glass_desc)
        }

    val textResource =
        when (currentStep) {
            1 -> stringResource(R.string.lemon_tree)
            2 -> stringResource(R.string.lemon)
            3 -> stringResource(R.string.glass_of_lemon)
            else -> stringResource(R.string.empty_glass)
        }

    return Triple(imageResource, contentDescriptionResource, textResource)
}

package com.example.calculadoraimc

import android.inputmethodservice.Keyboard
import android.os.Bundle
import android.widget.NumberPicker
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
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
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.calculadoraimc.ui.theme.CalculadoraIMCTheme
import java.text.NumberFormat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraIMCTheme {

                AppLayout()
            }
        }
    }
}


@Composable
fun AppLayout() {

    var alturaInput by remember { mutableStateOf("") }
    var pesoInput by remember { mutableStateOf("") }


    val altura = alturaInput.toDoubleOrNull() ?: 0.0
    val peso = pesoInput.toDoubleOrNull() ?: 0.0
    val imc = calcularImc(altura, peso)
    val pesoIdeal = calcularPesoIdeal(altura)

    Column(
        modifier = Modifier
            .statusBarsPadding()
            .padding(horizontal = 40.dp)
            .verticalScroll(rememberScrollState())
            .safeDrawingPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        EditNUmberField(
            label = R.string.altura,
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number, imeAction = ImeAction.Next
            ),
            value = alturaInput,
            onValueChange = { alturaInput = it },
            modifier = Modifier
                .padding(32.dp)
                .fillMaxWidth()
        )

        EditNUmberField(
            label = R.string.peso,
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number, imeAction = ImeAction.Done
            ),
            value = pesoInput,
            onValueChange = { pesoInput = it },
            modifier = Modifier
                .padding(32.dp)
                .fillMaxWidth()
        )

        Text(stringResource(R.string.resultado_do_imc, imc))

        Spacer(Modifier.height(16.dp))

        if (altura > 0.0) { // Só mostra se a altura for preenchida
            Text(
                text = "Seu peso ideal seria entre: $pesoIdeal",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        Spacer(Modifier.height(16.dp))

        Image(
            painter = painterResource(R.drawable.chatgpt_image_11_05_2026__11_29_06),
            contentDescription = "relação entre imc e obesidade"
        )
    }


}


@Composable
fun EditNUmberField(
    @StringRes label: Int,
    keyboardOptions: KeyboardOptions,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    TextField(
        label = { Text(stringResource(label)) },
        keyboardOptions = keyboardOptions,
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        modifier = modifier
    )
}

private fun calcularPesoIdeal(altura: Double): String {
    if (altura <= 0.0) return ""

    val pesoMin = 18.5 * (altura * altura)
    val pesoMax = 24.9 * (altura * altura)

    val formatador = NumberFormat.getNumberInstance().apply {
        maximumFractionDigits = 1
    }

    return "${formatador.format(pesoMin)}kg - ${formatador.format(pesoMax)}kg"
}

private fun calcularImc(altura: Double, peso: Double): String {

    val imc = peso / (altura * altura)

    if (altura <= 0.0 || peso <= 0.0) return "0.0"

    return NumberFormat.getNumberInstance().apply {
        maximumFractionDigits = 1 }.format(imc)

}

@Preview(showBackground = true)
@Composable
fun AppLayoutPreview() {
    CalculadoraIMCTheme {
        AppLayout()
    }
}
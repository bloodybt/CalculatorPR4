package com.example.calculatorpr4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculator_pw4.calculation.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainScreen()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    MainScreen()
}

@Composable
fun MainScreen() {
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "PW4 Calculators",
                    fontSize = 22.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    label = { Text("Calc 1") },
                    icon = { Text("1️⃣") }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    label = { Text("Calc 2") },
                    icon = { Text("2️⃣") }
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    label = { Text("Calc 3") },
                    icon = { Text("3️⃣") }
                )
            }
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            when (selectedTab) {
                0 -> CalculatorForm1()
                1 -> CalculatorForm2()
                2 -> CalculatorForm3()
            }
        }
    }
}

@Composable
fun CalculatorForm1() {
    var result by remember { mutableStateOf("") }
    val form = remember { FormState() }

    CalculatorFormLayout(
        title = "PW4.1 Calculator",
        result = result,
        fields = {
            OutlinedTextField(
                value = form.electricCurrent.value,
                onValueChange = { form.electricCurrent.value = it },
                label = { Text("Струм КЗ, Ik") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = form.load.value,
                onValueChange = { form.load.value = it },
                label = { Text("Розрахункове навантаження, Sm") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        },
        onCalculate = { result = calculate(form) }
    )
}

@Composable
fun CalculatorForm2() {
    var result by remember { mutableStateOf("") }
    val form = remember { FormState2() }

    CalculatorFormLayout(
        title = "PW4.2 Calculator",
        result = result,
        fields = {
            OutlinedTextField(
                value = form.powerMBA.value,
                onValueChange = { form.powerMBA.value = it },
                label = { Text("Потужність КЗ, Sk") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        },
        onCalculate = { result = calculate2(form) }
    )
}

@Composable
fun CalculatorForm3() {
    var result by remember { mutableStateOf("") }
    val form = remember { FormState3() }

    CalculatorFormLayout(
        title = "PW4.3 Calculator",
        result = result,
        fields = {
            OutlinedTextField(
                value = form.resistanceMax.value,
                onValueChange = { form.resistanceMax.value = it },
                label = { Text("Uk.max") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = form.resistanceBH.value,
                onValueChange = { form.resistanceBH.value = it },
                label = { Text("Ub.h") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = form.valueRcn.value,
                onValueChange = { form.valueRcn.value = it },
                label = { Text("Rc.h") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = form.valueXcn.value,
                onValueChange = { form.valueXcn.value = it },
                label = { Text("Xc.h") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = form.valueRcnMIN.value,
                onValueChange = { form.valueRcnMIN.value = it },
                label = { Text("Rc.min") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = form.valueXcnMIN.value,
                onValueChange = { form.valueXcnMIN.value = it },
                label = { Text("Xc.min") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        },
        onCalculate = { result = calculate3(form) }
    )
}


@Composable
fun CalculatorFormLayout(
    title: String,
    result: String,
    fields: @Composable ColumnScope.() -> Unit,
    onCalculate: () -> Unit
) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(text = title, fontSize = 22.sp, color = MaterialTheme.colorScheme.primary)

        fields()

        Button(
            onClick = onCalculate,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp)
        ) {
            Icon(Icons.Default.Create, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Розрахувати", fontSize = 18.sp)
        }

        if (result.isNotEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                )
            ) {
                Text(
                    text = "Результат:\n$result",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}

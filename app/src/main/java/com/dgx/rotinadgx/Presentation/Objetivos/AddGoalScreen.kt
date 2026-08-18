package com.dgx.rotinadgx.Presentation.Objetivos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dgx.rotinadgx.ui.theme.RotinaDGXTheme

@Composable
fun AddGoalScreen(
    onGoalAdded: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var goalText by remember {
        mutableStateOf("")
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Qual é o seu objetivo?",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = "Escreva um objetivo que você deseja alcançar.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        OutlinedTextField(
            value = goalText,
            onValueChange = { newText ->
                goalText = newText
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text("Objetivo")
            },
            placeholder = {
                Text("Exemplo: Conseguir um emprego remoto")
            },
            minLines = 3,
            maxLines = 5,
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Done
            )
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Button(
            onClick = {
                val formattedGoal = goalText.trim()

                if (formattedGoal.isNotEmpty()) {
                    onGoalAdded(formattedGoal)
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = goalText.isNotBlank()
        ) {
            Text("Salvar objetivo")
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
private fun AddGoalScreenPreview() {
    RotinaDGXTheme {
        AddGoalScreen(
            onGoalAdded = {}
        )
    }
}

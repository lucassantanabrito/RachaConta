package com.lsb.rachaconta

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.lsb.rachaconta.entity.People
import com.lsb.rachaconta.entity.PersonShare
import com.lsb.rachaconta.ui.theme.RachaContaTheme
import com.lsb.rachaconta.viewModel.AddExpenseViewModel
import com.lsb.rachaconta.viewModel.AddPeopleViewModel
import com.lsb.rachaconta.viewModel.SplitBillViewModel
import java.text.NumberFormat
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RachaContaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController: NavHostController = rememberNavController()

                    val goToAddPeople = {
                        navController.navigate("addPeople")
                    }
                    val goToAddExpense = {
                        navController.navigate("addExpense")
                    }
                    val goToSplitBill = {
                        navController.navigate("splitBill")
                    }


                    NavHost(navController = navController, startDestination = "home") {
                        composable("home") {
                            Home(
                                modifier = Modifier.padding(innerPadding),
                                goToAddPeople = goToAddPeople,
                                goToAddExpense = goToAddExpense,
                                goToSplitBill = goToSplitBill
                            )
                        }

                        composable("addPeople") {
                            val addPeopleViewModel: AddPeopleViewModel = viewModel()
                            AddPeople(
                                modifier = Modifier.padding(innerPadding),
                                onCadastrar = addPeopleViewModel::cadastrar
                            )
                        }

                        composable("addExpense") {
                            val addExpenseViewModel: AddExpenseViewModel = viewModel()
                            AddExpense(
                                modifier = Modifier.padding(innerPadding),
                                pessoas = addExpenseViewModel.pessoas,
                                onAdicionar = addExpenseViewModel::adicionar
                            )
                        }

                        composable("splitBill") {
                            val splitBillViewModel: SplitBillViewModel = viewModel()
                            SplitBill(
                                modifier = Modifier.padding(innerPadding),
                                rateio = splitBillViewModel.rateio,
                                onNovaConta = splitBillViewModel::novaConta
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Home(
    modifier: Modifier = Modifier,
    goToAddPeople: () -> Unit,
    goToAddExpense: () -> Unit,
    goToSplitBill: () -> Unit
    ) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                top = 32.dp,
                bottom = 32.dp,
                start = 16.dp,
                end = 16.dp
            ),
    ) {
        Text(
            text = "Racha Conta",
            modifier = Modifier.align(Alignment.CenterHorizontally),
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Bottom
        ) {
            Button(
                onClick = goToAddPeople,
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
            ) {
                Text("Cadastro de Pessoas")
            }

            Button(
                onClick = goToAddExpense,
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
            ) {
                Text("Lançar Despesas")
            }

            Button(
                onClick = goToSplitBill,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ratear Conta")
            }
        }
    }

}

@Composable
fun AddPeople(
    modifier: Modifier = Modifier,
    onCadastrar: (String) -> Boolean
) {
    var name by remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                top = 32.dp,
                bottom = 32.dp,
                start = 16.dp,
                end = 16.dp
            ),
    ) {
        Text(
            text = "Cadastrar Pessoa",
            modifier = Modifier.align(Alignment.CenterHorizontally),
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nome:") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 32.dp),
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Bottom
        ) {
            Button(
                onClick = {
                    if (onCadastrar(name)) {
                        Toast.makeText(context, "Pessoa cadastrada", Toast.LENGTH_SHORT).show()
                        name = ""
                    } else {
                        Toast.makeText(context, "Erro ao cadastrar pessoa", Toast.LENGTH_SHORT).show()
                    }
                },
                enabled = name.isNotBlank(),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 32.dp)
            ) {
                Text("Cadastrar")
            }
        }
    }
}

private val valorRegex = Regex("""\d{0,7}([.,]\d{0,2})?""")

private fun valorEmCentavos(valor: String): Long {
    val numero = valor.replace(',', '.').toBigDecimalOrNull() ?: return 0
    return numero.movePointRight(2).toLong()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddExpense(
    modifier: Modifier = Modifier,
    pessoas: List<People>,
    onAdicionar: (valueCents: Long, shared: Boolean, person: People?) -> Boolean
) {
    var value by remember { mutableStateOf("") }
    var checked by remember { mutableStateOf(false) }
    var expanded by remember { mutableStateOf(false) }
    var payer by remember { mutableStateOf<People?>(null) }
    val context = LocalContext.current
    val valueCents = valorEmCentavos(value)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                top = 32.dp,
                bottom = 32.dp,
                start = 16.dp,
                end = 16.dp
            ),
    ) {
        Text(
            text = "Lançar Despesas",
            modifier = Modifier.align(Alignment.CenterHorizontally),
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        OutlinedTextField(
            value = value,
            onValueChange = { if (valorRegex.matches(it)) value = it },
            label = { Text("Valor:") },
            prefix = { Text("R$ ") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 32.dp),
        )

        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = checked,
                onCheckedChange = {
                    checked = it
                    if (it) payer = null
                }
            )
            Text("Despesa Compartilhada")
        }

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = it },
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = payer?.name ?: "",
                onValueChange = {},
                readOnly = true,
                enabled = !checked,
                label = { Text("Quem Paga:") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                supportingText = if (pessoas.isEmpty()) {
                    { Text("Nenhuma pessoa cadastrada") }
                } else null,
                modifier = Modifier
                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, enabled = !checked)
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                pessoas.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option.name) },
                        onClick = {
                            payer = option
                            expanded = false
                        }
                    )
                }
            }

        }

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Bottom
        ) {
            Button(
                onClick = {
                    if (onAdicionar(valueCents, checked, payer)) {
                        Toast.makeText(context, "Despesa adicionada", Toast.LENGTH_SHORT).show()
                        value = ""
                        checked = false
                        payer = null
                    } else {
                        Toast.makeText(context, "Erro ao adicionar despesa", Toast.LENGTH_SHORT).show()
                    }
                },
                enabled = valueCents > 0 && (checked || payer != null),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 32.dp)
            ) {
                Text("Adicionar Despesas")
            }
        }

    }
}

private fun formatarReais(valueCents: Long): String {
    return NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"))
        .format(valueCents.toBigDecimal().movePointLeft(2))
}

@Composable
fun SplitBill(
    modifier: Modifier = Modifier,
    rateio: List<PersonShare>,
    onNovaConta: () -> Unit
) {
    var confirmando by remember { mutableStateOf(false) }

    if (confirmando) {
        AlertDialog(
            onDismissRequest = { confirmando = false },
            title = { Text("Nova conta") },
            text = { Text("Todas as pessoas e despesas serão apagadas. Deseja continuar?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onNovaConta()
                        confirmando = false
                    }
                ) {
                    Text("Apagar")
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmando = false }) {
                    Text("Cancelar")
                }
            }
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                top = 32.dp,
                bottom = 32.dp,
                start = 16.dp,
                end = 16.dp
            ),
    ) {
        Text(
            text = "Dividir Conta",
            modifier = Modifier.align(Alignment.CenterHorizontally),
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        if (rateio.isEmpty()) {
            Text(
                text = "Nenhuma pessoa cadastrada",
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 32.dp)
            )
        }

        LazyColumn(modifier = Modifier.fillMaxWidth().weight(1f).padding(top = 32.dp)) {
            items(rateio, key = { it.person.id }) { item ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(text = item.person.name, modifier = Modifier.weight(1f))
                    Text(text = formatarReais(item.valueCents), fontWeight = FontWeight.Bold)
                }
                HorizontalDivider()
            }
        }

        Button(
            onClick = { confirmando = true },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        ) {
            Text("Nova conta")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RachaContaTheme {
        Home(
            modifier = Modifier,
            goToAddPeople = {},
            goToAddExpense = {},
            goToSplitBill = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AddPeoplePreview() {
    RachaContaTheme {
        AddPeople(onCadastrar = { true })
    }
}

@Preview(showBackground = true)
@Composable
fun AddExpensePreview() {
    RachaContaTheme {
        AddExpense(
            pessoas = listOf(People(1, "Maria da Silva"), People(2, "José Pereira")),
            onAdicionar = { _, _, _ -> true }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SplitBillPreview() {
    RachaContaTheme {
        SplitBill(
            rateio = listOf(
                PersonShare(People(1, "Maria da Silva"), 2000),
                PersonShare(People(2, "José Pereira"), 3000)
            ),
            onNovaConta = {}
        )
    }
}

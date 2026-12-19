package com.lsb.rachaconta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.lsb.rachaconta.ui.theme.RachaContaTheme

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
                            AddPeople(modifier = Modifier.padding(innerPadding))
                        }

                        composable("addExpense") {
                            AddExpense(Modifier.padding(innerPadding))
                        }

                        composable("splitBill") {
                            SplitBill(Modifier.padding(innerPadding))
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
fun AddPeople(modifier: Modifier = Modifier) {
    var name: String = ""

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
            modifier = modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Bottom
        ) {
            Button(
                onClick = {},
                modifier = modifier
                    .fillMaxWidth()
                    .padding(top = 32.dp)
            ) {
                Text("Cadastrar")
            }
        }
    }
}

@Composable
fun AddExpense(modifier: Modifier = Modifier) {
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
    }
}

@Composable
fun SplitBill(modifier: Modifier = Modifier) {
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
        AddPeople()
    }
}

@Preview(showBackground = true)
@Composable
fun AddExpensePreview() {
    RachaContaTheme {
        AddExpense()
    }
}

@Preview(showBackground = true)
@Composable
fun SplitBillPreview() {
    RachaContaTheme {
        SplitBill()
    }
}

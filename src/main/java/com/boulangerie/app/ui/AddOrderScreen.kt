package com.boulangerie.app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.boulangerie.app.data.Order

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddOrderScreen(onSaveClick: (Order) -> Unit) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var isPaid by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Nova Encomenda - Boulangerie",
            style = MaterialTheme.typography.titleLarge
        )

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nome do Cliente") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Telefone de Contato") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Detalhes do Pedido (Ex: Bolo de Fátima)") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Row(modifier = Modifier.fillMaxWidth()) {
            Checkbox(checked = isPaid, onCheckedChange = { isPaid = it })
            Text("Pedido Pago?", modifier = Modifier.padding(start = 8.dp))
        }

        Button(
            onClick = {
                if (name.isNotBlank() && phone.isNotBlank()) {
                    val newOrder = Order(
                        clientName = name,
                        clientPhone = phone,
                        description = description,
                        deliveryDateTime = System.currentTimeMillis() + 86400000, // +24h
                        isPaid = isPaid,
                        status = "Pendente"
                    )
                    onSaveClick(newOrder)
                    // Limpa os campos após salvar
                    name = ""
                    phone = ""
                    description = ""
                    isPaid = false
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Salvar no Banco de Dados")
        }
    }
}
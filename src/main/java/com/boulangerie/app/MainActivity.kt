package com.boulangerie.app

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.boulangerie.app.data.AppDatabase
import com.boulangerie.app.ui.AddOrderScreen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Inicializa o Banco de Dados Room
        val database = AppDatabase.getDatabase(applicationContext)
        val orderDao = database.orderDao()

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AddOrderScreen(onSaveClick = { newOrder ->
                        // Abre uma thread em background para salvar a encomenda sem travar o app
                        CoroutineScope(Dispatchers.IO).launch {
                            orderDao.insertOrder(newOrder)
                            
                            // Volta para a thread principal para mostrar o aviso de sucesso
                            runOnUiThread {
                                Toast.makeText(
                                    this@MainActivity, 
                                    "Encomenda de ${newOrder.clientName} salva com sucesso!", 
                                    Toast.LENGTH_LONG
                                ).show()
                            }
                        }
                    })
                }
            }
        }
    }
}
package com.lucas.cadastroprodutos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.lucas.cadastroprodutos.ui.AppNavGraph
import com.lucas.cadastroprodutos.ui.theme.CadastroProdutosTheme

/**
 * Activity única do aplicativo. Toda a navegação entre as telas (Login,
 * Lista de Produtos e Cadastro de Produto) acontece dentro do Compose,
 * através do [AppNavGraph].
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CadastroProdutosTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppNavGraph()
                }
            }
        }
    }
}

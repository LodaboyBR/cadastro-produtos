package com.lucas.cadastroprodutos.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.lucas.cadastroprodutos.ui.screens.CadastroProdutoScreen
import com.lucas.cadastroprodutos.ui.screens.ListaProdutosScreen
import com.lucas.cadastroprodutos.ui.screens.LoginScreen
import com.lucas.cadastroprodutos.viewmodel.ProdutoViewModel

/**
 * Grafo de navegação principal do app, conectando as 3 telas exigidas pela
 * atividade: Login -> Lista de Produtos -> Cadastro de Produto.
 *
 * O [ProdutoViewModel] é compartilhado entre a tela de listagem e a tela de
 * cadastro para que o novo produto salvo apareça imediatamente na lista.
 */
@Composable
fun AppNavGraph(navController: NavHostController = rememberNavController()) {
    val produtoViewModel: ProdutoViewModel = viewModel()

    NavHost(navController = navController, startDestination = Rotas.LOGIN) {

        composable(Rotas.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Rotas.LISTA_PRODUTOS)
                }
            )
        }

        composable(Rotas.LISTA_PRODUTOS) {
            val produtos by produtoViewModel.produtos
            ListaProdutosScreen(
                produtos = produtos,
                onVoltar = {
                    navController.popBackStack(Rotas.LOGIN, inclusive = false)
                },
                onCadastrarNovoProduto = {
                    navController.navigate(Rotas.CADASTRO_PRODUTO)
                }
            )
        }

        composable(Rotas.CADASTRO_PRODUTO) {
            CadastroProdutoScreen(
                onSalvar = { nome, descricao, valor, categoria, imagemUrl ->
                    produtoViewModel.adicionarProduto(nome, descricao, valor, categoria, imagemUrl)
                },
                onVoltar = {
                    navController.popBackStack()
                }
            )
        }
    }
}

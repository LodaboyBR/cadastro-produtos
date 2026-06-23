package com.lucas.cadastroprodutos.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel
import com.lucas.cadastroprodutos.model.Produto

/**
 * ViewModel responsável por manter o estado do app em memória (sem banco de dados,
 * conforme escopo da atividade): lista de produtos cadastrados e estado de login.
 */
class ProdutoViewModel : ViewModel() {

    // Contador interno para gerar IDs únicos para cada novo produto cadastrado.
    private var proximoId = 1

    // Lista de produtos cadastrados. Começa com alguns itens de exemplo para
    // que a tela de listagem não fique vazia ao abrir o app.
    private val _produtos = mutableStateOf(produtosIniciais())
    val produtos: State<List<Produto>> = _produtos

    /**
     * Adiciona um novo produto à lista em memória.
     */
    fun adicionarProduto(nome: String, descricao: String, valor: Double, categoria: String, imagemUrl: String) {
        val novoProduto = Produto(
            id = proximoId++,
            nome = nome,
            descricao = descricao,
            valor = valor,
            categoria = categoria,
            imagemUrl = imagemUrl
        )
        _produtos.value = _produtos.value + novoProduto
    }

    /**
     * Gera a lista inicial de produtos de exemplo, exibida ao abrir o app
     * por padrão, simulando dados já cadastrados.
     */
    private fun produtosIniciais(): List<Produto> {
        val iniciais = listOf(
            Produto(
                id = proximoId++,
                nome = "Cadeira de Madeira",
                descricao = "Cadeira artesanal em madeira de reflorestamento",
                valor = 189.90,
                categoria = "Móveis"
            ),
            Produto(
                id = proximoId++,
                nome = "Porta-Chaves Decorativo",
                descricao = "Peça artesanal entalhada à mão",
                valor = 39.50,
                categoria = "Decoração"
            ),
            Produto(
                id = proximoId++,
                nome = "Caixa Organizadora",
                descricao = "Caixa de madeira com tampa deslizante",
                valor = 64.00,
                categoria = "Utilidades"
            )
        )
        return iniciais
    }
}

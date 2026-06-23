package com.lucas.cadastroprodutos.model

/**
 * Representa um produto cadastrado no aplicativo.
 *
 * @param id identificador único do produto (gerado automaticamente)
 * @param nome nome do produto
 * @param descricao descrição breve do produto
 * @param valor preço do produto
 * @param categoria categoria do produto (campo opcional)
 * @param imagemUrl link opcional da imagem do produto. Quando vazio, a tela de
 *        listagem exibe um placeholder.
 */
data class Produto(
    val id: Int,
    val nome: String,
    val descricao: String,
    val valor: Double,
    val categoria: String,
    val imagemUrl: String = ""
)

package com.lucas.cadastroprodutos.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.lucas.cadastroprodutos.model.Produto
import com.lucas.cadastroprodutos.ui.theme.GrayDark
import com.lucas.cadastroprodutos.ui.theme.GrayLight
import com.lucas.cadastroprodutos.ui.theme.TextSecondary
import java.text.NumberFormat
import java.util.Locale

/**
 * Tela de Lista de Produtos.
 *
 * Exibe os produtos cadastrados (imagem, nome, descrição, categoria e valor)
 * e disponibiliza um botão para ir até a tela de cadastro de novo produto.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaProdutosScreen(
    produtos: List<Produto>,
    onVoltar: () -> Unit,
    onCadastrarNovoProduto: () -> Unit
) {
    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 4.dp, top = 16.dp, bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onVoltar) {
                    Icon(imageVector = Icons.Filled.ArrowBack, contentDescription = "Voltar")
                }
                Text(
                    text = "PRODUTOS",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        bottomBar = {
            Box(modifier = Modifier.padding(16.dp)) {
                Button(
                    onClick = onCadastrarNovoProduto,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GrayDark)
                ) {
                    Icon(imageVector = Icons.Filled.Add, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Cadastrar novo produto", fontWeight = FontWeight.SemiBold)
                }
            }
        }
    ) { innerPadding ->
        if (produtos.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Nenhum produto cadastrado ainda.", color = TextSecondary)
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                items(produtos) { produto ->
                    ProdutoItem(produto)
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
private fun ProdutoItem(produto: Produto) {
    val formatoMoeda = remember(produto.valor) {
        NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* item não navega; reservado para uso futuro */ },
        verticalAlignment = Alignment.Top
    ) {
        // Imagem do produto (ou placeholder caso não haja link cadastrado)
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(GrayLight),
            contentAlignment = Alignment.Center
        ) {
            if (produto.imagemUrl.isNotBlank()) {
                AsyncImage(
                    model = produto.imagemUrl,
                    contentDescription = produto.nome,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(8.dp))
                )
            } else {
                Icon(
                    imageVector = Icons.Filled.Image,
                    contentDescription = null,
                    tint = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column {
            Text(text = produto.nome, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Text(text = produto.descricao, fontSize = 14.sp, color = TextSecondary)
            Text(
                text = buildString {
                    if (produto.categoria.isNotBlank()) {
                        append(produto.categoria)
                        append(" • ")
                    }
                    append(formatoMoeda.format(produto.valor))
                },
                fontSize = 14.sp,
                color = TextSecondary
            )
        }
    }
}

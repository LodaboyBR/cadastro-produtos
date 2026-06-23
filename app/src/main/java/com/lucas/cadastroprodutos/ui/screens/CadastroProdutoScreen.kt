package com.lucas.cadastroprodutos.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lucas.cadastroprodutos.ui.theme.GrayBorder
import com.lucas.cadastroprodutos.ui.theme.GrayDark
import com.lucas.cadastroprodutos.ui.theme.TextSecondary

/**
 * Tela de Cadastro de Produto.
 *
 * Contém os campos Nome, Descrição, Valor, Categoria (opcional) e Imagem
 * (link opcional), conforme especificado na atividade. Ao salvar com sucesso,
 * o produto é adicionado à lista em memória e o usuário retorna para a tela
 * de listagem.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroProdutoScreen(
    onSalvar: (nome: String, descricao: String, valor: Double, categoria: String, imagemUrl: String) -> Unit,
    onVoltar: () -> Unit
) {
    var nome by remember { mutableStateOf("") }
    var descricao by remember { mutableStateOf("") }
    var valorTexto by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }
    var imagemUrl by remember { mutableStateOf("") }
    var erro by remember { mutableStateOf<String?>(null) }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            Text(
                text = "CADASTRAR\nPRODUTO",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp)
            )

            CampoFormulario(
                rotulo = "Nome",
                valor = nome,
                onValorChange = { nome = it; erro = null }
            )

            Spacer(modifier = Modifier.height(16.dp))

            CampoFormulario(
                rotulo = "Descrição",
                valor = descricao,
                onValorChange = { descricao = it; erro = null }
            )

            Spacer(modifier = Modifier.height(16.dp))

            CampoFormulario(
                rotulo = "Valor",
                valor = valorTexto,
                onValorChange = { valorTexto = it; erro = null },
                teclado = KeyboardType.Decimal,
                placeholder = "0,00"
            )

            Spacer(modifier = Modifier.height(16.dp))

            CampoFormulario(
                rotulo = "Categoria",
                valor = categoria,
                onValorChange = { categoria = it },
                placeholder = "Opcional"
            )

            Spacer(modifier = Modifier.height(16.dp))

            CampoFormulario(
                rotulo = "Imagem (link)",
                valor = imagemUrl,
                onValorChange = { imagemUrl = it },
                placeholder = "Opcional - cole a URL da imagem"
            )

            erro?.let {
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = it, color = MaterialTheme.colorScheme.error, fontSize = 13.sp)
            }

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = {
                    val valorNormalizado = valorTexto.replace(",", ".").trim()
                    val valorDouble = valorNormalizado.toDoubleOrNull()

                    when {
                        nome.isBlank() -> erro = "Informe o nome do produto."
                        descricao.isBlank() -> erro = "Informe a descrição do produto."
                        valorDouble == null || valorDouble <= 0.0 ->
                            erro = "Informe um valor válido para o produto."
                        else -> {
                            onSalvar(nome.trim(), descricao.trim(), valorDouble, categoria.trim(), imagemUrl.trim())
                            onVoltar()
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(6.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GrayDark)
            ) {
                Text(text = "SALVAR", fontWeight = FontWeight.SemiBold)
            }

            Spacer(modifier = Modifier.height(12.dp))

            TextButton(
                onClick = onVoltar,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Cancelar")
            }
        }
    }
}

@Composable
private fun CampoFormulario(
    rotulo: String,
    valor: String,
    onValorChange: (String) -> Unit,
    teclado: KeyboardType = KeyboardType.Text,
    placeholder: String? = null
) {
    Column {
        Text(text = rotulo, fontSize = 14.sp, color = TextSecondary)
        Spacer(modifier = Modifier.height(6.dp))
        OutlinedTextField(
            value = valor,
            onValueChange = onValorChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(6.dp),
            keyboardOptions = KeyboardOptions(keyboardType = teclado),
            placeholder = placeholder?.let { { Text(text = it, color = TextSecondary) } },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = GrayBorder,
                focusedBorderColor = GrayDark
            )
        )
    }
}

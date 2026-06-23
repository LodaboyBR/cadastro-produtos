# Cadastro de Produtos

App Android feito para a atividade avaliativa do fórum (cadastro e listagem de produtos).

## Telas

- **Login**: usuário, senha e botão de entrar. Não valida contra nenhum servidor, só checa se os campos foram preenchidos.
- **Lista de Produtos**: mostra os produtos cadastrados (imagem, nome, descrição, categoria e valor) e tem um botão pra cadastrar um novo.
- **Cadastro de Produto**: formulário com nome, descrição, valor, categoria (opcional) e link de imagem (opcional). Ao salvar, volta pra lista e o produto já aparece lá.

As três telas se conectam por navegação real, usando Navigation Compose.

## Tecnologias

Kotlin + Jetpack Compose (Material 3), Navigation Compose pra navegação entre telas, ViewModel pra guardar a lista de produtos em memória, e Coil pra carregar a imagem quando tem um link cadastrado.

Não tem banco de dados — os produtos ficam só em memória enquanto o app está aberto, conforme pedido na atividade.

## Como rodar

Abre a pasta no Android Studio, espera o Gradle sincronizar, escolhe um emulador (API 24 pra cima) e dá Run.

Na tela de login, qualquer usuário e senha preenchidos já entra. A lista vem com 3 produtos de exemplo pra não abrir vazia.

## Autor

Lucas Rodrigues Amaral
package com.example.designpro

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

data class Pedido(
    val nome: String,
    val servico: String,
    val detalhes: String,
    val valor: String,
    val status: String
)

data class Usuario(
    val nome: String,
    val email: String,
    val senha: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DesignProTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    DesignProRoot()
                }
            }
        }
    }
}

@Composable
fun DesignProTheme(content: @Composable () -> Unit) {
    val colors = lightColorScheme(
        primary = Color(0xFF7B2CBF),
        secondary = Color(0xFFC77DFF),
        background = Color(0xFFFCF8FF),
        surface = Color.White
    )

    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}

@Composable
fun DesignProRoot() {
    var mostrarSplash by remember { mutableStateOf(true) }
    var telaAuth by remember { mutableStateOf("login") }
    var usuarioCadastrado by remember {
        mutableStateOf(
            Usuario(
                nome = "Thais",
                email = "thais@designpro.com",
                senha = "123456"
            )
        )
    }
    var logado by remember { mutableStateOf(false) }
    var nomeUsuario by remember { mutableStateOf("Thais") }

    if (mostrarSplash) {
        SplashScreen {
            mostrarSplash = false
        }
    } else {
        if (logado) {
            DesignProApp(
                nomeUsuario = nomeUsuario,
                onLogout = { logado = false }
            )
        } else {
            if (telaAuth == "login") {
                LoginScreen(
                    usuario = usuarioCadastrado,
                    onLoginSuccess = { nome ->
                        nomeUsuario = nome
                        logado = true
                    },
                    onGoToCadastro = {
                        telaAuth = "cadastro"
                    }
                )
            } else {
                CadastroScreen(
                    onCadastroSuccess = { novoUsuario ->
                        usuarioCadastrado = novoUsuario
                        nomeUsuario = novoUsuario.nome
                        logado = true
                    },
                    onGoToLogin = {
                        telaAuth = "login"
                    }
                )
            }
        }
    }
}

@Composable
fun SplashScreen(onFinish: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(1600)
        onFinish()
    }

    val gradient = Brush.verticalGradient(
        colors = listOf(Color(0xFF7B2CBF), Color(0xFFC77DFF))
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .background(
                        color = Color.White.copy(alpha = 0.18f),
                        shape = RoundedCornerShape(30.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "D",
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "DesignPro Premium",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Seu estúdio digital",
                fontSize = 16.sp,
                color = Color.White
            )
        }
    }
}

@Composable
fun LoginScreen(
    usuario: Usuario,
    onLoginSuccess: (String) -> Unit,
    onGoToCadastro: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var mensagem by remember { mutableStateOf("") }

    val gradient = Brush.verticalGradient(
        colors = listOf(Color(0xFFF3E8FF), Color.White)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Entrar",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF5A189A)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Acesse seu painel premium",
            fontSize = 16.sp,
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("E-mail") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = senha,
                    onValueChange = { senha = it },
                    label = { Text("Senha") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (email == usuario.email && senha == usuario.senha) {
                            onLoginSuccess(usuario.nome)
                        } else {
                            mensagem = "E-mail ou senha inválidos."
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7B2CBF))
                ) {
                    Text("Entrar")
                }

                Spacer(modifier = Modifier.height(10.dp))

                TextButton(
                    onClick = {
                        email = usuario.email
                        senha = usuario.senha
                        mensagem = "Exemplo preenchido."
                    },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Usar exemplo")
                }

                TextButton(
                    onClick = onGoToCadastro,
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Criar conta")
                }

                if (mensagem.isNotEmpty()) {
                    Text(
                        text = mensagem,
                        color = Color(0xFF6A1B9A)
                    )
                }
            }
        }
    }
}

@Composable
fun CadastroScreen(
    onCadastroSuccess: (Usuario) -> Unit,
    onGoToLogin: () -> Unit
) {
    var nome by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var confirmarSenha by remember { mutableStateOf("") }
    var mensagem by remember { mutableStateOf("") }

    val gradient = Brush.verticalGradient(
        colors = listOf(Color(0xFFF3E8FF), Color.White)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Criar conta",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF5A189A)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Cadastre seu perfil de designer",
            fontSize = 16.sp,
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                OutlinedTextField(
                    value = nome,
                    onValueChange = { nome = it },
                    label = { Text("Nome") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("E-mail") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = senha,
                    onValueChange = { senha = it },
                    label = { Text("Senha") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = confirmarSenha,
                    onValueChange = { confirmarSenha = it },
                    label = { Text("Confirmar senha") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        when {
                            nome.isBlank() || email.isBlank() || senha.isBlank() || confirmarSenha.isBlank() -> {
                                mensagem = "Preencha todos os campos."
                            }
                            senha != confirmarSenha -> {
                                mensagem = "As senhas não conferem."
                            }
                            else -> {
                                onCadastroSuccess(
                                    Usuario(
                                        nome = nome,
                                        email = email,
                                        senha = senha
                                    )
                                )
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7B2CBF))
                ) {
                    Text("Cadastrar")
                }

                Spacer(modifier = Modifier.height(10.dp))

                TextButton(
                    onClick = onGoToLogin,
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Já tenho conta")
                }

                if (mensagem.isNotEmpty()) {
                    Text(
                        text = mensagem,
                        color = Color(0xFF6A1B9A)
                    )
                }
            }
        }
    }
}

@Composable
fun DesignProApp(
    nomeUsuario: String,
    onLogout: () -> Unit
) {
    var telaSelecionada by remember { mutableIntStateOf(0) }
    val pedidos = remember { mutableStateListOf<Pedido>() }

    Scaffold(
        bottomBar = {
            NavigationBar(
                modifier = Modifier.navigationBarsPadding()
            ) {
                NavigationBarItem(
                    selected = telaSelecionada == 0,
                    onClick = { telaSelecionada = 0 },
                    icon = { Text("🏠") },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = telaSelecionada == 1,
                    onClick = { telaSelecionada = 1 },
                    icon = { Text("🎨") },
                    label = { Text("Portfólio") }
                )
                NavigationBarItem(
                    selected = telaSelecionada == 2,
                    onClick = { telaSelecionada = 2 },
                    icon = { Text("💎") },
                    label = { Text("Serviços") }
                )
                NavigationBarItem(
                    selected = telaSelecionada == 3,
                    onClick = { telaSelecionada = 3 },
                    icon = { Text("📝") },
                    label = { Text("Pedidos") }
                )
                NavigationBarItem(
                    selected = telaSelecionada == 4,
                    onClick = { telaSelecionada = 4 },
                    icon = { Text("💰") },
                    label = { Text("Financeiro") }
                )
                NavigationBarItem(
                    selected = telaSelecionada == 5,
                    onClick = { telaSelecionada = 5 },
                    icon = { Text("👤") },
                    label = { Text("Perfil") }
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (telaSelecionada) {
                0 -> HomeScreenPremium(
                    nomeUsuario = nomeUsuario,
                    totalPedidos = pedidos.size,
                    onIrParaPedidos = { telaSelecionada = 3 },
                    onIrParaPortfolio = { telaSelecionada = 1 }
                )
                1 -> PortfolioScreenPremium()
                2 -> ServicesScreenPremium(
                    onSolicitar = { telaSelecionada = 3 }
                )
                3 -> BudgetScreenPremium(
                    pedidos = pedidos
                )
                4 -> FinanceScreenPremium(
                    pedidos = pedidos
                )
                5 -> ProfileScreenPremium(
                    nomeUsuario = nomeUsuario,
                    totalPedidos = pedidos.size,
                    onLogout = onLogout
                )
            }
        }
    }
}

@Composable
fun HomeScreenPremium(
    nomeUsuario: String,
    totalPedidos: Int,
    onIrParaPedidos: () -> Unit,
    onIrParaPortfolio: () -> Unit
) {
    val gradient = Brush.verticalGradient(
        colors = listOf(Color(0xFFF3E8FF), Color.White)
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(16.dp)
    ) {
        item {
            Text(
                text = "Olá, $nomeUsuario 👋",
                fontSize = 18.sp,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "DesignPro Premium",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF5A189A)
            )

            Spacer(modifier = Modifier.height(18.dp))

            PremiumStatsRow(totalPedidos = totalPedidos)

            Spacer(modifier = Modifier.height(18.dp))

            PremiumHeroCard(
                title = "Seu estúdio digital em um app",
                description = "Mostre seus trabalhos, organize pedidos e acompanhe seus ganhos."
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onIrParaPedidos,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7B2CBF))
                ) {
                    Text("Novo pedido")
                }

                Button(
                    onClick = onIrParaPortfolio,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC77DFF))
                ) {
                    Text("Portfólio")
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            SectionTitle("Destaques")

            PremiumInfoCard("✨", "Visual premium", "Um app bonito para valorizar seu trabalho.")
            PremiumInfoCard("📈", "Mais organização", "Controle pedidos e serviços em um só lugar.")
            PremiumInfoCard("💰", "Financeiro", "Acompanhe seus ganhos dentro do app.")
        }
    }
}

@Composable
fun PremiumStatsRow(totalPedidos: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        MiniPremiumStatCard("12+", "Artes")
        MiniPremiumStatCard("5", "Serviços")
        MiniPremiumStatCard(totalPedidos.toString(), "Pedidos")
    }
}

@Composable
fun MiniPremiumStatCard(number: String, label: String) {
    Card(
        modifier = Modifier.width(106.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8EEFF)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 16.dp, horizontal = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = number,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF7B2CBF)
            )
            Text(
                text = label,
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun PremiumHeroCard(title: String, description: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = title,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF6A1B9A)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = description,
                fontSize = 15.sp,
                color = Color.DarkGray
            )
        }
    }
}

@Composable
fun PremiumInfoCard(emoji: String, title: String, description: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = emoji, fontSize = 28.sp)
            Spacer(modifier = Modifier.width(14.dp))
            Column {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color(0xFF5A189A)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    color = Color.Gray,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun PortfolioScreenPremium() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState())
    ) {
        SectionTitle("Portfólio")
        Spacer(modifier = Modifier.height(12.dp))
        PortfolioPremiumCard("Logo para loja feminina", "Identidade delicada e moderna")
        PortfolioPremiumCard("Posts para Instagram", "Conteúdo visual para divulgação")
        PortfolioPremiumCard("Banner promocional", "Artes para campanhas e vendas")
        PortfolioPremiumCard("Identidade visual", "Paleta, tipografia e estilo")
        PortfolioPremiumCard("Story animado", "Peças rápidas para engajamento")
    }
}

@Composable
fun PortfolioPremiumCard(title: String, description: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.7f)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(Color(0xFFEAD7FF), Color(0xFFF7EDFF))
                        ),
                        shape = RoundedCornerShape(18.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Prévia premium",
                    color = Color(0xFF6A1B9A),
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4A148C)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = description,
                color = Color.Gray,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun ServicesScreenPremium(onSolicitar: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState())
    ) {
        SectionTitle("Serviços")
        Spacer(modifier = Modifier.height(12.dp))
        ServicePremiumCard("Criação de Logo", "R$ 120", "Logo profissional para marcas")
        ServicePremiumCard("Post para Instagram", "R$ 30", "Arte personalizada para feed")
        ServicePremiumCard("Pacote com 10 posts", "R$ 250", "Mais economia para o cliente")
        ServicePremiumCard("Identidade Visual", "R$ 350", "Construção completa da marca")
        ServicePremiumCard("Banner Digital", "R$ 80", "Peças para promoções e anúncios")

        Spacer(modifier = Modifier.height(18.dp))

        Button(
            onClick = onSolicitar,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7B2CBF))
        ) {
            Text("Solicitar orçamento")
        }
    }
}

@Composable
fun ServicePremiumCard(service: String, price: String, description: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = service,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = price,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF7B2CBF)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = description,
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun BudgetScreenPremium(pedidos: SnapshotStateList<Pedido>) {
    val context = LocalContext.current

    var nome by remember { mutableStateOf("") }
    var servico by remember { mutableStateOf("") }
    var detalhes by remember { mutableStateOf("") }
    var valor by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("Pendente") }
    var mensagemStatus by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        SectionTitle("Pedidos")

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Cadastre um pedido com valor e status.",
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = nome,
            onValueChange = { nome = it },
            label = { Text("Nome do cliente") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = servico,
            onValueChange = { servico = it },
            label = { Text("Serviço desejado") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = valor,
            onValueChange = { valor = it },
            label = { Text("Valor (ex: 250)") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = status,
            onValueChange = { status = it },
            label = { Text("Status (Pendente ou Pago)") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = detalhes,
            onValueChange = { detalhes = it },
            label = { Text("Detalhes do projeto") },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))

        Button(
            onClick = {
                if (
                    nome.isNotBlank() &&
                    servico.isNotBlank() &&
                    detalhes.isNotBlank() &&
                    valor.isNotBlank() &&
                    status.isNotBlank()
                ) {
                    pedidos.add(
                        Pedido(
                            nome = nome,
                            servico = servico,
                            detalhes = detalhes,
                            valor = valor,
                            status = status
                        )
                    )
                    mensagemStatus = "Pedido salvo com sucesso."
                    nome = ""
                    servico = ""
                    detalhes = ""
                    valor = ""
                    status = "Pendente"
                } else {
                    mensagemStatus = "Preencha todos os campos."
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7B2CBF))
        ) {
            Text("Salvar pedido")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                val numero = "5566981262719"
                val texto = "Olá! Vi o app DesignPro Premium e quero um orçamento."
                val uri = Uri.parse("https://wa.me/$numero?text=${Uri.encode(texto)}")
                context.startActivity(Intent(Intent.ACTION_VIEW, uri))
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366))
        ) {
            Text("Chamar no WhatsApp")
        }

        if (mensagemStatus.isNotEmpty()) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = mensagemStatus,
                color = Color(0xFF6A1B9A),
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Lista de pedidos",
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF5A189A)
        )

        Spacer(modifier = Modifier.height(10.dp))

        if (pedidos.isEmpty()) {
            EmptyPremiumCard(
                title = "Nenhum pedido cadastrado",
                description = "Os pedidos aparecerão aqui depois que forem salvos."
            )
        } else {
            LazyColumn {
                itemsIndexed(pedidos) { index, pedido ->
                    BudgetPremiumItemCard(
                        numero = index + 1,
                        pedido = pedido,
                        onRemove = { pedidos.removeAt(index) }
                    )
                }
            }
        }
    }
}

@Composable
fun BudgetPremiumItemCard(
    numero: Int,
    pedido: Pedido,
    onRemove: () -> Unit
) {
    val corStatus = if (pedido.status.lowercase() == "pago") {
        Color(0xFF1B8A3A)
    } else {
        Color(0xFFD97706)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8EEFF))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Pedido $numero",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color(0xFF5A189A)
            )

            Spacer(modifier = Modifier.height(8.dp))
            Text("Cliente: ${pedido.nome}")
            Text("Serviço: ${pedido.servico}")
            Text("Valor: R$ ${pedido.valor}")
            Text(
                text = "Status: ${pedido.status}",
                color = corStatus,
                fontWeight = FontWeight.Bold
            )
            Text("Detalhes: ${pedido.detalhes}")

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Remover pedido",
                color = Color(0xFFD32F2F),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onRemove() }
            )
        }
    }
}

@Composable
fun FinanceScreenPremium(pedidos: List<Pedido>) {
    val totalPedidos = pedidos.size
    val totalGeral = pedidos.sumOf { it.valor.toDoubleOrNull() ?: 0.0 }
    val totalPago = pedidos.filter { it.status.lowercase() == "pago" }
        .sumOf { it.valor.toDoubleOrNull() ?: 0.0 }
    val totalPendente = pedidos.filter { it.status.lowercase() != "pago" }
        .sumOf { it.valor.toDoubleOrNull() ?: 0.0 }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState())
    ) {
        SectionTitle("Financeiro")

        Spacer(modifier = Modifier.height(14.dp))

        FinanceCard("Total de pedidos", totalPedidos.toString(), Color(0xFF7B2CBF))
        FinanceCard("Total geral", "R$ ${formatarValor(totalGeral)}", Color(0xFF5A189A))
        FinanceCard("Total pago", "R$ ${formatarValor(totalPago)}", Color(0xFF1B8A3A))
        FinanceCard("Total pendente", "R$ ${formatarValor(totalPendente)}", Color(0xFFD97706))

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Resumo",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF5A189A)
        )

        Spacer(modifier = Modifier.height(10.dp))

        if (pedidos.isEmpty()) {
            EmptyPremiumCard(
                title = "Sem dados financeiros",
                description = "Cadastre pedidos com valor para ver seu resumo."
            )
        } else {
            pedidos.forEachIndexed { index, pedido ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Pedido ${index + 1}",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF5A189A)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Cliente: ${pedido.nome}")
                        Text("Serviço: ${pedido.servico}")
                        Text("Valor: R$ ${pedido.valor}")
                        Text("Status: ${pedido.status}")
                    }
                }
            }
        }
    }
}

@Composable
fun FinanceCard(titulo: String, valor: String, cor: Color) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = titulo,
                color = Color.Gray,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = valor,
                color = cor,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

fun formatarValor(valor: Double): String {
    return if (valor % 1.0 == 0.0) {
        valor.toInt().toString()
    } else {
        String.format("%.2f", valor)
    }
}

@Composable
fun ProfileScreenPremium(
    nomeUsuario: String,
    totalPedidos: Int,
    onLogout: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SectionTitle("Perfil")

        Spacer(modifier = Modifier.height(18.dp))

        Box(
            modifier = Modifier
                .size(100.dp)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(Color(0xFFC77DFF), Color(0xFF7B2CBF))
                    ),
                    shape = RoundedCornerShape(50.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = nomeUsuario.firstOrNull()?.uppercase() ?: "D",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = nomeUsuario,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4A148C)
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Designer gráfica e criadora de artes digitais",
            color = Color.DarkGray,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "Resumo profissional",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color(0xFF5A189A)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text("Pedidos recebidos: $totalPedidos")
                Text("Atendimento: Online")
                Text("Especialidade: logos, posts e identidade visual")
                Text("Status: disponível para novos projetos")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val numero = "5566981262719"
                val texto = "Olá! Quero falar com a designer."
                val uri = Uri.parse("https://wa.me/$numero?text=${Uri.encode(texto)}")
                context.startActivity(Intent(Intent.ACTION_VIEW, uri))
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366))
        ) {
            Text("Contato WhatsApp")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB00020))
        ) {
            Text("Sair")
        }

        Spacer(modifier = Modifier.height(18.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "DesignPro Premium Final",
            color = Color.Gray,
            fontSize = 14.sp
        )
    }
}

@Composable
fun EmptyPremiumCard(title: String, description: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8EEFF))
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color(0xFF5A189A)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = description,
                color = Color.DarkGray,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF5A189A)
    )
}
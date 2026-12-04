package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.foundation.Image
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.Surface
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.rememberCoroutineScope

import androidx.compose.ui.Alignment
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape

import kotlinx.coroutines.launch

import com.example.myapplication.ui.theme.MyApplicationTheme


// Paleta Frutiger Aero: aqua luminoso, azul profundo y superficies cristalinas.
private val PremiumNavy = Color(0xFF07516B)
private val PremiumTeal = Color(0xFF008F9C)
private val PremiumGold = Color(0xFFFFC857)
private val PremiumSurface = Color(0xEFFFFFFF)
private val PremiumSurfaceAlt = Color(0xDDF0FCFA)
private val PremiumText = Color(0xFF123B4A)
private val PremiumMuted = Color(0xFF426B78)
private val PremiumBorder = Color(0xFFA7DDE7)

private val AeroBackgroundBrush = Brush.verticalGradient(
    colors = listOf(
        Color(0xFF7DE3F2),
        Color(0xFFB9F2F2),
        Color(0xFFE9FCFF),
        Color(0xFFC8F3E8)
    )
)

private fun Modifier.aeroBackground(): Modifier = this
    .background(AeroBackgroundBrush)
    .drawBehind {
        // Burbujas ambientales sutiles, inspiradas en Frutiger Aero.
        drawCircle(Color.White.copy(alpha = 0.22f), radius = size.minDimension * 0.17f,
            center = Offset(size.width * 0.94f, size.height * 0.13f))
        drawCircle(Color(0xFF53D7D0).copy(alpha = 0.12f), radius = size.minDimension * 0.23f,
            center = Offset(size.width * 0.04f, size.height * 0.76f))
        drawCircle(Color.White.copy(alpha = 0.14f), radius = size.minDimension * 0.09f,
            center = Offset(size.width * 0.82f, size.height * 0.82f))
    }


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                Aplicacion()
            }
        }
    }
}



@Composable
fun Aplicacion() {

    var paginaActual by remember {
        mutableStateOf(1)
    }

    var pantallaActual by remember {
        mutableStateOf("finanzas")
    }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Color(0xF2F7FFFF)
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color(0xFF00B9C8), Color(0xFF087B9A), Color(0xFF07516B))
                            )
                        )
                        .padding(start = 24.dp, top = 40.dp, bottom = 20.dp)
                ) {
                    Text(
                        text = "MENÚ",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(PremiumBorder))

                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {

                NavigationDrawerItem(
                    label = {
                        Text(
                            text = "Finanzas",
                            fontSize = 17.sp,
                            color = PremiumNavy
                        )
                    },
                    selected = pantallaActual == "finanzas",
                    onClick = {
                        pantallaActual = "finanzas"
                        paginaActual = 1
                        scope.launch {
                            drawerState.close()
                        }
                    },
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 6.dp
                    )
                )

                NavigationDrawerItem(
                    label = {
                        Text(
                            text = "Calculadora de porcientos integrales",
                            fontSize = 17.sp,
                            color = PremiumNavy
                        )
                    },
                    selected = pantallaActual == "calculadora",
                    onClick = {
                        pantallaActual = "calculadora"
                        scope.launch {
                            drawerState.close()
                        }
                    },
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 6.dp
                    )
                )

                NavigationDrawerItem(
                    label = {
                        Text(
                            text = "Gráfico prueba",
                            fontSize = 17.sp,
                            color = PremiumNavy
                        )
                    },
                    selected = pantallaActual == "grafico",
                    onClick = {
                        pantallaActual = "grafico"
                        scope.launch {
                            drawerState.close()
                        }
                    },
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 6.dp
                    )
                )

                NavigationDrawerItem(
                    label = {
                        Text(
                            text = "Ciclo de efectivo v1",
                            fontSize = 17.sp,
                            color = PremiumNavy
                        )
                    },
                    selected = pantallaActual == "ciclo_efectivo_v1",
                    onClick = {
                        pantallaActual = "ciclo_efectivo_v1"
                        scope.launch {
                            drawerState.close()
                        }
                    },
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 6.dp
                    )
                )

                NavigationDrawerItem(
                    label = {
                        Text(
                            text = "Ciclo de efectivo v2",
                            fontSize = 17.sp,
                            color = PremiumNavy
                        )
                    },
                    selected = pantallaActual == "ciclo_efectivo_v2",
                    onClick = {
                        pantallaActual = "ciclo_efectivo_v2"
                        scope.launch {
                            drawerState.close()
                        }
                    },
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 6.dp
                    )
                )

                NavigationDrawerItem(
                    label = {
                        Text(
                            text = "Ciclo de efectivo v3",
                            fontSize = 17.sp,
                            color = PremiumNavy
                        )
                    },
                    selected = pantallaActual == "ciclo_efectivo_v3",
                    onClick = {
                        pantallaActual = "ciclo_efectivo_v3"
                        scope.launch {
                            drawerState.close()
                        }
                    },
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 6.dp
                    )
                )

                NavigationDrawerItem(
                    label = {
                        Text(
                            text = "Ensayo",
                            fontSize = 17.sp,
                            color = PremiumNavy
                        )
                    },
                    selected = pantallaActual == "ensayo",
                    onClick = {
                        pantallaActual = "ensayo"
                        scope.launch {
                            drawerState.close()
                        }
                    },
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 6.dp
                    )
                )

                NavigationDrawerItem(
                    label = {
                        Text(
                            text = "Organigrama del sistema financiero",
                            fontSize = 17.sp,
                            color = PremiumNavy
                        )
                    },
                    selected = pantallaActual == "organigrama",
                    onClick = {
                        pantallaActual = "organigrama"
                        scope.launch {
                            drawerState.close()
                        }
                    },
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 6.dp
                    )
                )
                }
            }
        }
    ) {

        Box(
            modifier = Modifier.fillMaxSize()
        ) {

            if (pantallaActual == "finanzas") {

                when (paginaActual) {

                    1 -> Portada {
                        paginaActual = 2
                    }

                    2 -> PaginaDos(
                        alAtras = { paginaActual = 1 },
                        alSiguiente = { paginaActual = 3 }
                    )

                    3 -> PaginaTres(
                        alAtras = { paginaActual = 2 },
                        alSiguiente = { paginaActual = 4 }
                    )

                    4 -> PaginaCuatro(
                        alAtras = { paginaActual = 3 },
                        alSiguiente = { paginaActual = 5 }
                    )

                    5 -> PaginaCinco(
                        alAtras = { paginaActual = 4 },
                        alSiguiente = { paginaActual = 6 }
                    )

                    6 -> PaginaSeis(
                        alAtras = { paginaActual = 5 },
                        alSiguiente = { paginaActual = 7 }
                    )

                    7 -> PaginaSiete(
                        alAtras = { paginaActual = 6 },
                        alSiguiente = { paginaActual = 8 }
                    )

                    8 -> PaginaOcho(
                        alAtras = { paginaActual = 7 },
                        alSiguiente = { paginaActual = 9 }
                    )

                    9 -> PaginaNueve(
                        alAtras = { paginaActual = 8 },
                        alSiguiente = { paginaActual = 10 }
                    )

                    10 -> PaginaFinal(
                        alAtras = { paginaActual = 9 }
                    )
                }

            } else if (pantallaActual == "calculadora") {

                CalculadoraPorcientosIntegrales()

            } else if (pantallaActual == "grafico") {

                GraficoPrueba()

            } else if (pantallaActual == "ciclo_efectivo_v1") {

                CicloEfectivoV1()

            } else if (pantallaActual == "ciclo_efectivo_v2") {

                CicloEfectivoV2()

            } else if (pantallaActual == "ciclo_efectivo_v3") {

                CicloEfectivoV3()

            } else if (pantallaActual == "ensayo") {

                EnsayoSistemaFinanciero()

            } else if (pantallaActual == "organigrama") {

                OrganigramaSistemaFinanciero()

            }

            // Botón de tres rayas para abrir el menú.
            Text(
                text = "☰",
                fontSize = 30.sp,
                color = Color.White,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 34.dp, end = 14.dp)
                    .background(
                        Brush.verticalGradient(listOf(Color(0xFF55DDE6), Color(0xFF078FA8))),
                        RoundedCornerShape(14.dp)
                    )
                    .padding(horizontal = 12.dp, vertical = 5.dp)
                    .clickable {
                        scope.launch {
                            drawerState.open()
                        }
                    }
            )
        }
    }
}

@Composable
fun CalculadoraPorcientosIntegrales() {

    var calculadoraSeleccionada by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .aeroBackground()
            .padding(start = 18.dp, end = 18.dp, top = 70.dp, bottom = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "HERRAMIENTAS FINANCIERAS",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = PremiumGold,
            letterSpacing = 1.8.sp
        )

        Spacer(modifier = Modifier.height(7.dp))

        Text(
            text = "Calculadora de\nporcientos integrales",
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold,
            color = PremiumNavy,
            textAlign = TextAlign.Center,
            lineHeight = 32.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Analiza la composición porcentual de tus estados financieros.",
            fontSize = 14.sp,
            color = PremiumMuted,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = PremiumSurface),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.95f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 9.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "Selecciona una herramienta",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumNavy
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Elige el estado financiero que deseas analizar.",
                    fontSize = 13.sp,
                    color = PremiumMuted
                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { calculadoraSeleccionada = 1 },
                        modifier = Modifier.weight(1f).height(64.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (calculadoraSeleccionada == 1) Color(0xFF078FA8) else Color(0xFFDDF7FA),
                            contentColor = if (calculadoraSeleccionada == 1) Color.White else PremiumNavy
                        ),
                        shape = RoundedCornerShape(14.dp),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp, pressedElevation = 2.dp)
                    ) {
                        Text(
                            text = "Estado de\nresultados",
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold,
                            lineHeight = 18.sp
                        )
                    }

                    Button(
                        onClick = { calculadoraSeleccionada = 2 },
                        modifier = Modifier.weight(1f).height(64.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (calculadoraSeleccionada == 2) Color(0xFF078FA8) else Color(0xFFDDF7FA),
                            contentColor = if (calculadoraSeleccionada == 2) Color.White else PremiumNavy
                        ),
                        shape = RoundedCornerShape(14.dp),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp, pressedElevation = 2.dp)
                    ) {
                        Text(
                            text = "Balance\ngeneral",
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold,
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }

        if (calculadoraSeleccionada == 0) {
            Spacer(modifier = Modifier.height(22.dp))
            Text(
                text = "Selecciona una de las dos opciones para comenzar.",
                fontSize = 13.sp,
                color = PremiumMuted,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        when (calculadoraSeleccionada) {
            1 -> CalculadoraEstadoResultados()
            2 -> CalculadoraBalanceGeneral()
        }
    }
}



@Composable
private fun CicloResultadoFila(nombre: String, valor: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(PremiumSurfaceAlt, RoundedCornerShape(12.dp))
            .padding(horizontal = 12.dp, vertical = 11.dp),
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(nombre, color = PremiumText, fontSize = 14.sp, modifier = Modifier.weight(1f))
        Text(valor, color = PremiumNavy, fontSize = 14.sp, fontWeight = FontWeight.Bold)
    }
    Spacer(modifier = Modifier.height(7.dp))
}

@Composable
fun CicloEfectivoV1() {
    var inventarioPromedio by remember { mutableStateOf("300000") }
    var costoVentasAnual by remember { mutableStateOf("2400000") }
    var cuentasCobrarPromedio by remember { mutableStateOf("260000") }
    var ventasAnuales by remember { mutableStateOf("3120000") }
    var cuentasPagarPromedio by remember { mutableStateOf("180000") }
    var comprasAnuales by remember { mutableStateOf("2184000") }

    val inventario = numero(inventarioPromedio)
    val costoVentas = numero(costoVentasAnual)
    val cuentasCobrar = numero(cuentasCobrarPromedio)
    val ventas = numero(ventasAnuales)
    val cuentasPagar = numero(cuentasPagarPromedio)
    val compras = numero(comprasAnuales)

    val diasInventario = if (costoVentas > 0.0) inventario / costoVentas * 365.0 else null
    val diasCobro = if (ventas > 0.0) cuentasCobrar / ventas * 365.0 else null
    val diasPago = if (compras > 0.0) cuentasPagar / compras * 365.0 else null
    val cicloOperativo = if (diasInventario != null && diasCobro != null) diasInventario + diasCobro else null
    val cicloEfectivo = if (cicloOperativo != null && diasPago != null) cicloOperativo - diasPago else null

    // Rotaciones (veces por año) = 365 ÷ período en días
    val rotacionInventario = if (diasInventario != null && diasInventario > 0.0) 365.0 / diasInventario else null
    val rotacionCxC = if (diasCobro != null && diasCobro > 0.0) 365.0 / diasCobro else null
    val rotacionCxP = if (diasPago != null && diasPago > 0.0) 365.0 / diasPago else null

    fun formatoDias(valor: Double?): String =
        if (valor == null || !valor.isFinite()) "--"
        else String.format(java.util.Locale.US, "%.1f días", valor)

    fun formatoVeces(valor: Double?): String =
        if (valor == null || !valor.isFinite()) "--"
        else String.format(java.util.Locale.US, "%.2f veces", valor)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .aeroBackground()
            .padding(start = 18.dp, end = 18.dp, top = 72.dp, bottom = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "HERRAMIENTAS FINANCIERAS",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = PremiumGold,
            letterSpacing = 1.8.sp
        )
        Spacer(modifier = Modifier.height(7.dp))
        Text(
            text = "Ciclo de efectivo v1",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = PremiumNavy,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Calcula cuánto tiempo tarda el dinero invertido en la operación en regresar a la empresa.",
            fontSize = 14.sp,
            color = PremiumMuted,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = PremiumSurface),
            border = BorderStroke(1.dp, PremiumBorder.copy(alpha = 0.8f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "DATOS DE LA EMPRESA",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumTeal,
                    letterSpacing = 1.2.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Son cifras de ejemplo. Puedes modificarlas para probar distintos escenarios.",
                    fontSize = 13.sp,
                    color = PremiumMuted
                )
                Spacer(modifier = Modifier.height(12.dp))

                CampoNumero("Inventario promedio ($)", inventarioPromedio) { inventarioPromedio = it }
                Spacer(modifier = Modifier.height(8.dp))
                CampoNumero("Costo de ventas anual ($)", costoVentasAnual) { costoVentasAnual = it }
                Spacer(modifier = Modifier.height(8.dp))
                CampoNumero("Cuentas por cobrar promedio ($)", cuentasCobrarPromedio) { cuentasCobrarPromedio = it }
                Spacer(modifier = Modifier.height(8.dp))
                CampoNumero("Ventas anuales ($)", ventasAnuales) { ventasAnuales = it }
                Spacer(modifier = Modifier.height(8.dp))
                CampoNumero("Cuentas por pagar promedio ($)", cuentasPagarPromedio) { cuentasPagarPromedio = it }
                Spacer(modifier = Modifier.height(8.dp))
                CampoNumero("Compras anuales ($)", comprasAnuales) { comprasAnuales = it }

                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = {
                        inventarioPromedio = "300000"
                        costoVentasAnual = "2400000"
                        cuentasCobrarPromedio = "260000"
                        ventasAnuales = "3120000"
                        cuentasPagarPromedio = "180000"
                        comprasAnuales = "2184000"
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = PremiumTeal),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("RESTAURAR DATOS DE EJEMPLO", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = PremiumSurface),
            border = BorderStroke(1.dp, PremiumBorder.copy(alpha = 0.8f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "RESULTADOS",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumTeal,
                    letterSpacing = 1.2.sp
                )
                Spacer(modifier = Modifier.height(12.dp))
                CicloResultadoFila("Rotación del inventario", formatoVeces(rotacionInventario))
                CicloResultadoFila("Edad promedio del inventario", formatoDias(diasInventario))
                CicloResultadoFila("Rotación CxC (cuentas por cobrar)", formatoVeces(rotacionCxC))
                CicloResultadoFila("Período promedio de cobro (PPC)", formatoDias(diasCobro))
                CicloResultadoFila("Ciclo operativo", formatoDias(cicloOperativo))
                CicloResultadoFila("Rotación CxP (cuentas por pagar)", formatoVeces(rotacionCxP))
                CicloResultadoFila("Período promedio de pago (PPP)", formatoDias(diasPago))
                Box(
                    modifier = Modifier
                        .padding(vertical = 10.dp)
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(PremiumBorder)
                )
                Text(
                    text = "CICLO DE CONVERSIÓN DEL EFECTIVO",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumNavy,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = formatoDias(cicloEfectivo),
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = PremiumTeal,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = when {
                        cicloEfectivo == null -> "Introduce valores mayores que cero en costo de ventas, ventas y compras para calcular el ciclo."
                        cicloEfectivo > 0.0 -> "La empresa tarda aproximadamente ${String.format(java.util.Locale.US, "%.1f", cicloEfectivo)} días en recuperar el efectivo invertido en su operación."
                        cicloEfectivo < 0.0 -> "La empresa cobra, en promedio, antes de tener que pagar y completar su ciclo operativo."
                        else -> "La empresa recupera el efectivo aproximadamente en el mismo momento en que cubre sus pagos operativos."
                    },
                    fontSize = 14.sp,
                    color = PremiumMuted,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = PremiumSurfaceAlt),
            border = BorderStroke(1.dp, PremiumBorder.copy(alpha = 0.8f))
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "¿CÓMO SE CALCULA?",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumTeal,
                    letterSpacing = 1.2.sp
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text("1. Rotación del inventario = Costo de ventas ÷ Inventario promedio", color = PremiumText, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(7.dp))
                Text("2. Edad promedio del inventario = 365 ÷ Rotación del inventario", color = PremiumText, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(7.dp))
                Text("3. Rotación CxC = Ventas ÷ CxC promedio  |  PPC = CxC ÷ (Ventas ÷ 365)", color = PremiumText, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(7.dp))
                Text("4. Rotación CxP = Compras ÷ CxP promedio  |  PPP = CxP ÷ (Compras ÷ 365)", color = PremiumText, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(7.dp))
                Text("5. Ciclo operativo = Edad del inventario + PPC", color = PremiumText, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(7.dp))
                Text("6. Ciclo de efectivo = Ciclo operativo − PPP", color = PremiumText, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Interpretación: un ciclo positivo indica cuántos días la empresa necesita financiar su operación antes de recuperar el efectivo. Un ciclo negativo puede significar que cobra a sus clientes antes de pagar a sus proveedores.",
                    fontSize = 13.sp,
                    color = PremiumMuted
                )
            }
        }
        Spacer(modifier = Modifier.height(18.dp))
    }
}

@Composable
fun CicloEfectivoV2() {
    var inventarioPromedio by remember { mutableStateOf("300000") }
    var costoVentasAnual by remember { mutableStateOf("2400000") }

    val inventario = numero(inventarioPromedio)
    val costoVentas = numero(costoVentasAnual)

    val diasInventario = if (costoVentas > 0.0) inventario / costoVentas * 365.0 else null
    // Ciclo de efectivo aproximado: se asume que el período de cobro y el de pago son similares
    // y se compensan, por lo que el ciclo equivale a la edad promedio del inventario.
    val cicloEfectivo = diasInventario

    // Rotaciones (veces por año) = 365 ÷ período en días
    val rotacionInventario = if (diasInventario != null && diasInventario > 0.0) 365.0 / diasInventario else null

    fun formatoDias(valor: Double?): String =
        if (valor == null || !valor.isFinite()) "--"
        else String.format(java.util.Locale.US, "%.1f días", valor)

    fun formatoVeces(valor: Double?): String =
        if (valor == null || !valor.isFinite()) "--"
        else String.format(java.util.Locale.US, "%.2f veces", valor)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .aeroBackground()
            .padding(start = 18.dp, end = 18.dp, top = 72.dp, bottom = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "HERRAMIENTAS FINANCIERAS",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = PremiumGold,
            letterSpacing = 1.8.sp
        )
        Spacer(modifier = Modifier.height(7.dp))
        Text(
            text = "Ciclo de efectivo v2",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = PremiumNavy,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Calcula cuánto tiempo tarda el dinero invertido en la operación en regresar a la empresa.",
            fontSize = 14.sp,
            color = PremiumMuted,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = PremiumSurface),
            border = BorderStroke(1.dp, PremiumBorder.copy(alpha = 0.8f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "DATOS DE LA EMPRESA",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumTeal,
                    letterSpacing = 1.2.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Son cifras de ejemplo. Puedes modificarlas para probar distintos escenarios.",
                    fontSize = 13.sp,
                    color = PremiumMuted
                )
                Spacer(modifier = Modifier.height(12.dp))

                CampoNumero("Inventario promedio ($)", inventarioPromedio) { inventarioPromedio = it }
                Spacer(modifier = Modifier.height(8.dp))
                CampoNumero("Costo de ventas anual ($)", costoVentasAnual) { costoVentasAnual = it }

                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = {
                        inventarioPromedio = "300000"
                        costoVentasAnual = "2400000"
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = PremiumTeal),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("RESTAURAR DATOS DE EJEMPLO", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = PremiumSurface),
            border = BorderStroke(1.dp, PremiumBorder.copy(alpha = 0.8f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "RESULTADOS",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumTeal,
                    letterSpacing = 1.2.sp
                )
                Spacer(modifier = Modifier.height(12.dp))
                CicloResultadoFila("Rotación del inventario", formatoVeces(rotacionInventario))
                CicloResultadoFila("Edad promedio del inventario", formatoDias(diasInventario))
                Box(
                    modifier = Modifier
                        .padding(vertical = 10.dp)
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(PremiumBorder)
                )
                Text(
                    text = "CICLO DE CONVERSIÓN DEL EFECTIVO",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumNavy,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = formatoDias(cicloEfectivo),
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = PremiumTeal,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = when {
                        cicloEfectivo == null -> "Introduce un costo de ventas mayor que cero para calcular el ciclo."
                        cicloEfectivo > 0.0 -> "La empresa tarda aproximadamente ${String.format(java.util.Locale.US, "%.1f", cicloEfectivo)} días en recuperar el efectivo invertido en su operación."
                        else -> "La empresa recupera el efectivo aproximadamente en el mismo momento en que cubre sus pagos operativos."
                    },
                    fontSize = 14.sp,
                    color = PremiumMuted,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Cifra aproximada: se asume que los días de cobro y de pago son similares y se compensan.",
                    fontSize = 12.sp,
                    color = PremiumMuted,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = PremiumSurfaceAlt),
            border = BorderStroke(1.dp, PremiumBorder.copy(alpha = 0.8f))
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "¿CÓMO SE CALCULA?",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumTeal,
                    letterSpacing = 1.2.sp
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text("1. Rotación del inventario = Costo de ventas ÷ Inventario promedio", color = PremiumText, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(7.dp))
                Text("2. Edad promedio del inventario = 365 ÷ Rotación del inventario", color = PremiumText, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(7.dp))
                Text("3. Ciclo de efectivo (aproximado) = Edad promedio del inventario, asumiendo que el período de cobro y el de pago se compensan", color = PremiumText, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Interpretación: un ciclo positivo indica cuántos días la empresa necesita financiar su operación antes de recuperar el efectivo. Entre menos días, más rápido se recupera la inversión.",
                    fontSize = 13.sp,
                    color = PremiumMuted
                )
            }
        }
        Spacer(modifier = Modifier.height(18.dp))
    }
}

@Composable
fun CicloEfectivoV3() {
    var inventarioPromedio by remember { mutableStateOf("300000") }
    var costoVentasAnual by remember { mutableStateOf("2400000") }
    var ventasAnuales by remember { mutableStateOf("3120000") }
    var comprasAnuales by remember { mutableStateOf("2184000") }

    val inventario = numero(inventarioPromedio)
    val costoVentas = numero(costoVentasAnual)

    val diasInventario = if (costoVentas > 0.0) inventario / costoVentas * 365.0 else null
    // Ciclo de efectivo aproximado: se asume que el período de cobro y el de pago son similares
    // y se compensan, por lo que el ciclo equivale a la edad promedio del inventario.
    val cicloEfectivo = diasInventario

    // Rotaciones (veces por año) = 365 ÷ período en días
    val rotacionInventario = if (diasInventario != null && diasInventario > 0.0) 365.0 / diasInventario else null

    fun formatoDias(valor: Double?): String =
        if (valor == null || !valor.isFinite()) "--"
        else String.format(java.util.Locale.US, "%.1f días", valor)

    fun formatoVeces(valor: Double?): String =
        if (valor == null || !valor.isFinite()) "--"
        else String.format(java.util.Locale.US, "%.2f veces", valor)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .aeroBackground()
            .padding(start = 18.dp, end = 18.dp, top = 72.dp, bottom = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "HERRAMIENTAS FINANCIERAS",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = PremiumGold,
            letterSpacing = 1.8.sp
        )
        Spacer(modifier = Modifier.height(7.dp))
        Text(
            text = "Ciclo de efectivo v3",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = PremiumNavy,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Calcula cuánto tiempo tarda el dinero invertido en la operación en regresar a la empresa.",
            fontSize = 14.sp,
            color = PremiumMuted,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = PremiumSurface),
            border = BorderStroke(1.dp, PremiumBorder.copy(alpha = 0.8f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "DATOS DE LA EMPRESA",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumTeal,
                    letterSpacing = 1.2.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Son cifras de ejemplo. Puedes modificarlas para probar distintos escenarios.",
                    fontSize = 13.sp,
                    color = PremiumMuted
                )
                Spacer(modifier = Modifier.height(12.dp))

                CampoNumero("Inventario promedio ($)", inventarioPromedio) { inventarioPromedio = it }
                Spacer(modifier = Modifier.height(8.dp))
                CampoNumero("Costo de ventas anual ($)", costoVentasAnual) { costoVentasAnual = it }
                Spacer(modifier = Modifier.height(8.dp))
                CampoNumero("Ventas anuales ($)", ventasAnuales) { ventasAnuales = it }
                Spacer(modifier = Modifier.height(8.dp))
                CampoNumero("Compras anuales ($)", comprasAnuales) { comprasAnuales = it }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Ventas y compras se muestran como referencia; en esta versión no modifican el resultado.",
                    fontSize = 12.sp,
                    color = PremiumMuted
                )

                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = {
                        inventarioPromedio = "300000"
                        costoVentasAnual = "2400000"
                        ventasAnuales = "3120000"
                        comprasAnuales = "2184000"
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = PremiumTeal),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("RESTAURAR DATOS DE EJEMPLO", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = PremiumSurface),
            border = BorderStroke(1.dp, PremiumBorder.copy(alpha = 0.8f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "RESULTADOS",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumTeal,
                    letterSpacing = 1.2.sp
                )
                Spacer(modifier = Modifier.height(12.dp))
                CicloResultadoFila("Rotación del inventario", formatoVeces(rotacionInventario))
                CicloResultadoFila("Edad promedio del inventario", formatoDias(diasInventario))
                Box(
                    modifier = Modifier
                        .padding(vertical = 10.dp)
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(PremiumBorder)
                )
                Text(
                    text = "CICLO DE CONVERSIÓN DEL EFECTIVO",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumNavy,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = formatoDias(cicloEfectivo),
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = PremiumTeal,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = when {
                        cicloEfectivo == null -> "Introduce un costo de ventas mayor que cero para calcular el ciclo."
                        cicloEfectivo > 0.0 -> "La empresa tarda aproximadamente ${String.format(java.util.Locale.US, "%.1f", cicloEfectivo)} días en recuperar el efectivo invertido en su operación."
                        else -> "La empresa recupera el efectivo aproximadamente en el mismo momento en que cubre sus pagos operativos."
                    },
                    fontSize = 14.sp,
                    color = PremiumMuted,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Cifra aproximada: se asume que los días de cobro y de pago son similares y se compensan.",
                    fontSize = 12.sp,
                    color = PremiumMuted,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = PremiumSurfaceAlt),
            border = BorderStroke(1.dp, PremiumBorder.copy(alpha = 0.8f))
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "¿CÓMO SE CALCULA?",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumTeal,
                    letterSpacing = 1.2.sp
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text("1. Rotación del inventario = Costo de ventas ÷ Inventario promedio", color = PremiumText, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(7.dp))
                Text("2. Edad promedio del inventario = 365 ÷ Rotación del inventario", color = PremiumText, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(7.dp))
                Text("3. Ciclo de efectivo (aproximado) = Edad promedio del inventario, asumiendo que el período de cobro y el de pago se compensan", color = PremiumText, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Interpretación: un ciclo positivo indica cuántos días la empresa necesita financiar su operación antes de recuperar el efectivo. Entre menos días, más rápido se recupera la inversión.",
                    fontSize = 13.sp,
                    color = PremiumMuted
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        InformeCambiosCiclo()
        Spacer(modifier = Modifier.height(18.dp))
    }
}

@Composable
private fun InformeCambiosCiclo() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = PremiumSurface),
        border = BorderStroke(1.dp, PremiumBorder.copy(alpha = 0.8f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = "INFORME DE CAMBIOS",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = PremiumTeal,
                letterSpacing = 1.2.sp
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Esta app tiene tres versiones del ciclo de efectivo porque la pantalla fue cambiando conforme se ajustó a lo que se necesitaba. Las dejamos todas para poder compararlas.",
                fontSize = 14.sp,
                color = PremiumText
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Versión 1: es la original. Usa los seis datos (inventario, costo de ventas, cuentas por cobrar, ventas, cuentas por pagar y compras) y calcula todo paso a paso: rotaciones, períodos de cobro y de pago, ciclo operativo y ciclo de efectivo. Con las cifras de ejemplo da 46.0 días.",
                fontSize = 14.sp,
                color = PremiumText
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Versión 2: después se pidió una pantalla sin cuentas por cobrar ni por pagar y con un resultado cercano a 45.5 días. Sin esos datos ya no se pueden calcular el cobro y el pago, así que quedaron solo inventario y costo de ventas. Como en este ejemplo los días de cobro (30.4) y de pago (30.1) casi se compensan, el ciclo se aproxima con la edad del inventario: 45.6 días.",
                fontSize = 14.sp,
                color = PremiumText
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Versión 3: esta misma pantalla, pero con ventas y compras anuales a la vista, para que se parezca más a la original. Esos dos datos ya no intervienen en el cálculo; el resultado sigue siendo el mismo de la versión 2.",
                fontSize = 14.sp,
                color = PremiumText
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "En resumen: la versión 1 es el cálculo completo y las versiones 2 y 3 son una aproximación simplificada. Esa aproximación funciona bien cuando el cobro y el pago tardan casi lo mismo, pero con otros datos puede alejarse del ciclo real.",
                fontSize = 13.sp,
                color = PremiumMuted
            )
        }
    }
}

@Composable
fun EnsayoSistemaFinanciero() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .aeroBackground()
            .padding(start = 18.dp, end = 18.dp, top = 72.dp, bottom = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "ENSAYO",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = PremiumGold,
            letterSpacing = 1.8.sp
        )
        Spacer(modifier = Modifier.height(7.dp))
        Text(
            text = "Ensayo del sistema financiero",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = PremiumNavy,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = PremiumSurface),
            border = BorderStroke(1.dp, PremiumBorder.copy(alpha = 0.8f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "Después de haber visto el tema del sistema financiero mexicano, nos dimos cuenta de que es algo que está presente en nuestra vida diaria, aunque muchas veces no nos ponemos a pensar en cómo funciona. Antes relacionábamos este tema principalmente con los bancos, pero ahora entendemos que abarca muchas más instituciones que trabajan para que el dinero pueda circular y las personas puedan realizar diferentes operaciones, como ahorrar, pedir préstamos, invertir o hacer transferencias.",
                    fontSize = 14.sp,
                    color = PremiumText
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Durante el tema conocimos varias instituciones y aprendimos que cada una tiene una función diferente. Por ejemplo, el Banco de México es el banco central y se encarga de mantener estable el valor de nuestra moneda. También está la SHCP, que se encarga de coordinar la política financiera del Gobierno; la CNBV, que supervisa a las instituciones financieras; la CONDUSEF, que ayuda a las personas cuando tienen algún problema con los servicios financieros, y el IPAB, que protege los depósitos bancarios asegurados. Aunque sus funciones son distintas, todas son importantes para que exista un mejor funcionamiento del sistema financiero.",
                    fontSize = 14.sp,
                    color = PremiumText
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Otro punto que nos pareció interesante fue conocer cómo los bancos forman parte de nuestras actividades cotidianas. No solamente sirven para guardar nuestro dinero, también nos permiten realizar pagos, recibir depósitos, solicitar créditos y hacer transferencias. Además, con los avances de la tecnología, muchos de estos servicios ahora se pueden utilizar desde un celular, lo que hace que sean más accesibles y rápidos. Un ejemplo de esto es el SPEI, que permite enviar dinero de una cuenta a otra de manera electrónica.",
                    fontSize = 14.sp,
                    color = PremiumText
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Como grupo, consideramos que conocer este tema es importante porque nos ayuda a entender mejor cómo se maneja el dinero en nuestro país y por qué existen tantas instituciones encargadas de regular, supervisar y proteger los servicios financieros. También nos hace reflexionar sobre la importancia de aprender a administrar nuestro dinero, ahorrar y tener cuidado al solicitar créditos.",
                    fontSize = 14.sp,
                    color = PremiumText
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Finalmente, nos quedamos con la idea de que el sistema financiero mexicano no solamente beneficia a los bancos o a las grandes empresas, sino también a nosotros como ciudadanos, porque en algún momento necesitaremos utilizar alguno de sus servicios. Por eso, conocer cómo funciona nos permite estar mejor informados y tomar decisiones más responsables en nuestra vida diaria.",
                    fontSize = 14.sp,
                    color = PremiumText
                )
                Spacer(modifier = Modifier.height(10.dp))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = PremiumSurfaceAlt),
            border = BorderStroke(1.dp, PremiumBorder.copy(alpha = 0.8f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "PREGUNTAS Y RESPUESTAS",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumTeal,
                    letterSpacing = 1.2.sp
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "1. Si el Banco de México es autónomo, ¿por qué sus decisiones sobre las tasas de interés pueden afectar a los bancos, las empresas y a las personas, aunque no dependa del Gobierno?",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumNavy
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Respuesta: Porque Banxico utiliza la política monetaria para influir en las condiciones económicas, especialmente para mantener la estabilidad de los precios. Sus decisiones afectan el costo del crédito y el ahorro.",
                    fontSize = 14.sp,
                    color = PremiumText
                )
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "2. Si el IPAB protege los depósitos bancarios y la CONDUSEF defiende a los usuarios, ¿por qué no pueden cumplir la misma función y sustituirse entre sí?",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumNavy
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Respuesta: Porque tienen responsabilidades diferentes: el IPAB protege determinados depósitos bancarios ante problemas de las instituciones, mientras que la CONDUSEF orienta y defiende a los usuarios cuando tienen problemas con servicios financieros.",
                    fontSize = 14.sp,
                    color = PremiumText
                )
                Spacer(modifier = Modifier.height(14.dp))
            }
        }

        Spacer(modifier = Modifier.height(18.dp))
    }
}

private val OrgAzulClaro = Color(0xFFE6F0FA)
private val OrgAzulBorde = Color(0xFF9DB8D6)
private val OrgVerdeClaro = Color(0xFFE4F6EF)
private val OrgVerdeBorde = Color(0xFF9ED3BD)
private val OrgDorado = Color(0xFFFFF4D6)
private val OrgDoradoBorde = Color(0xFFE6C36A)

@Composable
private fun NodoOrg(
    titulo: String,
    detalle: String? = null,
    fondo: Color,
    borde: Color,
    colorTitulo: Color = PremiumNavy,
    colorDetalle: Color = PremiumMuted
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = fondo),
        border = BorderStroke(1.dp, borde),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = titulo,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = colorTitulo,
                textAlign = TextAlign.Center
            )
            if (detalle != null) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = detalle,
                    fontSize = 12.sp,
                    color = colorDetalle,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun RamaOrg(
    encabezado: String,
    detalleEncabezado: String? = null,
    hijos: List<Pair<String, String>>,
    fondoHijos: Color,
    bordeHijos: Color
) {
    val colorLinea = PremiumTeal.copy(alpha = 0.55f)
    NodoOrg(
        titulo = encabezado,
        detalle = detalleEncabezado,
        fondo = PremiumTeal,
        borde = PremiumTeal,
        colorTitulo = Color.White,
        colorDetalle = Color.White.copy(alpha = 0.9f)
    )
    Column(
        modifier = Modifier
            .padding(start = 10.dp)
            .drawBehind {
                drawLine(
                    color = colorLinea,
                    start = Offset(0f, 0f),
                    end = Offset(0f, size.height - 26.dp.toPx()),
                    strokeWidth = 3.dp.toPx()
                )
            }
    ) {
        hijos.forEach { hijo ->
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .width(14.dp)
                        .height(3.dp)
                        .background(colorLinea)
                )
                NodoOrg(
                    titulo = hijo.first,
                    detalle = hijo.second,
                    fondo = fondoHijos,
                    borde = bordeHijos
                )
            }
        }
    }
}

@Composable
private fun ConectorVertical() {
    Box(
        modifier = Modifier
            .width(3.dp)
            .height(16.dp)
            .background(PremiumTeal.copy(alpha = 0.55f))
    )
}

@Composable
private fun TituloSeccionOrg(texto: String) {
    Text(
        text = texto,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        color = PremiumTeal,
        letterSpacing = 1.2.sp
    )
    Spacer(modifier = Modifier.height(10.dp))
}

@Composable
private fun ElementoDescripcion(nombre: String, descripcion: String) {
    Text(
        text = nombre,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        color = PremiumNavy
    )
    Spacer(modifier = Modifier.height(3.dp))
    Text(
        text = descripcion,
        fontSize = 13.sp,
        color = PremiumText
    )
    Spacer(modifier = Modifier.height(12.dp))
}

@Composable
fun OrganigramaSistemaFinanciero() {
    val autoridades = listOf(
        "SHCP" to "Política financiera",
        "Banco de México" to "Banco central",
        "CNBV" to "Supervisión bancaria y de valores",
        "CNSF" to "Seguros y fianzas",
        "CONSAR" to "Ahorro para el retiro",
        "CONDUSEF" to "Protección de usuarios",
        "IPAB" to "Protección del ahorro bancario"
    )
    val sectores = listOf(
        "Sector bancario" to "Bancos múltiples y de desarrollo",
        "Sector bursátil" to "Bolsa, casas de bolsa y valores",
        "Sector de seguros y fianzas" to "Aseguradoras y afianzadoras",
        "Sector de ahorro para el retiro" to "Afores y Siefores",
        "Sector de ahorro y crédito popular" to "Cooperativas y Sofipos",
        "Organizaciones y actividades auxiliares" to "Casas de cambio, uniones de crédito y más",
        "Sector de tecnología financiera" to "Fintech"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .aeroBackground()
            .padding(start = 18.dp, end = 18.dp, top = 72.dp, bottom = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "ORGANIGRAMA",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = PremiumGold,
            letterSpacing = 1.8.sp
        )
        Spacer(modifier = Modifier.height(7.dp))
        Text(
            text = "Organigrama del sistema financiero",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = PremiumNavy,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Cómo está organizado el Sistema Financiero Mexicano y qué papel tiene cada parte.",
            fontSize = 14.sp,
            color = PremiumMuted,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(18.dp))

        // ---------- 1. Organigrama general ----------
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = PremiumSurface),
            border = BorderStroke(1.dp, PremiumBorder.copy(alpha = 0.8f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                NodoOrg(
                    titulo = "Sistema Financiero Mexicano",
                    detalle = "SFM",
                    fondo = PremiumNavy,
                    borde = PremiumNavy,
                    colorTitulo = Color.White,
                    colorDetalle = Color.White.copy(alpha = 0.9f)
                )
                ConectorVertical()
                Column(modifier = Modifier.fillMaxWidth()) {
                    RamaOrg(
                        encabezado = "Autoridades y organismos públicos",
                        hijos = autoridades,
                        fondoHijos = OrgAzulClaro,
                        bordeHijos = OrgAzulBorde
                    )
                }
                Spacer(modifier = Modifier.height(18.dp))
                Column(modifier = Modifier.fillMaxWidth()) {
                    RamaOrg(
                        encabezado = "Instituciones y sectores financieros",
                        hijos = sectores,
                        fondoHijos = OrgVerdeClaro,
                        bordeHijos = OrgVerdeBorde
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ---------- 2. Jerarquía y dependencias ----------
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = PremiumSurface),
            border = BorderStroke(1.dp, PremiumBorder.copy(alpha = 0.8f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                TituloSeccionOrg("JERARQUÍA Y DEPENDENCIAS")
                Text(
                    text = "Las autoridades principales son la SHCP y el Banco de México. Los demás organismos se ubican debajo de la SHCP, y las instituciones financieras trabajan bajo la supervisión de todos ellos.",
                    fontSize = 13.sp,
                    color = PremiumMuted
                )
                Spacer(modifier = Modifier.height(14.dp))

                Column(modifier = Modifier.fillMaxWidth()) {
                    RamaOrg(
                        encabezado = "SHCP",
                        detalleEncabezado = "Cabeza de la política financiera del Gobierno",
                        hijos = listOf(
                            "CNBV" to "Órgano desconcentrado de la SHCP",
                            "CNSF" to "Órgano desconcentrado de la SHCP",
                            "CONSAR" to "Órgano desconcentrado de la SHCP",
                            "CONDUSEF" to "Organismo descentralizado, coordinado con la SHCP",
                            "IPAB" to "Organismo descentralizado, coordinado con la SHCP"
                        ),
                        fondoHijos = OrgAzulClaro,
                        bordeHijos = OrgAzulBorde
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))
                NodoOrg(
                    titulo = "Banco de México",
                    detalle = "Autónomo: no depende de la SHCP ni del Gobierno. Trabaja de forma coordinada con las demás autoridades.",
                    fondo = OrgDorado,
                    borde = OrgDoradoBorde
                )

                Spacer(modifier = Modifier.height(18.dp))
                Text(
                    text = "¿Quién supervisa a cada sector?",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumNavy
                )
                Spacer(modifier = Modifier.height(8.dp))
                Column(modifier = Modifier.fillMaxWidth()) {
                    RamaOrg(
                        encabezado = "Instituciones y sectores",
                        hijos = listOf(
                            "CNBV" to "Banca, bolsa, ahorro y crédito popular, organizaciones auxiliares y fintech",
                            "CNSF" to "Seguros y fianzas",
                            "CONSAR" to "Afores y ahorro para el retiro",
                            "CONDUSEF" to "Atiende a los usuarios de todos los sectores",
                            "IPAB" to "Protege los depósitos del sector bancario"
                        ),
                        fondoHijos = OrgVerdeClaro,
                        bordeHijos = OrgVerdeBorde
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "Las instituciones financieras no forman parte de la SHCP: la mayoría son empresas privadas (la banca de desarrollo es pública) y dependen de las autoridades solo en cuanto a reglas y supervisión.",
                    fontSize = 13.sp,
                    color = PremiumMuted
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ---------- 3. Descripción de cada elemento ----------
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = PremiumSurfaceAlt),
            border = BorderStroke(1.dp, PremiumBorder.copy(alpha = 0.8f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                TituloSeccionOrg("AUTORIDADES Y ORGANISMOS PÚBLICOS")
                ElementoDescripcion(
                    "SHCP (Secretaría de Hacienda y Crédito Público)",
                    "Dependencia del Gobierno federal que define la política financiera y económica, administra los ingresos y el gasto público y coordina a varias de las autoridades del sistema."
                )
                ElementoDescripcion(
                    "Banco de México (Banxico)",
                    "Es el banco central. Es autónomo y su objetivo principal es cuidar que el dinero conserve su valor, es decir, mantener la inflación bajo control. También emite billetes y monedas y opera el SPEI."
                )
                ElementoDescripcion(
                    "CNBV (Comisión Nacional Bancaria y de Valores)",
                    "Supervisa y regula a los bancos, las casas de bolsa, las entidades de ahorro y crédito popular y las empresas fintech, para que sean estables y cumplan las reglas."
                )
                ElementoDescripcion(
                    "CNSF (Comisión Nacional de Seguros y Fianzas)",
                    "Vigila que las aseguradoras y afianzadoras tengan solvencia y cumplan con sus clientes."
                )
                ElementoDescripcion(
                    "CONSAR (Comisión Nacional del Sistema de Ahorro para el Retiro)",
                    "Regula y supervisa a las Afores y a las Siefores, que administran el ahorro para la pensión de los trabajadores."
                )
                ElementoDescripcion(
                    "CONDUSEF (Comisión Nacional para la Protección y Defensa de los Usuarios de Servicios Financieros)",
                    "Orienta a las personas, ayuda a resolver quejas y puede mediar entre los usuarios y las instituciones financieras."
                )
                ElementoDescripcion(
                    "IPAB (Instituto para la Protección al Ahorro Bancario)",
                    "Garantiza los depósitos bancarios hasta un límite por persona y por banco, para proteger el ahorro si una institución tiene problemas."
                )

                Spacer(modifier = Modifier.height(6.dp))
                TituloSeccionOrg("INSTITUCIONES Y SECTORES FINANCIEROS")
                ElementoDescripcion(
                    "Sector bancario",
                    "Bancos que reciben el dinero del público y lo prestan. Incluye la banca múltiple y la banca de desarrollo."
                )
                ElementoDescripcion(
                    "Sector bursátil",
                    "Mercado de valores: la bolsa, las casas de bolsa y las instituciones que permiten comprar y vender acciones y otros títulos."
                )
                ElementoDescripcion(
                    "Sector de seguros y fianzas",
                    "Aseguradoras y afianzadoras, que cubren a las personas y a las empresas ante riesgos y pérdidas."
                )
                ElementoDescripcion(
                    "Sector de ahorro para el retiro",
                    "Afores y Siefores, que administran e invierten las cuentas de retiro de los trabajadores."
                )
                ElementoDescripcion(
                    "Sector de ahorro y crédito popular",
                    "Cooperativas y Sofipos que ofrecen ahorro y préstamos, sobre todo a personas que no usan mucho la banca tradicional."
                )
                ElementoDescripcion(
                    "Organizaciones y actividades auxiliares",
                    "Casas de cambio, uniones de crédito, arrendadoras, empresas de factoraje y otras que apoyan el crédito y el intercambio de divisas."
                )
                ElementoDescripcion(
                    "Sector de tecnología financiera (Fintech)",
                    "Empresas que ofrecen servicios financieros por medios digitales, como pagos electrónicos y financiamiento colectivo."
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))
    }
}


private fun numero(texto: String): Double {
    return texto.replace(",", "").trim().toDoubleOrNull() ?: 0.0
}

private fun porcentaje(cuenta: Double, base: Double): String {
    if (base == 0.0) return "--"
    return String.format(java.util.Locale.US, "%.2f%%", (cuenta / base) * 100.0)
}

private fun dinero(valor: Double): String {
    return String.format(java.util.Locale.US, "%,.2f", valor)
}

@Composable
private fun CampoNumero(
    etiqueta: String,
    valor: String,
    alCambiar: (String) -> Unit
) {
    OutlinedTextField(
        value = valor,
        onValueChange = { texto ->
            if (texto.all { it.isDigit() || it == '.' || it == ',' }) {
                alCambiar(texto)
            }
        },
        label = { Text(etiqueta) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        colors = androidx.compose.material3.OutlinedTextFieldDefaults.colors(
            focusedBorderColor = PremiumTeal,
            unfocusedBorderColor = PremiumBorder,
            focusedLabelColor = PremiumTeal,
            unfocusedLabelColor = PremiumMuted,
            focusedTextColor = Color.Black,
            unfocusedTextColor = Color.Black,
            disabledTextColor = Color.Black,
            cursorColor = Color.Black,
            focusedContainerColor = PremiumSurface,
            unfocusedContainerColor = PremiumSurface
        )
    )
    Spacer(modifier = Modifier.height(10.dp))
}

@Composable
private fun ResultadoPorcentaje(
    nombre: String,
    importe: Double,
    base: Double
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(PremiumSurfaceAlt, RoundedCornerShape(10.dp))
            .padding(horizontal = 12.dp, vertical = 9.dp),
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = nombre,
            modifier = Modifier.weight(1f),
            fontSize = 14.sp,
            color = PremiumText
        )
        Text(
            text = "$${dinero(importe)}  |  ${porcentaje(importe, base)}",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            textAlign = TextAlign.End
        )
    }
    Spacer(modifier = Modifier.height(5.dp))
}

@Composable
private fun CalculadoraEstadoResultados() {

    var ventas by remember { mutableStateOf("3074") }
    var costoVentas by remember { mutableStateOf("2088") }
    var gastosVenta by remember { mutableStateOf("100") }
    var gastosAdministracion by remember { mutableStateOf("194") }
    var gastosArrendamiento by remember { mutableStateOf("35") }
    var gastosDepreciacion by remember { mutableStateOf("239") }
    var gastosIntereses by remember { mutableStateOf("93") }
    var impuestos by remember { mutableStateOf("94") }

    val limpiar = {
        ventas = ""
        costoVentas = ""
        gastosVenta = ""
        gastosAdministracion = ""
        gastosArrendamiento = ""
        gastosDepreciacion = ""
        gastosIntereses = ""
        impuestos = ""
    }

    val ventasN = numero(ventas)
    val costoN = numero(costoVentas)
    val ventaGastoN = numero(gastosVenta)
    val adminN = numero(gastosAdministracion)
    val arrendamientoN = numero(gastosArrendamiento)
    val depreciacionN = numero(gastosDepreciacion)
    val interesesN = numero(gastosIntereses)
    val impuestosN = numero(impuestos)

    val utilidadBruta = ventasN - costoN
    val totalGastosOperativos = ventaGastoN + adminN + arrendamientoN + depreciacionN
    val utilidadOperativa = utilidadBruta - totalGastosOperativos
    val utilidadAntesImpuestos = utilidadOperativa - interesesN
    val utilidadNeta = utilidadAntesImpuestos - impuestosN

    Text(
        text = "ESTADO DE RESULTADOS",
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        color = PremiumNavy,
        textAlign = TextAlign.Center
    )

    Spacer(modifier = Modifier.height(8.dp))

    Text(
        text = "La base de los porcientos integrales es: Ingresos por ventas = 100%",
        fontSize = 14.sp,
        color = PremiumMuted,
        textAlign = TextAlign.Center
    )

    Spacer(modifier = Modifier.height(18.dp))

    CampoNumero("Ingresos por ventas", ventas) { ventas = it }
    CampoNumero("Costo de bienes vendidos", costoVentas) { costoVentas = it }
    CampoNumero("Gastos de venta", gastosVenta) { gastosVenta = it }
    CampoNumero("Gastos de administración", gastosAdministracion) { gastosAdministracion = it }
    CampoNumero("Gastos de arrendamiento", gastosArrendamiento) { gastosArrendamiento = it }
    CampoNumero("Gastos por depreciación", gastosDepreciacion) { gastosDepreciacion = it }
    CampoNumero("Gastos por intereses (financieros)", gastosIntereses) { gastosIntereses = it }
    CampoNumero("Impuestos", impuestos) { impuestos = it }

    Button(
        onClick = limpiar,
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF455A64)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text("CLEAN", fontWeight = FontWeight.Bold, color = Color.White)
    }

    Spacer(modifier = Modifier.height(25.dp))

    Text(
        text = "RESULTADOS",
        fontSize = 21.sp,
        fontWeight = FontWeight.Bold,
        color = PremiumTeal
    )

    Spacer(modifier = Modifier.height(10.dp))

    ResultadoPorcentaje("Ingresos por ventas", ventasN, ventasN)
    ResultadoPorcentaje("Costo de bienes vendidos", costoN, ventasN)
    ResultadoPorcentaje("Utilidad bruta", utilidadBruta, ventasN)
    ResultadoPorcentaje("Gastos de venta", ventaGastoN, ventasN)
    ResultadoPorcentaje("Gastos de administración", adminN, ventasN)
    ResultadoPorcentaje("Gastos de arrendamiento", arrendamientoN, ventasN)
    ResultadoPorcentaje("Gastos por depreciación", depreciacionN, ventasN)
    ResultadoPorcentaje("Total de gastos operativos", totalGastosOperativos, ventasN)
    ResultadoPorcentaje("Utilidad operativa", utilidadOperativa, ventasN)
    ResultadoPorcentaje("Gastos por intereses", interesesN, ventasN)
    ResultadoPorcentaje("U.A.I. (utilidad antes de impuestos)", utilidadAntesImpuestos, ventasN)
    ResultadoPorcentaje("Impuestos", impuestosN, ventasN)
    ResultadoPorcentaje("Utilidad neta", utilidadNeta, ventasN)

    Spacer(modifier = Modifier.height(20.dp))

    Text(
        text = "Ejemplo inicial: los valores corresponden a la imagen proporcionada. Usa CLEAN para introducir tus propios datos.",
        fontSize = 13.sp,
        color = PremiumMuted,
        textAlign = TextAlign.Center
    )
}

@Composable
private fun CalculadoraBalanceGeneral() {

    // ACTIVOS CORRIENTES
    var efectivo by remember { mutableStateOf("363") }
    var valoresNegociables by remember { mutableStateOf("68") }
    var cuentasCobrar by remember { mutableStateOf("503") }
    var inventarios by remember { mutableStateOf("289") }

    // ACTIVO FIJO
    var terrenoEdificios by remember { mutableStateOf("2072") }
    var maquinariaEquipo by remember { mutableStateOf("1866") }
    var mobiliario by remember { mutableStateOf("358") }
    var vehiculos by remember { mutableStateOf("275") }
    var otros by remember { mutableStateOf("98") }
    var depreciacion by remember { mutableStateOf("2295") }

    // PASIVO CORRIENTE
    var cuentasPagar by remember { mutableStateOf("382") }
    var documentosPagar by remember { mutableStateOf("79") }
    var deudasAcumuladas by remember { mutableStateOf("159") }
    var deudaLargoPlazo by remember { mutableStateOf("1023") }

    // CAPITAL / PATRIMONIO
    var accionesPreferentes by remember { mutableStateOf("200") }
    var accionesComunes by remember { mutableStateOf("191") }
    var capitalPagado by remember { mutableStateOf("428") }
    var gananciasRetenidas by remember { mutableStateOf("1135") }

    val limpiar = {
        efectivo = ""
        valoresNegociables = ""
        cuentasCobrar = ""
        inventarios = ""
        terrenoEdificios = ""
        maquinariaEquipo = ""
        mobiliario = ""
        vehiculos = ""
        otros = ""
        depreciacion = ""
        cuentasPagar = ""
        documentosPagar = ""
        deudasAcumuladas = ""
        deudaLargoPlazo = ""
        accionesPreferentes = ""
        accionesComunes = ""
        capitalPagado = ""
        gananciasRetenidas = ""
    }

    val efectivoN = numero(efectivo)
    val valoresN = numero(valoresNegociables)
    val cuentasN = numero(cuentasCobrar)
    val inventariosN = numero(inventarios)

    val terrenoN = numero(terrenoEdificios)
    val maquinariaN = numero(maquinariaEquipo)
    val mobiliarioN = numero(mobiliario)
    val vehiculosN = numero(vehiculos)
    val otrosN = numero(otros)
    val depreciacionN = numero(depreciacion)

    val cuentasPagarN = numero(cuentasPagar)
    val documentosPagarN = numero(documentosPagar)
    val deudasAcumuladasN = numero(deudasAcumuladas)
    val deudaLargoPlazoN = numero(deudaLargoPlazo)

    val preferentesN = numero(accionesPreferentes)
    val comunesN = numero(accionesComunes)
    val capitalPagadoN = numero(capitalPagado)
    val gananciasN = numero(gananciasRetenidas)

    // TOTALES DEL BALANCE, siguiendo exactamente la estructura de la imagen.
    val totalActivosCorrientes = efectivoN + valoresN + cuentasN + inventariosN
    val totalActivoFijo = terrenoN + maquinariaN + mobiliarioN + vehiculosN + otrosN
    val activoFijoNeto = totalActivoFijo - depreciacionN
    val totalActivo = totalActivosCorrientes + activoFijoNeto

    val totalPasivoCorriente = cuentasPagarN + documentosPagarN + deudasAcumuladasN
    val totalPasivo = totalPasivoCorriente + deudaLargoPlazoN

    val totalPatrimonio = preferentesN + comunesN + capitalPagadoN + gananciasN
    val totalPasivoCapital = totalPasivo + totalPatrimonio

    Text(
        text = "BALANCE GENERAL",
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        color = PremiumNavy,
        textAlign = TextAlign.Center
    )

    Spacer(modifier = Modifier.height(8.dp))

    Text(
        text = "La base de los porcientos integrales es: Total activo = 100%",
        fontSize = 14.sp,
        color = PremiumMuted,
        textAlign = TextAlign.Center
    )

    Spacer(modifier = Modifier.height(18.dp))

    Text(
        text = "ACTIVO",
        fontSize = 19.sp,
        fontWeight = FontWeight.Bold,
        color = PremiumTeal
    )

    Spacer(modifier = Modifier.height(10.dp))

    Text(
        text = "Activos corrientes",
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        color = PremiumNavy,
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(6.dp))

    CampoNumero("Efectivo", efectivo) { efectivo = it }
    CampoNumero("Valores negociables", valoresNegociables) { valoresNegociables = it }
    CampoNumero("Cuentas por cobrar", cuentasCobrar) { cuentasCobrar = it }
    CampoNumero("Inventarios", inventarios) { inventarios = it }

    Spacer(modifier = Modifier.height(4.dp))

    Text(
        text = "Activo fijo",
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        color = PremiumNavy,
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(6.dp))

    CampoNumero("Terreno y edificios", terrenoEdificios) { terrenoEdificios = it }
    CampoNumero("Maquinaria y equipo", maquinariaEquipo) { maquinariaEquipo = it }
    CampoNumero("Mobiliario", mobiliario) { mobiliario = it }
    CampoNumero("Vehículos", vehiculos) { vehiculos = it }
    CampoNumero("Otros", otros) { otros = it }
    CampoNumero("Depreciación acumulada", depreciacion) { depreciacion = it }

    Spacer(modifier = Modifier.height(8.dp))

    Text(
        text = "PASIVO Y CAPITAL",
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        color = PremiumNavy,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(10.dp))

    Text(
        text = "Pasivo corriente",
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        color = PremiumNavy,
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(6.dp))

    CampoNumero("Cuentas por pagar", cuentasPagar) { cuentasPagar = it }
    CampoNumero("Documentos por pagar", documentosPagar) { documentosPagar = it }
    CampoNumero("Deudas acumuladas", deudasAcumuladas) { deudasAcumuladas = it }

    Spacer(modifier = Modifier.height(4.dp))

    CampoNumero("Deuda a largo plazo", deudaLargoPlazo) { deudaLargoPlazo = it }

    Spacer(modifier = Modifier.height(8.dp))

    Text(
        text = "Capital (Patrimonio)",
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        color = PremiumNavy,
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(6.dp))

    CampoNumero("Acciones preferentes", accionesPreferentes) { accionesPreferentes = it }
    CampoNumero("Acciones comunes", accionesComunes) { accionesComunes = it }
    CampoNumero("Capital pagado", capitalPagado) { capitalPagado = it }
    CampoNumero("Ganancias retenidas", gananciasRetenidas) { gananciasRetenidas = it }

    Button(
        onClick = limpiar,
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF455A64)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text("CLEAN", fontWeight = FontWeight.Bold, color = Color.White)
    }

    Spacer(modifier = Modifier.height(25.dp))

    Text(
        text = "RESULTADOS",
        fontSize = 21.sp,
        fontWeight = FontWeight.Bold,
        color = PremiumTeal
    )

    Spacer(modifier = Modifier.height(10.dp))

    // ACTIVOS — mismo orden y nombres de la hoja de referencia.
    ResultadoPorcentaje("Efectivo", efectivoN, totalActivo)
    ResultadoPorcentaje("Valores negociables", valoresN, totalActivo)
    ResultadoPorcentaje("Cuentas por cobrar", cuentasN, totalActivo)
    ResultadoPorcentaje("Inventarios", inventariosN, totalActivo)
    ResultadoPorcentaje("TOTAL ACTIVOS CORRIENTES", totalActivosCorrientes, totalActivo)
    ResultadoPorcentaje("Terreno y edificios", terrenoN, totalActivo)
    ResultadoPorcentaje("Maquinaria y equipo", maquinariaN, totalActivo)
    ResultadoPorcentaje("Mobiliario", mobiliarioN, totalActivo)
    ResultadoPorcentaje("Vehículos", vehiculosN, totalActivo)
    ResultadoPorcentaje("Otros", otrosN, totalActivo)
    ResultadoPorcentaje("TOTAL ACTIVO FIJO", totalActivoFijo, totalActivo)
    ResultadoPorcentaje("Depreciación acumulada", depreciacionN, totalActivo)
    ResultadoPorcentaje("ACTIVO FIJO NETO", activoFijoNeto, totalActivo)
    ResultadoPorcentaje("TOTAL ACTIVO", totalActivo, totalActivo)

    Spacer(modifier = Modifier.height(18.dp))

    Text(
        text = "PASIVO Y CAPITAL",
        fontSize = 19.sp,
        fontWeight = FontWeight.Bold,
        color = PremiumTeal
    )

    Spacer(modifier = Modifier.height(8.dp))

    ResultadoPorcentaje("Cuentas por pagar", cuentasPagarN, totalActivo)
    ResultadoPorcentaje("Documentos por pagar", documentosPagarN, totalActivo)
    ResultadoPorcentaje("Deudas acumuladas", deudasAcumuladasN, totalActivo)
    ResultadoPorcentaje("TOTAL PASIVO CORRIENTE", totalPasivoCorriente, totalActivo)
    ResultadoPorcentaje("Deuda a largo plazo", deudaLargoPlazoN, totalActivo)
    ResultadoPorcentaje("TOTAL PASIVO", totalPasivo, totalActivo)

    Spacer(modifier = Modifier.height(8.dp))

    ResultadoPorcentaje("Acciones preferentes", preferentesN, totalActivo)
    ResultadoPorcentaje("Acciones comunes", comunesN, totalActivo)
    ResultadoPorcentaje("Capital pagado", capitalPagadoN, totalActivo)
    ResultadoPorcentaje("Ganancias retenidas", gananciasN, totalActivo)
    ResultadoPorcentaje("TOTAL PATRIMONIO", totalPatrimonio, totalActivo)
    ResultadoPorcentaje("TOTAL PASIVO MÁS CAPITAL", totalPasivoCapital, totalActivo)

    Spacer(modifier = Modifier.height(20.dp))

    Text(
        text = "El ejemplo reproduce los valores de la imagen. Los totales se calculan automáticamente y CLEAN borra todos los campos.",
        fontSize = 13.sp,
        color = PremiumMuted,
        textAlign = TextAlign.Center
    )
}

@Composable
private fun GraficoPrueba() {

    var costoFijo by remember { mutableStateOf("2500") }
    var costoVariableUnidad by remember { mutableStateOf("5") }
    var ingresoUnidad by remember { mutableStateOf("10") }
    var multiploSeleccionado by remember { mutableStateOf(100) }
    var menuMultiploAbierto by remember { mutableStateOf(false) }
    var mostrarPuntoEquilibrio by remember { mutableStateOf(false) }

    val costoFijoN = numero(costoFijo)
    val costoVariableUnidadN = numero(costoVariableUnidad)
    val ingresoUnidadN = numero(ingresoUnidad)

    val margenContribucion = ingresoUnidadN - costoVariableUnidadN
    val puntoEquilibrioUnidades = if (margenContribucion > 0.0) {
        costoFijoN / margenContribucion
    } else {
        0.0
    }
    val ingresosEquilibrio = puntoEquilibrioUnidades * ingresoUnidadN

    // Genera los múltiplos seleccionados desde 0 hasta 1000 unidades.
    val unidades = (0..1000 step multiploSeleccionado).toList()

    val limpiar = {
        costoFijo = "2500"
        costoVariableUnidad = "5"
        ingresoUnidad = "10"
        multiploSeleccionado = 100
        menuMultiploAbierto = false
        mostrarPuntoEquilibrio = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .aeroBackground()
            .verticalScroll(rememberScrollState())
            .padding(start = 14.dp, end = 14.dp, top = 70.dp, bottom = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "GRÁFICO PRUEBA",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = PremiumNavy,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Costos, ingresos y punto de equilibrio",
            fontSize = 14.sp,
            color = PremiumMuted,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = PremiumSurface),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.95f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 9.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "Parámetros modificables",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumNavy
                )

                Spacer(modifier = Modifier.height(10.dp))

                CampoNumero("Costo fijo", costoFijo) { costoFijo = it }
                CampoNumero("Costo variable por unidad", costoVariableUnidad) { costoVariableUnidad = it }
                CampoNumero("Ingreso por unidad", ingresoUnidad) { ingresoUnidad = it }

                Text(
                    text = "Múltiplos para las unidades",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = PremiumText
                )

                Spacer(modifier = Modifier.height(6.dp))

                Box {
                    Button(
                        onClick = { menuMultiploAbierto = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFBDEFF5),
                            contentColor = PremiumNavy
                        ),
                        shape = RoundedCornerShape(12.dp),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp, pressedElevation = 2.dp)
                    ) {
                        Text(
                            text = "Cada $multiploSeleccionado unidades  ▼",
                            fontWeight = FontWeight.Bold
                        )
                    }

                    DropdownMenu(
                        expanded = menuMultiploAbierto,
                        onDismissRequest = { menuMultiploAbierto = false },
                        modifier = Modifier.background(Color(0xFFFFFFFF)),
                        shape = RoundedCornerShape(12.dp),
                        tonalElevation = 8.dp
                    ) {
                        listOf(20, 25, 50, 100).forEach { opcion ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = "Cada $opcion unidades",
                                        color = Color(0xFF172B24),
                                        fontWeight = FontWeight.Medium
                                    )
                                },
                                onClick = {
                                    multiploSeleccionado = opcion
                                    menuMultiploAbierto = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = { mostrarPuntoEquilibrio = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF009FB3)),
                    shape = RoundedCornerShape(12.dp),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp, pressedElevation = 2.dp)
                ) {
                    Text(
                        "CALCULAR PUNTO DE EQUILIBRIO",
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                if (mostrarPuntoEquilibrio) {
                    Spacer(modifier = Modifier.height(14.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = PremiumSurfaceAlt)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = "PUNTO DE EQUILIBRIO",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = PremiumNavy
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            if (margenContribucion > 0.0) {
                                Text(
                                    text = "Unidades en equilibrio: ${String.format(java.util.Locale.US, "%.2f", puntoEquilibrioUnidades)}",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black
                                )
                                Text(
                                    text = "Ingresos en equilibrio: $${dinero(ingresosEquilibrio)}",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black
                                )
                            } else {
                                Text(
                                    text = "No se puede calcular: el ingreso por unidad debe ser mayor que el costo variable por unidad.",
                                    fontSize = 14.sp,
                                    color = Color.Black
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = limpiar,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF455A64)),
                    shape = RoundedCornerShape(12.dp),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp, pressedElevation = 2.dp)
                ) {
                    Text("CLEAN", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "TABLA",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            color = PremiumTeal
        )

        Spacer(modifier = Modifier.height(9.dp))

        GraficoPruebaTabla(
            unidades = unidades,
            costoFijo = costoFijoN,
            costoVariableUnidad = costoVariableUnidadN,
            ingresoUnidad = ingresoUnidadN
        )

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = "GRÁFICA",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            color = PremiumTeal
        )

        Spacer(modifier = Modifier.height(8.dp))

        GraficoPruebaCanvas(
            unidades = unidades,
            costoFijo = costoFijoN,
            costoVariableUnidad = costoVariableUnidadN,
            ingresoUnidad = ingresoUnidadN,
            puntoEquilibrio = puntoEquilibrioUnidades,
            mostrarPuntoEquilibrio = mostrarPuntoEquilibrio
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "La tabla, la gráfica y el punto de equilibrio se actualizan al modificar los parámetros.",
            fontSize = 13.sp,
            color = PremiumMuted,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun GraficoPruebaTabla(
    unidades: List<Int>,
    costoFijo: Double,
    costoVariableUnidad: Double,
    ingresoUnidad: Double
) {
    val encabezados = listOf("Unidades", "Costo\nfijo", "Costo\nvariable", "Costo\ntotal", "Ingreso", "Utilidad /\nPérdida")

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(PremiumSurface, RoundedCornerShape(12.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(listOf(Color(0xFF087F9B), Color(0xFF07516B))), RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                .padding(vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            encabezados.forEachIndexed { index, titulo ->
                Text(
                    text = titulo,
                    modifier = Modifier.weight(1f),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    lineHeight = 11.sp
                )
            }
        }

        unidades.forEachIndexed { index, unidad ->
            val costoVariable = unidad * costoVariableUnidad
            val costoTotal = costoFijo + costoVariable
            val ingreso = unidad * ingresoUnidad
            val pe = ingreso - costoTotal

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(if (index % 2 == 0) PremiumSurfaceAlt else PremiumSurface)
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                GraficoCelda(unidad.toString(), FontWeight.Bold)
                GraficoCelda(dinero(costoFijo))
                GraficoCelda(dinero(costoVariable))
                GraficoCelda(dinero(costoTotal))
                GraficoCelda(dinero(ingreso))
                GraficoCelda(
                    texto = dinero(pe),
                    color = Color.Black
                )
            }
        }
    }
}

@Composable
private fun RowScope.GraficoCelda(
    texto: String,
    peso: FontWeight = FontWeight.Normal,
    color: Color = Color.Black
) {
    Text(
        text = texto,
        modifier = Modifier.weight(1f),
        fontSize = 10.sp,
        fontWeight = peso,
        color = color,
        textAlign = TextAlign.Center,
        maxLines = 1
    )
}

@Composable
private fun GraficoPruebaCanvas(
    unidades: List<Int>,
    costoFijo: Double,
    costoVariableUnidad: Double,
    ingresoUnidad: Double,
    puntoEquilibrio: Double,
    mostrarPuntoEquilibrio: Boolean
) {
    val valorMaximo = unidades.maxOf { maxOf(costoFijo + it * costoVariableUnidad, it * ingresoUnidad) }
    // Un pequeño margen superior aprovecha mejor el área de la gráfica.
    val maxY = maxOf(1.0, valorMaximo * 1.10)

    val gridColor = Color(0xFFDDE3E7)
    val axisColor = Color(0xFF7B8790)
    val fixedCostColor = Color(0xFF7A4E9B)
    val costColor = Color(0xFF2F5D8C)
    val incomeColor = Color(0xFFB66A2C)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(330.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = PremiumSurface),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.95f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 9.dp)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                val left = 48f
                val right = size.width - 12f
                val top = 14f
                val bottom = size.height - 34f
                val chartWidth = right - left
                val chartHeight = bottom - top

                fun x(unidad: Double): Float = left + ((unidad / 1000.0) * chartWidth).toFloat()
                fun y(valor: Double): Float = bottom - ((valor / maxY) * chartHeight).toFloat()

                for (i in 0..5) {
                    val value = maxY * i / 5.0
                    val yy = y(value)
                    drawLine(
                        color = gridColor,
                        start = Offset(left, yy),
                        end = Offset(right, yy),
                        strokeWidth = 1f
                    )
                    drawContext.canvas.nativeCanvas.drawText(
                        String.format(java.util.Locale.US, "%.0f", value),
                        2f,
                        yy + 4f,
                        android.graphics.Paint().apply {
                            color = android.graphics.Color.DKGRAY
                            textSize = 24f
                        }
                    )
                }

                for (unidad in unidades) {
                    val xx = x(unidad.toDouble())
                    drawLine(
                        color = gridColor,
                        start = Offset(xx, top),
                        end = Offset(xx, bottom),
                        strokeWidth = 0.7f
                    )
                    drawContext.canvas.nativeCanvas.drawText(
                        unidad.toString(),
                        xx - 12f,
                        size.height - 8f,
                        android.graphics.Paint().apply {
                            color = android.graphics.Color.DKGRAY
                            textSize = 22f
                        }
                    )
                }

                drawLine(
                    color = axisColor,
                    start = Offset(left, bottom),
                    end = Offset(right, bottom),
                    strokeWidth = 2f
                )
                drawLine(
                    color = axisColor,
                    start = Offset(left, top),
                    end = Offset(left, bottom),
                    strokeWidth = 2f
                )

                for (i in 0 until unidades.lastIndex) {
                    val u1 = unidades[i].toDouble()
                    val u2 = unidades[i + 1].toDouble()

                    drawLine(
                        color = costColor,
                        start = Offset(x(u1), y(costoFijo + u1 * costoVariableUnidad)),
                        end = Offset(x(u2), y(costoFijo + u2 * costoVariableUnidad)),
                        strokeWidth = 5f
                    )

                    drawLine(
                        color = incomeColor,
                        start = Offset(x(u1), y(u1 * ingresoUnidad)),
                        end = Offset(x(u2), y(u2 * ingresoUnidad)),
                        strokeWidth = 5f
                    )
                }

                // Costo fijo: línea horizontal segmentada para distinguirla del costo total.
                val fixedY = y(costoFijo)
                var dashStart = 0.0
                while (dashStart < 1000.0) {
                    val dashEnd = minOf(dashStart + 35.0, 1000.0)
                    drawLine(
                        color = fixedCostColor,
                        start = Offset(x(dashStart), fixedY),
                        end = Offset(x(dashEnd), fixedY),
                        strokeWidth = 6f
                    )
                    dashStart += 55.0
                }

                // Marcador destacado y etiqueta del punto de equilibrio.
                if (mostrarPuntoEquilibrio && puntoEquilibrio in 0.0..1000.0 && ingresoUnidad > 0.0 && costoVariableUnidad < ingresoUnidad) {
                    val peX = x(puntoEquilibrio)
                    val peY = y(puntoEquilibrio * ingresoUnidad)

                    drawLine(
                        color = PremiumGold,
                        start = Offset(peX, top),
                        end = Offset(peX, bottom),
                        strokeWidth = 3f
                    )
                    drawCircle(
                        color = Color.White,
                        radius = 13f,
                        center = Offset(peX, peY)
                    )
                    drawCircle(
                        color = PremiumGold,
                        radius = 9f,
                        center = Offset(peX, peY)
                    )
                    drawContext.canvas.nativeCanvas.drawText(
                        "PE: ${String.format(java.util.Locale.US, "%.1f", puntoEquilibrio)} u.",
                        (peX + 12f).coerceAtMost(right - 120f),
                        (peY - 14f).coerceAtLeast(top + 18f),
                        android.graphics.Paint().apply {
                            color = android.graphics.Color.rgb(150, 105, 25)
                            textSize = 27f
                            isFakeBoldText = true
                        }
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Canvas(modifier = Modifier.width(24.dp).height(4.dp)) {
                    drawLine(
                        color = fixedCostColor,
                        start = Offset(0f, size.height / 2),
                        end = Offset(size.width, size.height / 2),
                        strokeWidth = 4f
                    )
                }
                Text(
                    text = "Costo fijo",
                    fontSize = 11.sp,
                    color = PremiumText,
                    modifier = Modifier.padding(start = 4.dp, end = 10.dp)
                )

                Canvas(modifier = Modifier.width(24.dp).height(4.dp)) {
                    drawLine(
                        color = costColor,
                        start = Offset(0f, size.height / 2),
                        end = Offset(size.width, size.height / 2),
                        strokeWidth = 4f
                    )
                }
                Text(
                    text = "Costo total",
                    fontSize = 11.sp,
                    color = PremiumText,
                    modifier = Modifier.padding(start = 4.dp, end = 10.dp)
                )

                Canvas(modifier = Modifier.width(24.dp).height(4.dp)) {
                    drawLine(
                        color = incomeColor,
                        start = Offset(0f, size.height / 2),
                        end = Offset(size.width, size.height / 2),
                        strokeWidth = 4f
                    )
                }
                Text(
                    text = "Ingreso",
                    fontSize = 11.sp,
                    color = PremiumText,
                    modifier = Modifier.padding(start = 4.dp)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Canvas(modifier = Modifier.width(14.dp).height(14.dp)) {
                    drawCircle(
                        color = PremiumGold,
                        radius = 6f,
                        center = Offset(size.width / 2, size.height / 2)
                    )
                }
                Text(
                    text = "Punto de equilibrio",
                    fontSize = 11.sp,
                    color = PremiumText,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }
        }
    }
}


@Composable
fun FlechaAtras(
    alAtras: () -> Unit
) {

    Row(
        modifier = Modifier.fillMaxWidth()
    ) {

        Text(
            text = "←",

            fontSize = 35.sp,

            color = PremiumTeal,

            modifier = Modifier.clickable {
                alAtras()
            }
        )
    }
}



@Composable
fun BotonSiguiente(
    alSiguiente: () -> Unit
) {

    Button(

        onClick = {
            alSiguiente()
        },

        modifier = Modifier
            .fillMaxWidth()
            .height(55.dp),

        colors = ButtonDefaults.buttonColors(
            containerColor = PremiumTeal
        ),
        shape = RoundedCornerShape(12.dp)

    ) {

        Text(
            text = "SIGUIENTE",

            fontSize = 17.sp,

            fontWeight = FontWeight.Bold,

            color = Color.White
        )
    }
}


@Composable
fun Portada(
    alComenzar: () -> Unit
) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .aeroBackground()
            .padding(
                start = 30.dp,
                end = 30.dp,
                top = 50.dp,
                bottom = 35.dp
            ),

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Text(
            text = "INGENIERÍA EN\nDESARROLLO DE APLICACIONES",

            fontSize = 26.sp,

            fontWeight = FontWeight.Bold,

            color = PremiumNavy,

            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.height(45.dp)
        )

        Text(
            text = "◆",

            fontSize = 28.sp,

            color = PremiumTeal
        )

        Spacer(
            modifier = Modifier.height(35.dp)
        )

        Text(
            text = "FINANZAS EN LAS\nORGANIZACIONES",

            fontSize = 25.sp,

            fontWeight = FontWeight.Bold,

            color = PremiumTeal,

            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        Text(
            text = "Fundamentos de finanzas",

            fontSize = 18.sp,

            color = PremiumMuted,

            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.weight(1f)
        )

        Button(

            onClick = {
                alComenzar()
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = PremiumTeal
            )

        ) {

            Text(
                text = "COMENZAR",

                fontSize = 17.sp,

                fontWeight = FontWeight.Bold,

                color = Color.White
            )
        }
    }
}



@Composable
fun PaginaDos(
    alAtras: () -> Unit,
    alSiguiente: () -> Unit
) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .aeroBackground()
            .verticalScroll(rememberScrollState())
            .padding(25.dp),

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        FlechaAtras(alAtras)

        Text(
            text = "¿Qué son las finanzas?",

            fontSize = 26.sp,

            fontWeight = FontWeight.Bold,

            color = PremiumTeal,

            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        Text(
            text = "Las finanzas son una de las ramas de la economía que estudia a los individuos, es decir, personas, empresas y al propio Estado, sobre temas relacionados con el dinero, su obtención, gestión y administración de recursos. Esta rama es una herramienta esencial para la supervivencia y el éxito en varios ámbitos, como la planificación e inversión de recursos y su impacto, ya sea personal o gubernamental.",

            fontSize = 16.sp,

            color = PremiumText,

            textAlign = TextAlign.Justify
        )

        Spacer(
            modifier = Modifier.height(30.dp)
        )

        BotonSiguiente(alSiguiente)
    }
}



@Composable
fun PaginaTres(
    alAtras: () -> Unit,
    alSiguiente: () -> Unit
) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .aeroBackground()
            .verticalScroll(rememberScrollState())
            .padding(25.dp),

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        FlechaAtras(alAtras)

        Text(
            text = "La relación de las finanzas con otras disciplinas",

            fontSize = 23.sp,

            fontWeight = FontWeight.Bold,

            color = PremiumTeal,

            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(
            text = "La disciplina financiera tiene relación con otras ciencias y con diferentes teorías económicas y administrativas. Economía y finanzas tienen mucho en común; las finanzas pueden considerarse una rama de la economía, pero también de la administración. De hecho, existen conceptos como la administración financiera, las finanzas públicas o la economía de la empresa.",

            fontSize = 16.sp,

            color = PremiumText,

            textAlign = TextAlign.Justify
        )

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        Text(
            text = "¿Dónde se aplica?",

            fontSize = 22.sp,

            fontWeight = FontWeight.Bold,

            color = PremiumNavy
        )

        Spacer(
            modifier = Modifier.height(15.dp)
        )

        Text(
            text =
                "Economía: administración de recursos escasos frente a necesidades ilimitadas.\n\n" +
                        "Contabilidad: registro y presentación de las operaciones económicas.\n\n" +
                        "Administración: gestión y optimización de recursos y activos.\n\n" +
                        "Matemáticas: cálculo de tasas, rentabilidad y valor del dinero en el tiempo.\n\n" +
                        "Derecho: marco de leyes y normas para las decisiones financieras.",

            fontSize = 16.sp,

            color = PremiumText
        )

        Spacer(
            modifier = Modifier.height(30.dp)
        )

        BotonSiguiente(alSiguiente)
    }
}




@Composable
fun PaginaCuatro(
    alAtras: () -> Unit,
    alSiguiente: () -> Unit
) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .aeroBackground()
            .verticalScroll(rememberScrollState())
            .padding(25.dp),

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        FlechaAtras(alAtras)

        Text(
            text = "Finanzas dentro del desarrollo de aplicaciones",

            fontSize = 24.sp,

            fontWeight = FontWeight.Bold,

            color = PremiumTeal,

            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        // IMAGEN 1
        Image(
            painter = painterResource(
                id = R.drawable.finanzas_1
            ),

            contentDescription = "Finanzas y desarrollo de aplicaciones",

            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),

            contentScale = ContentScale.Crop
        )

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        Text(
            text = "El desarrollo de aplicaciones se ha visto bastante relacionado con las finanzas debido a la digitalización de los servicios financieros.\n\nEsta relación dio lugar al concepto de FinTech (Financial Technology o tecnología financiera), que se refiere al uso de tecnología para ofrecer, mejorar o automatizar servicios financieros.",

            fontSize = 16.sp,

            color = PremiumText,

            textAlign = TextAlign.Justify
        )

        Spacer(
            modifier = Modifier.height(30.dp)
        )

        BotonSiguiente(alSiguiente)
    }
}



@Composable
fun PaginaCinco(
    alAtras: () -> Unit,
    alSiguiente: () -> Unit
) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .aeroBackground()
            .verticalScroll(rememberScrollState())
            .padding(25.dp),

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        FlechaAtras(alAtras)

        Text(
            text = "Función financiera",

            fontSize = 26.sp,

            fontWeight = FontWeight.Bold,

            color = PremiumTeal
        )

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        Text(
            text = "De acuerdo con autores clásicos como Gitman y Zutter (2012) en su obra Principios de Administración Financiera, el objetivo principal ha evolucionado de la acumulación de utilidades hacia una visión más integral:",

            fontSize = 16.sp,

            color = PremiumText,

            textAlign = TextAlign.Justify
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(
            text =
                "• Aumentar el valor de la empresa.\n\n" +
                        "• Mantener la liquidez para cumplir obligaciones.\n\n" +
                        "• Apoyar decisiones sobre inversiones, crecimiento y financiamiento.\n\n" +
                        "• Equilibrar riesgo y rendimiento.\n\n" +
                        "• Planificar ingresos, gastos e inversiones futuras.",

            fontSize = 16.sp,

            color = PremiumText
        )

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        // IMAGEN 2
        Image(
            painter = painterResource(
                id = R.drawable.finanzas_2
            ),

            contentDescription = "Función financiera",

            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),

            contentScale = ContentScale.Crop
        )

        Spacer(
            modifier = Modifier.height(30.dp)
        )

        BotonSiguiente(alSiguiente)
    }
}



@Composable
fun PaginaSeis(
    alAtras: () -> Unit,
    alSiguiente: () -> Unit
) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .aeroBackground()
            .verticalScroll(rememberScrollState())
            .padding(25.dp),

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        FlechaAtras(alAtras)

        Text(
            text = "Ética en las finanzas",

            fontSize = 26.sp,

            fontWeight = FontWeight.Bold,

            color = PremiumTeal
        )

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        // IMAGEN 3
        Image(
            painter = painterResource(
                id = R.drawable.finanzas_3
            ),

            contentDescription = "Ética financiera",

            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),

            contentScale = ContentScale.Crop
        )

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        Text(
            text = "Cuando se refiere a ética en las finanzas, hacemos referencia a los principios y estándares morales que guían las prácticas y decisiones en el ámbito empresarial. Por tanto, trata de cuestiones relacionadas con el manejo del dinero, las transacciones, las inversiones, el cumplimiento de las leyes y regulaciones tributarias y la responsabilidad corporativa. No consiste únicamente en seguir escrupulosamente los aspectos legales que toda empresa está obligada a cumplir.",

            fontSize = 16.sp,

            color = PremiumText,

            textAlign = TextAlign.Justify
        )

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        // IMAGEN 4
        Image(
            painter = painterResource(
                id = R.drawable.finanzas_4
            ),

            contentDescription = "Responsabilidad financiera",

            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),

            contentScale = ContentScale.Crop
        )

        Spacer(
            modifier = Modifier.height(30.dp)
        )

        BotonSiguiente(alSiguiente)
    }
}




@Composable
fun PaginaSiete(
    alAtras: () -> Unit,
    alSiguiente: () -> Unit
) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .aeroBackground()
            .verticalScroll(rememberScrollState())
            .padding(25.dp),

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        FlechaAtras(alAtras)

        Text(
            text = "Formas legales de las organizaciones mercantiles en México",

            fontSize = 23.sp,

            fontWeight = FontWeight.Bold,

            color = PremiumTeal,

            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(
            text = "En México, la Ley General de Sociedades Mercantiles (LGSM) reconoce siete formas legales principales para crear una empresa o sociedad con fines de lucro.",

            fontSize = 16.sp,

            color = PremiumText,

            textAlign = TextAlign.Justify
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(
            text =
                "• Sociedad Anónima (S.A.): el capital se divide en acciones y la responsabilidad se limita al pago de las acciones.\n\n" +
                        "• Sociedad de Responsabilidad Limitada (S. de R.L.): el capital se divide en partes sociales y la responsabilidad se limita a las aportaciones.\n\n" +
                        "• Sociedad por Acciones Simplificada (S.A.S.): puede formarse con una sola persona física y sus trámites son en línea.\n\n" +
                        "• Sociedad Cooperativa (S. Coop.): unión de personas con intereses comunes que busca el bienestar de los socios.\n\n" +
                        "• Sociedad en Nombre Colectivo (S.N.C.): los socios responden solidaria, subsidiaria e ilimitadamente por las deudas.\n\n" +
                        "• Sociedad en Comandita Simple (S. en C.S.): existen socios comanditados con responsabilidad ilimitada y comanditarios que responden por sus aportaciones.\n\n" +
                        "• Sociedad en Comandita por Acciones (S. en C. por A.): el capital se divide en acciones y existen socios con responsabilidad ilimitada y otros limitada a sus acciones.",

            fontSize = 16.sp,

            color = PremiumText
        )

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        // IMAGEN 5
        Image(
            painter = painterResource(
                id = R.drawable.finanzas_5
            ),

            contentDescription = "Organizaciones mercantiles",

            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),

            contentScale = ContentScale.Crop
        )

        Spacer(
            modifier = Modifier.height(30.dp)
        )

        BotonSiguiente(alSiguiente)
    }
}




@Composable
fun PaginaOcho(
    alAtras: () -> Unit,
    alSiguiente: () -> Unit
) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .aeroBackground()
            .verticalScroll(rememberScrollState())
            .padding(25.dp),

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        FlechaAtras(alAtras)

        Text(
            text = "Dónde se aplican",

            fontSize = 26.sp,

            fontWeight = FontWeight.Bold,

            color = PremiumTeal
        )

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        Text(
            text =
                "• S.A.: se aplica en medianas y grandes empresas, negocios con muchos socios o empresas que buscan captar inversión fácilmente.\n\n" +
                        "• S. de R.L.: se aplica en pequeñas y medianas empresas (PyMEs) o negocios familiares donde interesa controlar quién entra como nuevo socio.\n\n" +
                        "• S.A.S.: se aplica en emprendedores individuales o microempresas que inician operaciones con bajos costos.\n\n" +
                        "• S.C.: se aplica en productores rurales, cajas de ahorro o cooperativas de consumo y trabajo.\n\n" +
                        "• S.N.C.: se aplica muy poco hoy en día, solo en negocios pequeños de confianza extrema entre socios que se conocen bien.\n\n" +
                        "• S. en C.S.: se aplica en sociedades familiares o profesionales tradicionales donde un grupo aporta el trabajo y otro el dinero.\n\n" +
                        "• S. en C. por A.: se usa raramente, enfocada en sociedades de tipo capitalista con gestión muy dirigida.",

            fontSize = 16.sp,

            color = PremiumText
        )

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        // IMAGEN 6
        Image(
            painter = painterResource(
                id = R.drawable.finanzas_6
            ),

            contentDescription = "Aplicación de sociedades mercantiles",

            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),

            contentScale = ContentScale.Crop
        )

        Spacer(
            modifier = Modifier.height(30.dp)
        )

        BotonSiguiente(alSiguiente)
    }
}




@Composable
fun PaginaNueve(
    alAtras: () -> Unit,
    alSiguiente: () -> Unit
) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .aeroBackground()
            .verticalScroll(rememberScrollState())
            .padding(25.dp),

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        FlechaAtras(alAtras)

        Text(
            text = "1.1 La función de las finanzas en las diferentes organizaciones",

            fontSize = 23.sp,

            fontWeight = FontWeight.Bold,

            color = PremiumTeal,

            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(
            text = "El área de finanzas administra el flujo de caja, es decir, las entradas y salidas de dinero de la organización. Su objetivo es asegurar que exista suficiente liquidez para cumplir con pagos a proveedores, salarios, impuestos y otras obligaciones financieras.",

            fontSize = 16.sp,

            color = PremiumText,

            textAlign = TextAlign.Justify
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(
            text =
                "• Tesorería\n\n" +
                        "• Análisis financieros\n\n" +
                        "• Cumplimiento de impuestos",

            fontSize = 16.sp,

            color = PremiumText
        )

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        // IMAGEN 7
        Image(
            painter = painterResource(
                id = R.drawable.finanzas_7
            ),

            contentDescription = "Función de las finanzas",

            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),

            contentScale = ContentScale.Crop
        )

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        Text(
            text = "Un ejemplo real lo encontramos en la Autoridad de Identificación Única de India (UIDAI), entidad gubernamental responsable de Aadhaar, el sistema de identificación biométrica más grande del mundo. Esta organización se encarga de mantener la gestión de pagos y su contabilidad.",

            fontSize = 16.sp,

            color = PremiumText,

            textAlign = TextAlign.Justify
        )

        Spacer(
            modifier = Modifier.height(30.dp)
        )

        BotonSiguiente(alSiguiente)
    }
}




@Composable
fun PaginaFinal(
    alAtras: () -> Unit
) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .aeroBackground()
            .padding(30.dp),

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        FlechaAtras(alAtras)

        Spacer(
            modifier = Modifier.weight(1f)
        )

        Text(
            text = "FIN DE LA APLICACIÓN",

            fontSize = 30.sp,

            fontWeight = FontWeight.Bold,

            color = PremiumTeal,

            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(
            text = "Gracias por utilizar la aplicación.",

            fontSize = 18.sp,

            color = PremiumMuted,

            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.weight(1f)
        )
    }
}



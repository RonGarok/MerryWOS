package com.merrywos.shell

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.graphics.Typeface
import android.webkit.WebView
import android.widget.Toast
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Graphite = Color(0xFF171A17)
private val Panel = Color(0xFF242923)
private val PanelRaised = Color(0xFF2C322B)
private val FieldBeige = Color(0xFFB8A98A)
private val PaleBeige = Color(0xFFD8CFBA)
private val Muted = Color(0xFF92968B)
private val SignalGreen = Color(0xFF8F9B78)
private val MilitaryTypeface = FontFamily(Typeface.create("sans-serif-condensed", Typeface.BOLD))

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(23, 26, 23)
        window.navigationBarColor = android.graphics.Color.rgb(17, 19, 17)
        setContent { MerryWOSApp() }
    }
}

private enum class Page { HOME, SETTINGS, STORE, FILES, BROWSER, CALC, MESSAGES, PHONE }
private data class AppTile(val label: String, val page: Page, val icon: androidx.compose.ui.graphics.vector.ImageVector)

private fun openIntent(context: android.content.Context, intent: Intent, fallbackMessage: String = "Aucune application compatible n'est installée.") {
    try {
        if (intent.resolveActivity(context.packageManager) != null) context.startActivity(intent)
        else Toast.makeText(context, fallbackMessage, Toast.LENGTH_LONG).show()
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, fallbackMessage, Toast.LENGTH_LONG).show()
    } catch (_: SecurityException) {
        Toast.makeText(context, "Android a refusé cette action. Vérifie les paramètres système.", Toast.LENGTH_LONG).show()
    }
}

@Composable
private fun MerryWOSApp() {
    var page by remember { mutableStateOf(Page.HOME) }
    MaterialTheme(colorScheme = darkColorScheme(primary = FieldBeige, onPrimary = Graphite, background = Graphite, surface = Panel, onSurface = PaleBeige, secondary = SignalGreen)) {
        Surface(modifier = Modifier.fillMaxSize(), color = Graphite) {
            Column(Modifier.fillMaxSize()) {
                SystemStatusBar()
                when (page) {
                    Page.HOME -> HomeScreen(onOpen = { page = it })
                    Page.SETTINGS -> SettingsScreen(onBack = { page = Page.HOME })
                    Page.STORE -> MerryStoreScreen(onBack = { page = Page.HOME }, onOpen = { page = it })
                    Page.FILES -> FilesScreen(onBack = { page = Page.HOME })
                    Page.BROWSER -> BrowserScreen(onBack = { page = Page.HOME })
                    Page.CALC -> CalculatorScreen(onBack = { page = Page.HOME })
                    Page.MESSAGES -> MessagesScreen(onBack = { page = Page.HOME })
                    Page.PHONE -> PhoneScreen(onBack = { page = Page.HOME })
                }
            }
        }
    }
}

@Composable
private fun MerrySvgMark() {
    AndroidView(factory = { viewContext ->
        WebView(viewContext).apply {
            setBackgroundColor(android.graphics.Color.TRANSPARENT)
            settings.javaScriptEnabled = false
            settings.domStorageEnabled = false
            settings.allowFileAccess = true
            settings.allowContentAccess = false
            loadUrl("file:///android_asset/merryweather-mark.svg")
        }
    }, modifier = Modifier.size(42.dp))
}

@Composable
private fun SystemStatusBar() {
    Row(Modifier.fillMaxWidth().background(Graphite).padding(horizontal = 22.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Text("MERRY", color = PaleBeige, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.weight(1f))
        Text("MERRY OS  /  LOCAL", color = Muted, fontSize = 9.sp, letterSpacing = 1.4.sp)
        Spacer(Modifier.width(10.dp))
        Icon(Icons.Outlined.Wifi, null, tint = FieldBeige, modifier = Modifier.size(15.dp))
        Spacer(Modifier.width(6.dp))
        Icon(Icons.Outlined.BatteryFull, null, tint = FieldBeige, modifier = Modifier.size(17.dp))
    }
}

@Composable
private fun HomeScreen(onOpen: (Page) -> Unit) {
    val apps = listOf(
        AppTile("FILES", Page.FILES, Icons.Outlined.Folder),
        AppTile("BROWSER", Page.BROWSER, Icons.Outlined.Language),
        AppTile("CALC", Page.CALC, Icons.Outlined.Calculate),
        AppTile("STORE", Page.STORE, Icons.Outlined.Storefront),
        AppTile("MESSAGES", Page.MESSAGES, Icons.Outlined.Forum),
        AppTile("PHONE", Page.PHONE, Icons.Outlined.Call),
        AppTile("SETTINGS", Page.SETTINGS, Icons.Outlined.Settings)
    )
    Box(Modifier.fillMaxSize()) {
        Canvas(Modifier.fillMaxSize()) {
            drawRect(Graphite)
            val step = 34.dp.toPx()
            var y = 0f
            while (y < size.height) {
                drawLine(Color(0xFF252A24), Offset(0f, y), Offset(size.width, y), 1f)
                y += step
            }
            val cx = size.width * 0.5f
            val cy = size.height * 0.34f
            drawCircle(FieldBeige.copy(alpha = 0.08f), size.minDimension * 0.34f, Offset(cx, cy), style = Stroke(width = 1.dp.toPx()))
            drawCircle(FieldBeige.copy(alpha = 0.06f), size.minDimension * 0.25f, Offset(cx, cy), style = Stroke(width = 1.dp.toPx()))
            drawLine(FieldBeige.copy(alpha = 0.12f), Offset(cx, cy - 150.dp.toPx()), Offset(cx, cy + 150.dp.toPx()), 1f)
            drawLine(FieldBeige.copy(alpha = 0.12f), Offset(cx - 150.dp.toPx(), cy), Offset(cx + 150.dp.toPx(), cy), 1f)
        }
        Column(Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 22.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                MerrySvgMark()
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("MERRYWEATHER", color = PaleBeige, fontSize = 19.sp, fontWeight = FontWeight.Black, fontFamily = MilitaryTypeface, letterSpacing = 2.2.sp)
                    Text("MOBILE SYSTEMS  /  FIELD EDITION", color = Muted, fontSize = 8.sp, letterSpacing = 1.6.sp)
                }
            }
            Spacer(Modifier.height(38.dp))
            Text("SYSTEM ONLINE", color = SignalGreen, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            Spacer(Modifier.height(7.dp))
            Text("CONTROL\nYOUR DEVICE.", color = PaleBeige, fontSize = 34.sp, lineHeight = 38.sp, fontWeight = FontWeight.ExtraBold)
            Spacer(Modifier.height(8.dp))
            Text("MERRYWOS  /  BUILD 0.2.0", color = Muted, fontSize = 10.sp, letterSpacing = 1.4.sp)
            Spacer(Modifier.weight(1f))
            Text("APPLICATIONS", color = FieldBeige, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            Spacer(Modifier.height(14.dp))
            LazyVerticalGrid(columns = GridCells.Fixed(4), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth().height(190.dp)) {
                items(apps) { app -> AppShortcut(app) { onOpen(app.page) } }
            }
            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("MERRYWEATHER", color = Muted, fontSize = 9.sp, letterSpacing = 1.8.sp)
                Text("MW // 002", color = FieldBeige, fontSize = 9.sp, letterSpacing = 1.5.sp)
            }
        }
    }
}

@Composable
private fun AppShortcut(app: AppTile, onClick: () -> Unit) {
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable(onClick = onClick).padding(vertical = 5.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.size(54.dp).clip(RoundedCornerShape(15.dp)).background(PanelRaised).border(1.dp, FieldBeige.copy(alpha = 0.25f), RoundedCornerShape(15.dp)), contentAlignment = Alignment.Center) {
            Icon(app.icon, contentDescription = app.label, tint = FieldBeige, modifier = Modifier.size(25.dp))
        }
        Spacer(Modifier.height(7.dp))
        Text(app.label, color = PaleBeige, fontSize = 8.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
private fun MerryStoreScreen(onBack: () -> Unit, onOpen: (Page) -> Unit) {
    val entries = listOf(
        Triple("MERRY FILES", "Gestionnaire de fichiers — accès via le sélecteur Android.", Page.FILES),
        Triple("MERRY BROWSER", "Ouvre les pages avec le navigateur installé.", Page.BROWSER),
        Triple("MERRY CALC", "Calculatrice intégrée à MerryWOS.", Page.CALC)
    )
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
        Header("MERRY STORE", "APPLICATION CATALOGUE", onBack)
        Spacer(Modifier.height(18.dp))
        Text("YOUR SYSTEM. YOUR APPLICATIONS.", color = PaleBeige, fontSize = 21.sp, fontWeight = FontWeight.Black, fontFamily = MilitaryTypeface)
        Spacer(Modifier.height(7.dp))
        Text("Catalogue local des modules Merryweather disponibles dans cette version.", color = Muted, fontSize = 12.sp, lineHeight = 18.sp)
        Spacer(Modifier.height(18.dp))
        entries.forEach { (name, description, target) ->
            Row(Modifier.fillMaxWidth().padding(vertical = 5.dp).clip(RoundedCornerShape(12.dp)).background(Panel).border(1.dp, FieldBeige.copy(alpha = 0.12f), RoundedCornerShape(12.dp)).clickable { onOpen(target) }.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.Apps, null, tint = FieldBeige, modifier = Modifier.size(30.dp))
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(name, color = PaleBeige, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Text(description, color = Muted, fontSize = 10.sp, lineHeight = 14.sp)
                }
                Text("OUVRIR", color = SignalGreen, fontSize = 8.sp, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(Modifier.height(12.dp))
        Text("DÉPÔT DE PAQUETS NON CONFIGURÉ", color = Muted, fontSize = 9.sp, letterSpacing = 1.sp)
        Text("Cette boutique ouvre les modules inclus. Elle ne télécharge ni n'installe encore des APK externes.", color = Muted, fontSize = 10.sp, modifier = Modifier.padding(top = 6.dp, bottom = 24.dp))
    }
}

@Composable
private fun FilesScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Header("MERRY FILES", "FILE ACCESS", onBack)
        Spacer(Modifier.height(20.dp))
        Text("Gestion des fichiers", color = PaleBeige, fontSize = 22.sp, fontWeight = FontWeight.Bold, fontFamily = MilitaryTypeface)
        Text("Ouvre le sélecteur de fichiers sécurisé fourni par Android. MerryWOS ne demande pas un accès global à tes documents.", color = Muted, fontSize = 12.sp, lineHeight = 18.sp)
        Spacer(Modifier.height(18.dp))
        ActionCard("PARCOURIR LES FICHIERS", "Choisir un document ou un fichier sur l'appareil", Icons.Outlined.FolderOpen) {
            openIntent(context, Intent(Intent.ACTION_OPEN_DOCUMENT).apply { addCategory(Intent.CATEGORY_OPENABLE); type = "*/*" }, "Le sélecteur de fichiers n'est pas disponible.")
        }
        ActionCard("CRÉER / ENREGISTRER", "Choisir un emplacement pour enregistrer un fichier", Icons.Outlined.Save) {
            openIntent(context, Intent(Intent.ACTION_CREATE_DOCUMENT).apply { addCategory(Intent.CATEGORY_OPENABLE); type = "text/plain"; putExtra(Intent.EXTRA_TITLE, "nouveau-fichier.txt") }, "La création de document n'est pas disponible.")
        }
        Spacer(Modifier.weight(1f))
        Text("Accès accordé par Android au cas par cas.", color = Muted, fontSize = 10.sp, modifier = Modifier.padding(bottom = 24.dp))
    }
}

@Composable
private fun BrowserScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var address by remember { mutableStateOf("https://") }
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Header("MERRY BROWSER", "EXTERNAL BROWSER HANDOFF", onBack)
        Spacer(Modifier.height(20.dp))
        Text("Navigation", color = PaleBeige, fontSize = 22.sp, fontWeight = FontWeight.Bold, fontFamily = MilitaryTypeface)
        Text("MerryWOS transmet l'adresse au navigateur Android installé. Aucun trafic réseau n'est effectué par MerryWOS lui-même.", color = Muted, fontSize = 12.sp, lineHeight = 18.sp)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Adresse web") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(10.dp))
        Button(onClick = {
            val value = address.trim()
            val normalized = if (value.startsWith("http://") || value.startsWith("https://")) value else "https://$value"
            openIntent(context, Intent(Intent.ACTION_VIEW, Uri.parse(normalized)), "Aucun navigateur n'est installé.")
        }, colors = ButtonDefaults.buttonColors(containerColor = FieldBeige, contentColor = Graphite), modifier = Modifier.fillMaxWidth()) { Text("OUVRIR DANS LE NAVIGATEUR") }
        Spacer(Modifier.weight(1f))
        Text("Le navigateur externe gère la connexion, les cookies et les certificats.", color = Muted, fontSize = 10.sp, modifier = Modifier.padding(bottom = 24.dp))
    }
}

@Composable
private fun CalculatorScreen(onBack: () -> Unit) {
    var display by remember { mutableStateOf("0") }
    var stored by remember { mutableStateOf<Double?>(null) }
    var pending by remember { mutableStateOf<String?>(null) }
    var resetOnDigit by remember { mutableStateOf(false) }
    fun format(value: Double): String = if (!value.isFinite()) "Erreur" else if (value == value.toLong().toDouble()) value.toLong().toString() else value.toString()
    fun calculate() {
        val left = stored ?: return
        val right = display.toDoubleOrNull() ?: return
        val result = when (pending) {
            "+" -> left + right
            "−" -> left - right
            "×" -> left * right
            "÷" -> if (right == 0.0) Double.NaN else left / right
            else -> right
        }
        display = format(result); stored = null; pending = null; resetOnDigit = true
    }
    val keys = listOf("7","8","9","÷","4","5","6","×","1","2","3","−","C","0","=","+")
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Header("MERRY CALC", "BASIC CALCULATOR", onBack)
        Spacer(Modifier.height(20.dp))
        Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(Panel).padding(18.dp), contentAlignment = Alignment.CenterEnd) {
            Text(display, color = PaleBeige, fontSize = 34.sp, fontWeight = FontWeight.Light, maxLines = 1)
        }
        Spacer(Modifier.height(12.dp))
        for (row in keys.chunked(4)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEach { key ->
                    val isOperator = key in listOf("÷","×","−","+","=")
                    Button(onClick = {
                        when (key) {
                            "C" -> { display = "0"; stored = null; pending = null; resetOnDigit = false }
                            "+", "−", "×", "÷" -> { stored = display.toDoubleOrNull(); pending = key; resetOnDigit = true }
                            "=" -> calculate()
                            else -> { if (resetOnDigit || display == "0" || display == "Erreur") display = key else if (display.length < 14) display += key; resetOnDigit = false }
                        }
                    }, modifier = Modifier.weight(1f).height(62.dp), colors = ButtonDefaults.buttonColors(containerColor = if (isOperator) FieldBeige else PanelRaised, contentColor = if (isOperator) Graphite else PaleBeige), shape = RoundedCornerShape(12.dp)) { Text(key, fontSize = 20.sp, fontWeight = FontWeight.SemiBold) }
                }
            }
            Spacer(Modifier.height(8.dp))
        }
        Spacer(Modifier.weight(1f))
        Text("Calculs locaux — aucune donnée transmise.", color = Muted, fontSize = 10.sp, modifier = Modifier.padding(bottom = 24.dp))
    }
}

@Composable
private fun MessagesScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var number by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
        Header("MERRY MESSAGES", "SMS COMPOSER", onBack)
        Spacer(Modifier.height(20.dp))
        Text("Nouveau message", color = PaleBeige, fontSize = 22.sp, fontWeight = FontWeight.Bold, fontFamily = MilitaryTypeface)
        Text("Le message est transmis à l'application SMS par défaut. MerryWOS ne lit ni n'envoie les SMS en arrière-plan.", color = Muted, fontSize = 12.sp, lineHeight = 18.sp)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(value = number, onValueChange = { number = it }, label = { Text("Numéro du destinataire") }, singleLine = true, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(value = message, onValueChange = { message = it }, label = { Text("Message") }, modifier = Modifier.fillMaxWidth(), minLines = 4)
        Spacer(Modifier.height(12.dp))
        Button(onClick = {
            if (number.isBlank()) Toast.makeText(context, "Ajoute un numéro de destinataire.", Toast.LENGTH_SHORT).show()
            else openIntent(context, Intent(Intent.ACTION_SENDTO, Uri.fromParts("smsto", number.trim(), null)).putExtra("sms_body", message), "Aucune application SMS compatible n'est installée.")
        }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = FieldBeige, contentColor = Graphite)) { Text("CONTINUER DANS L'APPLICATION SMS") }
    }
}

@Composable
private fun PhoneScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var number by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Header("MERRY PHONE", "PHONE DIALER", onBack)
        Spacer(Modifier.height(20.dp))
        Text("Composer un numéro", color = PaleBeige, fontSize = 22.sp, fontWeight = FontWeight.Bold, fontFamily = MilitaryTypeface)
        Text("MerryWOS ouvre le composeur Android. L'appel et la gestion de la SIM restent sous le contrôle du service téléphonique du système.", color = Muted, fontSize = 12.sp, lineHeight = 18.sp)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(value = number, onValueChange = { number = it }, label = { Text("Numéro") }, singleLine = true, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
        Spacer(Modifier.height(12.dp))
        Button(onClick = {
            if (number.isBlank()) Toast.makeText(context, "Saisis un numéro.", Toast.LENGTH_SHORT).show()
            else openIntent(context, Intent(Intent.ACTION_DIAL, Uri.fromParts("tel", number.trim(), null)), "Aucun composeur téléphonique n'est disponible.")
        }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = FieldBeige, contentColor = Graphite)) { Icon(Icons.Outlined.Call, null); Spacer(Modifier.width(8.dp)); Text("OUVRIR LE COMPOSEUR") }
        Spacer(Modifier.weight(1f))
        Text("Aucun appel n'est déclenché directement par MerryWOS.", color = Muted, fontSize = 10.sp, modifier = Modifier.padding(bottom = 24.dp))
    }
}

@Composable
private fun SettingsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var showAbout by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
        Header("SETTINGS", "ANDROID SYSTEM SETTINGS", onBack)
        Spacer(Modifier.height(18.dp))
        SectionLabel("CONNECTIVITY")
        SettingRow("Wi-Fi", "Gérer les réseaux et la connexion", Icons.Outlined.Wifi) { openIntent(context, Intent(Settings.ACTION_WIFI_SETTINGS)) }
        SettingRow("Bluetooth", "Appareils et connexions Bluetooth", Icons.Outlined.Bluetooth) { openIntent(context, Intent(Settings.ACTION_BLUETOOTH_SETTINGS)) }
        Spacer(Modifier.height(18.dp))
        SectionLabel("DEVICE")
        SettingRow("Display", "Luminosité, veille et affichage", Icons.Outlined.Brightness6) { openIntent(context, Intent(Settings.ACTION_DISPLAY_SETTINGS)) }
        SettingRow("Sound", "Volume et alertes", Icons.Outlined.VolumeUp) { openIntent(context, Intent(Settings.ACTION_SOUND_SETTINGS)) }
        SettingRow("Notifications", "Notifications de MerryWOS", Icons.Outlined.Notifications) {
            openIntent(context, Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName))
        }
        Spacer(Modifier.height(18.dp))
        SectionLabel("SECURITY")
        SettingRow("Screen security", "Verrouillage et sécurité Android", Icons.Outlined.Shield) { openIntent(context, Intent(Settings.ACTION_SECURITY_SETTINGS)) }
        SettingRow("Application permissions", "Autorisations accordées à MerryWOS", Icons.Outlined.AdminPanelSettings) {
            openIntent(context, Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:" + context.packageName)))
        }
        SettingRow("About MerryWOS", "Version 0.2.0 · Android shell prototype", Icons.Outlined.Info) { showAbout = true }
        Spacer(Modifier.height(22.dp))
        Text("MERRYWEATHER SYSTEMS  /  MW-SETTINGS", color = Muted, fontSize = 9.sp, letterSpacing = 1.3.sp)
        Spacer(Modifier.height(28.dp))
    }
    if (showAbout) {
        AlertDialog(onDismissRequest = { showAbout = false }, containerColor = Panel,
            title = { Text("MERRYWOS 0.2.0", color = PaleBeige, fontWeight = FontWeight.Bold) },
            text = { Text("Interface Merryweather fonctionnant comme application Android. Les fonctions de connectivité, de sécurité, de notifications et de téléphonie sont déléguées aux services Android hôte. Ce projet n'est pas encore une image AOSP autonome.", color = Muted) },
            confirmButton = { TextButton(onClick = { showAbout = false }) { Text("FERMER", color = FieldBeige) } })
    }
}

@Composable
private fun ActionCard(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 5.dp).clip(RoundedCornerShape(12.dp)).background(Panel).clickable(onClick = onClick).padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = FieldBeige, modifier = Modifier.size(26.dp))
        Spacer(Modifier.width(13.dp))
        Column(Modifier.weight(1f)) {
            Text(title, color = PaleBeige, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
            Text(subtitle, color = Muted, fontSize = 10.sp)
        }
        Icon(Icons.Outlined.ChevronRight, null, tint = Muted)
    }
}

@Composable
private fun SettingRow(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 5.dp).clip(RoundedCornerShape(12.dp)).background(Panel).clickable(onClick = onClick).padding(horizontal = 14.dp, vertical = 15.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = FieldBeige, modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(13.dp))
        Column(Modifier.weight(1f)) {
            Text(title, color = PaleBeige, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Text(subtitle, color = Muted, fontSize = 10.sp)
        }
        Icon(Icons.Outlined.ChevronRight, null, tint = Muted)
    }
}

@Composable
private fun SectionLabel(label: String) {
    Text(label, color = FieldBeige, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp, modifier = Modifier.padding(start = 3.dp, bottom = 7.dp))
}

@Composable
private fun Header(title: String, subtitle: String, onBack: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(top = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onBack) { Icon(Icons.Outlined.ArrowBack, "Back", tint = FieldBeige) }
        Spacer(Modifier.width(5.dp))
        Column {
            Text(title, color = PaleBeige, fontSize = 22.sp, fontWeight = FontWeight.Black, fontFamily = MilitaryTypeface, letterSpacing = 1.8.sp)
            Text(subtitle, color = Muted, fontSize = 9.sp, letterSpacing = 1.5.sp)
        }
    }
}

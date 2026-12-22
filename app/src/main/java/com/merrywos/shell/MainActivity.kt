package com.merrywos.shell

import android.os.Bundle
import android.graphics.Typeface
import android.webkit.WebView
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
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

private enum class Page { HOME, SETTINGS, STORE, MESSAGES, PHONE }
private data class AppTile(val label: String, val page: Page, val icon: androidx.compose.ui.graphics.vector.ImageVector)

@Composable
private fun MerryWOSApp() {
    var page by remember { mutableStateOf(Page.HOME) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = FieldBeige,
            onPrimary = Graphite,
            background = Graphite,
            surface = Panel,
            onSurface = PaleBeige,
            secondary = SignalGreen
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = Graphite) {
            Column(Modifier.fillMaxSize()) {
                SystemStatusBar()
                when (page) {
                    Page.HOME -> HomeScreen(onOpen = { page = it })
                    Page.SETTINGS -> SettingsScreen(onBack = { page = Page.HOME })
                    Page.STORE -> MerryStoreScreen(onBack = { page = Page.HOME })
                    Page.MESSAGES -> PlaceholderScreen("MESSAGES", "Aucun message. La messagerie SMS sera intégrée au composant système.", Icons.Outlined.Forum) { page = Page.HOME }
                    Page.PHONE -> PlaceholderScreen("TÉLÉPHONE", "Aucune carte SIM détectée dans cette maquette. Les appels seront intégrés via les services de téléphonie Android.", Icons.Outlined.Call) { page = Page.HOME }
                }
            }
        }
    }
}

@Composable
private fun MerrySvgMark() {
    // Loads only the bundled, trusted SVG asset. JavaScript and network access stay disabled.
    AndroidView(
        factory = { viewContext ->
            WebView(viewContext).apply {
                setBackgroundColor(android.graphics.Color.TRANSPARENT)
                settings.javaScriptEnabled = false
                settings.domStorageEnabled = false
                settings.allowFileAccess = true
                settings.allowContentAccess = false
                loadUrl("file:///android_asset/merryweather-mark.svg")
            }
        },
        modifier = Modifier.size(42.dp)
    )
}

@Composable
private fun SystemStatusBar() {
    Row(
        Modifier.fillMaxWidth().background(Graphite).padding(horizontal = 22.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("19:51", color = PaleBeige, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, fontFamily = FontFamily.SansSerif)
        Spacer(Modifier.weight(1f))
        Text("MERRY OS  /  LOCAL", color = Muted, fontSize = 9.sp, letterSpacing = 1.4.sp)
        Spacer(Modifier.width(10.dp))
        Icon(Icons.Outlined.SignalCellularAlt, null, tint = FieldBeige, modifier = Modifier.size(15.dp))
        Spacer(Modifier.width(6.dp))
        Icon(Icons.Outlined.BatteryFull, null, tint = FieldBeige, modifier = Modifier.size(17.dp))
    }
}

@Composable
private fun HomeScreen(onOpen: (Page) -> Unit) {
    val apps = listOf(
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
            val cy = size.height * 0.38f
            drawCircle(FieldBeige.copy(alpha = 0.08f), size.minDimension * 0.34f, Offset(cx, cy), style = Stroke(width = 1.dp.toPx()))
            drawCircle(FieldBeige.copy(alpha = 0.06f), size.minDimension * 0.25f, Offset(cx, cy), style = Stroke(width = 1.dp.toPx()))
            drawLine(FieldBeige.copy(alpha = 0.12f), Offset(cx, cy - 150.dp.toPx()), Offset(cx, cy + 150.dp.toPx()), 1f)
            drawLine(FieldBeige.copy(alpha = 0.12f), Offset(cx - 150.dp.toPx(), cy), Offset(cx + 150.dp.toPx(), cy), 1f)
        }
        Column(
            Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 22.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                MerrySvgMark()
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("MERRYWEATHER", color = PaleBeige, fontSize = 19.sp, fontWeight = FontWeight.Black, fontFamily = MilitaryTypeface, letterSpacing = 2.2.sp)
                    Text("MOBILE SYSTEMS  /  FIELD EDITION", color = Muted, fontSize = 8.sp, letterSpacing = 1.6.sp)
                }
            }
            Spacer(Modifier.height(52.dp))
            Text("SYSTEM ONLINE", color = SignalGreen, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            Spacer(Modifier.height(7.dp))
            Text("CONTROL\nYOUR DEVICE.", color = PaleBeige, fontSize = 34.sp, lineHeight = 38.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 0.4.sp)
            Spacer(Modifier.height(8.dp))
            Text("MERRYWOS  /  BUILD 0.1.0", color = Muted, fontSize = 10.sp, letterSpacing = 1.4.sp)
            Spacer(Modifier.weight(1f))
            Text("APPLICATIONS", color = FieldBeige, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            Spacer(Modifier.height(14.dp))
            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                userScrollEnabled = false,
                modifier = Modifier.fillMaxWidth().height(104.dp)
            ) {
                items(apps) { app -> AppShortcut(app) { onOpen(app.page) } }
            }
            Spacer(Modifier.height(16.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("MERRYWEATHER", color = Muted, fontSize = 9.sp, letterSpacing = 1.8.sp)
                Text("MW // 001", color = FieldBeige, fontSize = 9.sp, letterSpacing = 1.5.sp)
            }
        }
    }
}

@Composable
private fun AppShortcut(app: AppTile, onClick: () -> Unit) {
    Column(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable(onClick = onClick).padding(vertical = 5.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            Modifier.size(54.dp).clip(RoundedCornerShape(15.dp)).background(PanelRaised).border(1.dp, FieldBeige.copy(alpha = 0.25f), RoundedCornerShape(15.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(app.icon, contentDescription = app.label, tint = FieldBeige, modifier = Modifier.size(25.dp))
        }
        Spacer(Modifier.height(7.dp))
        Text(app.label, color = PaleBeige, fontSize = 8.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.5.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}


@Composable
private fun MerryStoreScreen(onBack: () -> Unit) {
    val catalogue = listOf(
        Triple("MERRY FILES", "Gestionnaire de fichiers officiel MerryWOS.", "À VENIR"),
        Triple("MERRY BROWSER", "Navigateur de l'écosystème MerryWOS.", "À VENIR"),
        Triple("MERRY CALC", "Calculatrice système légère.", "À VENIR"),
        Triple("MERRY TERMINAL", "Outils avancés pour les utilisateurs.", "À VENIR")
    )
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
        Header("MERRY STORE", "OFFICIAL APPLICATION CATALOGUE", onBack)
        Spacer(Modifier.height(18.dp))
        Text("YOUR SYSTEM. YOUR APPLICATIONS.", color = PaleBeige, fontSize = 21.sp, fontWeight = FontWeight.Black, fontFamily = MilitaryTypeface)
        Spacer(Modifier.height(7.dp))
        Text("La boutique officielle de l'écosystème MerryWOS. Nos applications seront publiées ici au fur et à mesure de leur développement.", color = Muted, fontSize = 12.sp, lineHeight = 18.sp)
        Spacer(Modifier.height(20.dp))
        Text("CATALOGUE MERRYWEATHER", color = FieldBeige, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
        Spacer(Modifier.height(10.dp))
        catalogue.forEach { (name, description, status) ->
            Row(
                Modifier.fillMaxWidth().padding(vertical = 5.dp).clip(RoundedCornerShape(12.dp)).background(Panel).border(1.dp, FieldBeige.copy(alpha = 0.12f), RoundedCornerShape(12.dp)).padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(Modifier.size(46.dp).clip(RoundedCornerShape(12.dp)).background(PanelRaised), contentAlignment = Alignment.Center) {
                    Icon(Icons.Outlined.Apps, null, tint = FieldBeige, modifier = Modifier.size(24.dp))
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(name, color = PaleBeige, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(3.dp))
                    Text(description, color = Muted, fontSize = 10.sp, lineHeight = 14.sp)
                }
                Spacer(Modifier.width(8.dp))
                Text(status, color = SignalGreen, fontSize = 8.sp, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("BOUTIQUE HORS LIGNE — TÉLÉCHARGEMENTS NON ACTIVÉS", color = Muted, fontSize = 9.sp, letterSpacing = 1.sp)
        Text("Le catalogue est prêt côté interface. Le dépôt de paquets, la vérification des signatures et l'installation seront ajoutés ensuite.", color = Muted, fontSize = 10.sp, lineHeight = 15.sp, modifier = Modifier.padding(top = 6.dp, bottom = 24.dp))
    }
}

@Composable
private fun SettingsScreen(onBack: () -> Unit) {
    var wifi by remember { mutableStateOf(false) }
    var bluetooth by remember { mutableStateOf(false) }
    var darkMode by remember { mutableStateOf(true) }
    var showSecurity by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
        Header("SETTINGS", "SYSTEM CONFIGURATION", onBack)
        Spacer(Modifier.height(18.dp))
        SectionLabel("CONNECTIVITY")
        SettingToggle("Wi-Fi", "Disabled in offline prototype", Icons.Outlined.Wifi, wifi) { wifi = it }
        SettingToggle("Bluetooth", "Disabled in offline prototype", Icons.Outlined.Bluetooth, bluetooth) { bluetooth = it }
        Spacer(Modifier.height(18.dp))
        SectionLabel("DEVICE")
        SettingRow("Display", "Brightness and appearance", Icons.Outlined.Brightness6) { }
        SettingToggle("Dark field theme", "Graphite / field beige", Icons.Outlined.Contrast, darkMode) { darkMode = it }
        SettingRow("Sound", "System volume and alerts", Icons.Outlined.VolumeUp) { }
        SettingRow("Notifications", "Application alert settings", Icons.Outlined.Notifications) { }
        Spacer(Modifier.height(18.dp))
        SectionLabel("SECURITY")
        SettingRow("Screen security", "Managed by the Android host in this prototype", Icons.Outlined.Shield) { showSecurity = true }
        SettingRow("About MerryWOS", "Version 0.1.0 · AOSP-based", Icons.Outlined.Info) { }
        Spacer(Modifier.height(22.dp))
        Text("MERRYWEATHER SYSTEMS  /  MW-SETTINGS", color = Muted, fontSize = 9.sp, letterSpacing = 1.3.sp)
        Spacer(Modifier.height(28.dp))
    }
    if (showSecurity) {
        AlertDialog(
            onDismissRequest = { showSecurity = false },
            containerColor = Panel,
            title = { Text("SCREEN SECURITY", color = PaleBeige, fontWeight = FontWeight.Bold) },
            text = { Text("MerryWOS is currently an application prototype, not an AOSP system image. The Android host device or emulator controls the real screen lock. MerryWOS will provide its own Keyguard only after integration into the AOSP SystemUI and LockSettings platform.", color = Muted) },
            confirmButton = { TextButton(onClick = { showSecurity = false }) { Text("UNDERSTOOD", color = FieldBeige) } }
        )
    }
}

@Composable
private fun SettingToggle(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, checked: Boolean, onChecked: (Boolean) -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 5.dp).clip(RoundedCornerShape(12.dp)).background(Panel).padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = FieldBeige, modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(13.dp))
        Column(Modifier.weight(1f)) {
            Text(title, color = PaleBeige, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Text(subtitle, color = Muted, fontSize = 10.sp)
        }
        Switch(checked = checked, onCheckedChange = onChecked, colors = SwitchDefaults.colors(checkedThumbColor = Graphite, checkedTrackColor = FieldBeige))
    }
}

@Composable
private fun SettingRow(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 5.dp).clip(RoundedCornerShape(12.dp)).background(Panel).clickable(onClick = onClick).padding(horizontal = 14.dp, vertical = 15.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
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

@Composable
private fun PlaceholderScreen(title: String, description: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Header(title, "MERRYWEATHER APPLICATION", onBack)
        Spacer(Modifier.weight(1f))
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.size(84.dp).clip(RoundedCornerShape(22.dp)).background(PanelRaised), contentAlignment = Alignment.Center) {
                    Icon(icon, null, tint = FieldBeige, modifier = Modifier.size(42.dp))
                }
                Spacer(Modifier.height(22.dp))
                Text(title, color = PaleBeige, fontSize = 18.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Spacer(Modifier.height(9.dp))
                Text(description, color = Muted, fontSize = 12.sp, lineHeight = 18.sp)
                Spacer(Modifier.height(12.dp))
                Text("MODULE NOT CONNECTED", color = SignalGreen, fontSize = 9.sp, letterSpacing = 1.6.sp)
            }
        }
        Spacer(Modifier.weight(1f))
        Text("MERRYWEATHER  /  MW-001", color = Muted, fontSize = 9.sp, letterSpacing = 1.5.sp, modifier = Modifier.padding(bottom = 22.dp))
    }
}


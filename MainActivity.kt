package com.kashmirchat.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val KashmirGreen = Color(0xFF16834A)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { KashmirChatApp() }
    }
}

@Composable
fun KashmirChatApp() {
    var dark by remember { mutableStateOf(false) }
    var loggedIn by remember { mutableStateOf(false) }
    var phone by remember { mutableStateOf("") }
    var tab by remember { mutableStateOf("Chats") }
    val colors = if (dark) darkColorScheme(primary = Color(0xFF54C889)) else lightColorScheme(primary = KashmirGreen)
    MaterialTheme(colorScheme = colors) {
        Surface(Modifier.fillMaxSize()) {
            if (!loggedIn) {
                LoginScreen(phone, { phone = it }, { loggedIn = true })
            } else {
                HomeScreen(
                    tab = tab, onTab = { tab = it },
                    dark = dark, onTheme = { dark = !dark },
                    onLogout = { loggedIn = false }
                )
            }
        }
    }
}

@Composable
fun LoginScreen(phone: String, onPhone: (String) -> Unit, onContinue: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(Modifier.size(84.dp).background(KashmirGreen, CircleShape), contentAlignment = Alignment.Center) {
            Text("K", color = Color.White, fontSize = 42.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(16.dp))
        Text("KASHMIR CHAT", fontSize = 27.sp, fontWeight = FontWeight.Bold, color = KashmirGreen)
        Text("Your Chat. Your World. Your AI.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(34.dp))
        Text("Welcome", fontSize = 23.sp, fontWeight = FontWeight.SemiBold)
        Text("Sign in with your mobile number")
        Spacer(Modifier.height(18.dp))
        OutlinedTextField(
            value = phone, onValueChange = onPhone,
            label = { Text("Mobile number (with country code)") },
            placeholder = { Text("+92 300 1234567") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            singleLine = true, modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(14.dp))
        Button(
            onClick = onContinue,
            enabled = phone.filter { it.isDigit() }.length >= 7,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Continue") }
        Spacer(Modifier.height(12.dp))
        Text("Demo screen: SMS OTP verification is not connected yet.", fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun HomeScreen(tab: String, onTab: (String) -> Unit, dark: Boolean, onTheme: () -> Unit, onLogout: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBarCompat(
                title = "KASHMIR CHAT",
                actions = {
                    IconButton(onClick = onTheme) {
                        Icon(if (dark) Icons.Default.LightMode else Icons.Default.DarkMode, "Toggle theme")
                    }
                    IconButton(onClick = onLogout) { Icon(Icons.Default.Logout, "Log out") }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                listOf("Chats", "Stories", "Calls", "Files", "Kashmir AI").forEach { item ->
                    NavigationBarItem(
                        selected = tab == item, onClick = { onTab(item) },
                        icon = {
                            Icon(when(item) {
                                "Stories" -> Icons.Default.Circle
                                "Calls" -> Icons.Default.Call
                                "Files" -> Icons.Default.Folder
                                "Kashmir AI" -> Icons.Default.AutoAwesome
                                else -> Icons.Default.Chat
                            }, item)
                        },
                        label = { Text(item, fontSize = 10.sp) }
                    )
                }
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            when (tab) {
                "Chats" -> ChatsContent()
                "Stories" -> SimpleFeature("Stories", "Share photos and videos that disappear after 24 hours.")
                "Calls" -> SimpleFeature("Audio & Video Calls", "One-to-one and group calling will be connected in the next development stage.")
                "Files" -> SimpleFeature("File Sharing", "Share PDFs, documents, photos, videos and other files.")
                else -> AiContent()
            }
        }
    }
}

@Composable
fun TopAppBarCompat(title: String, actions: @Composable RowScope.() -> Unit) {
    Row(
        Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surface).padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, Modifier.weight(1f), fontWeight = FontWeight.Bold, fontSize = 20.sp, color = KashmirGreen)
        actions()
    }
}

@Composable
fun ChatsContent() {
    var message by remember { mutableStateOf("") }
    val names = listOf("Ayesha", "Ali", "Kashmir Friends", "Family Group")
    Column {
        Text("Recent chats", fontSize = 21.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        names.forEachIndexed { i, name ->
            Row(Modifier.fillMaxWidth().clickable { }.padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(46.dp).background(KashmirGreen.copy(alpha = .13f), CircleShape), contentAlignment = Alignment.Center) {
                    Text(name.take(1), color = KashmirGreen, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(name, fontWeight = FontWeight.SemiBold)
                    Text(listOf("Hello! How are you?", "See you soon.", "Welcome to the group!", "Good morning")[i],
                        color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
                }
                Text("10:2${i}", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            HorizontalDivider()
        }
        Spacer(Modifier.height(18.dp))
        Text("Chat interface preview", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
        OutlinedTextField(message, { message = it }, modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Type a message…") }, trailingIcon = {
                IconButton(onClick = { message = "" }) { Icon(Icons.Default.Send, "Send (demo)") }
            })
    }
}

@Composable
fun SimpleFeature(title: String, description: String) {
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(Icons.Default.AutoAwesome, null, tint = KashmirGreen, modifier = Modifier.size(54.dp))
        Spacer(Modifier.height(12.dp))
        Text(title, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(description, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(12.dp))
        Text("Preview only — service connection is not active yet.", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun AiContent() {
    var question by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize()) {
        Text("Kashmir AI", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = KashmirGreen)
        Text("Your AI assistant", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(20.dp))
        Card(shape = RoundedCornerShape(16.dp)) {
            Text("Hello! I’m Kashmir AI. Ask me a question, request a translation, or get help writing a message.",
                Modifier.padding(16.dp))
        }
        Spacer(Modifier.weight(1f))
        OutlinedTextField(question, { question = it }, modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Ask Kashmir AI…") }, trailingIcon = {
                IconButton(onClick = { question = "" }) { Icon(Icons.Default.Send, "Send (demo)") }
            })
        Text("AI responses require a secure AI service connection.", fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

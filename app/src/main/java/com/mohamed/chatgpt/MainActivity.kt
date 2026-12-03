package com.mohamed.chatgpt

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ChatMessage(val text: String, val fromUser: Boolean)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MohamedChatApp() }
    }
}

@Composable
fun MohamedChatApp() {
    var prompt by remember { mutableStateOf("") }
    var messages by remember {
        mutableStateOf(listOf(ChatMessage("مرحبا! أنا محمد ChatGPT. اربط خادم الذكاء الاصطناعي للبدء بالمحادثة.", false)))
    }
    MaterialTheme {
        Column(Modifier.fillMaxSize().padding(16.dp)) {
            Text("محمد ChatGPT", fontSize = 25.sp, style = MaterialTheme.typography.headlineMedium)
            Text("مساعد ذكي بالعربية والدارجة الجزائرية", color = MaterialTheme.colorScheme.secondary)
            Spacer(Modifier.height(12.dp))
            LazyColumn(Modifier.weight(1f).fillMaxWidth(), reverseLayout = false) {
                items(messages) { msg ->
                    Row(Modifier.fillMaxWidth(), horizontalArrangement =
                        if (msg.fromUser) Arrangement.End else Arrangement.Start) {
                        Surface(
                            color = if (msg.fromUser) MaterialTheme.colorScheme.primaryContainer
                                    else MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.padding(vertical = 4.dp).widthIn(max = 300.dp)
                        ) {
                            Text(msg.text, Modifier.padding(12.dp), fontSize = 16.sp)
                        }
                    }
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = prompt, onValueChange = { prompt = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("اكتب سؤالك...") },
                    shape = RoundedCornerShape(18.dp), singleLine = true
                )
                Spacer(Modifier.width(8.dp))
                Button(onClick = {
                    val q = prompt.trim()
                    if (q.isNotEmpty()) {
                        messages = messages + ChatMessage(q, true) +
                            ChatMessage("واجهة التطبيق جاهزة. يلزم ربطها بخادم ذكاء اصطناعي آمن حتى أتمكن من توليد إجابة حقيقية.", false)
                        prompt = ""
                    }
                }) { Text("إرسال") }
            }
        }
    }
}

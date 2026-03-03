package kz.misal.ucm

import android.content.ClipDescription
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp

@Composable
fun ClipboardLabScreen() {
    // Текст, который пользователь вводит для копирования
    var textToCopy by remember { mutableStateOf("") }

    // Текст, который мы получили из буфера
    var pastedText by remember { mutableStateOf("") }

    // Получаем Compose-менеджер буфера обмена
    val clipboardManager = LocalClipboardManager.current

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Лабораторная работа: Clipboard API", style = MaterialTheme.typography.headlineMedium)

        // Блок КОПИРОВАНИЯ
        OutlinedTextField(
            value = textToCopy,
            onValueChange = { textToCopy = it },
            label = { Text("Текст для копирования") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                if (textToCopy.isNotBlank()) {

                    //!!!!!!!!!!!!!!!!!!!!!!!!
                    // Копируем текст в буфер
                    clipboardManager.setText(AnnotatedString(textToCopy))
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Create, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Копировать в буфер")
        }

        Divider(modifier = Modifier.padding(vertical = 8.dp))

        // Блок ВСТАВКИ
        Button(
            onClick = {


                // todo добавьте проверку - содежит ли буфер текстовые данные?
//                val systemClipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
//                val hasPrimaryClip = systemClipboard.hasPrimaryClip()
//                val isText = systemClipboard.primaryClipDescription?.hasMimeType(ClipDescription.MIMETYPE_TEXT_PLAIN)?:false
//                if(isText){
//                    //!!!!!!!!!!!!!!!!!!!!!!!!
//                    // Извлекаем текст из буфера
//                    val clipboardContent = clipboardManager.getText()
//                    pastedText = clipboardContent?.text ?: "Буфер обмена пуст"
//                }

                //!!!!!!!!!!!!!!!!!!!!!!!!
                // Извлекаем текст из буфера
                val clipboardContent = clipboardManager.getText()
                pastedText = clipboardContent?.text ?: "Буфер обмена пуст"
            },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Done, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Вставить из буфера")
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Text(
                text = "Результат вставки: $pastedText",
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
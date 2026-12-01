package campacar.android

import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.material3.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun CampText(nomCamp: String, textInicial: String = ""){
    var text by remember { mutableStateOf(textInicial) }
    TextField(value = text, onValueChange = { text = it }, label = { Text(nomCamp) })
}

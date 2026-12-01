package campacar.android

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PerfilPantalla(user: User, modifier: Modifier = Modifier){
    Box(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("PANTALLA PERFIL")
            Text("Correu: ${user.mail}")
            user.nom?.let { Text("Nom: $it") }
        }
    }
}

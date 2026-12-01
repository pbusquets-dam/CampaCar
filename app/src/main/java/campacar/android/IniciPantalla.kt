package campacar.android

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun IniciPantalla(user: User, modifier: Modifier = Modifier){
    Box(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("PANTALLA INICI")
            Text("Benvingut, ${user.nom ?: user.mail}")

            CampCarCard {  }
        }
    }
}


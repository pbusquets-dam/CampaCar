package campacar.android

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun MainScreen(user: User, modifier: Modifier = Modifier) {
    var currentDest by rememberSaveable { mutableStateOf(AppDestination.HOME) }

    Scaffold(
        modifier = modifier,
        bottomBar = {
            AppBottomBar(
                current = currentDest,
                onSelect = { currentDest = it }
            )
        }
    ) { padding ->
        val contentModifier = Modifier
            .fillMaxSize()
            .padding(padding)

        when (currentDest) {
            AppDestination.RUTES -> RutesPantalla(user = user, modifier = contentModifier)
            AppDestination.HOME -> IniciPantalla(user = user, modifier = contentModifier)
            AppDestination.PROFILE -> PerfilPantalla(user = user, modifier = contentModifier)
        }
    }
}

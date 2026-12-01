package campacar.android

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import kotlinx.serialization.Serializable

@Serializable
data class PerfilUsuari (
val id: Int,
val nom: String,
val cognom1: String,
val cognom2: String? = null,
val horari: String,
val rol: String,
val cotxe: Boolean,
val ubicacio: String,
val mail: String,
val telf: String? = null
)
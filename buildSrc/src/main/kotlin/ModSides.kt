data class ModSides(val fabricEnvironment: String, val dependencySide: String, val onClient: Boolean, val onServer: Boolean)

private val sidesByEnvironment = mapOf(
    "both" to ModSides("*", "BOTH", onClient = true, onServer = true),
    "client" to ModSides("client", "CLIENT", onClient = true, onServer = false),
    "server" to ModSides("server", "SERVER", onClient = false, onServer = true),
)

fun modSides(environment: String): ModSides = requireNotNull(sidesByEnvironment[environment]) {
    "mod.environment must be one of ${sidesByEnvironment.keys.toList()}, got '$environment'"
}

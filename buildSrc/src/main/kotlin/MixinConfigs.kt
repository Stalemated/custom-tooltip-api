import org.gradle.api.Project

private val loaders = listOf("fabric", "forge", "neoforge")

fun Project.mixinConfigs(modId: String, loader: String): List<String> =
    listOf("$modId.mixins.json", "$modId-$loader.mixins.json").filter { rootProject.file("src/main/resources/$it").isFile }

fun mixinConfigsOfOtherLoaders(modId: String, loader: String): List<String> =
    (loaders - loader).map { "$modId-$it.mixins.json" }

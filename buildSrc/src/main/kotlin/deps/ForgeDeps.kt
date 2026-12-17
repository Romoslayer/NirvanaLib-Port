package deps

object ForgeDeps {
    fun get(minecraft: String): List<VersionedDependency> {
        // Kotlin for Forge is only fzzy_config's language provider on 1.20.1; the 26.x Forge builds
        // don't use fzzy_config at all.
        if (minecraft != "1.20.1") return emptyList()
        return buildDependencies {
            modstitchLegacyModRuntimeOnly("thedarkcolour:kotlinforforge:4.11.0")
        }
    }
}
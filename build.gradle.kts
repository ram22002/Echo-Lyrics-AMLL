plugins {
    id("dev.brahmkshatriya.echo.wasm") version "1.1.1"
}

echoExtensionRepo {
    packageId = "dev.brahmkshatriya.echo.extension.echo_lyrics_amll"
    version = "1.1.1"
    versionCode = 2
    minEchoVersion = "0.1.0"
    author("ram22002", "https://github.com/ram22002")
    repoUrl = "https://github.com/ram22002/Echo-Lyrics-AMLL"
    license = "GPL-3.0"

    extension("echo_lyrics_amll") {
        name = "AMLL"
        description = "Apple Music Like Lyrics database (AMLL DB) TTML."
        icon = "icon.png"
        tags("lyrics")

        permissions {
            http("api.amll.dev")
        }
    }
}

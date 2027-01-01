package dev.brahmkshatriya.echo.extension

import dev.brahmkshatriya.echo.models.Capability
import dev.brahmkshatriya.echo.testing.EchoTestConfig
import dev.brahmkshatriya.echo.testing.test
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertTrue
import kotlin.time.Duration.Companion.seconds

class ExtensionTest {
    private fun EchoTestConfig.configure() {
        id = "echo_lyrics_amll"
        packageId = "dev.brahmkshatriya.echo.extension.echo_lyrics_amll"
        name = "AMLL"
        version = "1.1.0"
        permissions { http("api.amll.dev") }
    }

    @Test
    fun registersLyricsCapabilities() = runTest(timeout = 30.seconds) {
        echo_lyrics_amll.test(start = true, configure = { configure() }) {
            assertTrue(Capability.LyricsForTrack in extension.capabilities)
            assertTrue(Capability.LyricsLoad in extension.capabilities)
        }
    }
}

package com.alechilles.hydragon.build;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonParser;
import com.hypixel.hytale.common.semver.Semver;
import com.hypixel.hytale.common.semver.SemverRange;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

class ManifestCompatibilityTest {
    @Test
    void shippedManifestRangeAcceptsSupportedServerVersionsOnly() throws IOException {
        Path manifestPath = Path.of(
                System.getProperty("hydragon.project.basedir", "."),
                "src", "main", "resources", "manifest.json");
        String serverVersionRange;
        try (Reader reader = Files.newBufferedReader(manifestPath)) {
            serverVersionRange = JsonParser.parseReader(reader)
                    .getAsJsonObject()
                    .get("ServerVersion")
                    .getAsString();
        }

        SemverRange range = SemverRange.fromString(serverVersionRange);

        // One jar serves Hytale 0.7 and 0.8, including the 0.8 pre-releases.
        assertAccepted(range, "0.7.0");
        assertAccepted(range, "0.7.7");
        assertAccepted(range, "0.8.0-pre.1");
        assertAccepted(range, "0.8.0-pre.8");
        assertAccepted(range, "0.8.0");
        assertAccepted(range, "0.8.3");
        assertRejected(range, "0.6.8");
        assertRejected(range, "0.9.0-pre.1");
        assertRejected(range, "0.9.0");
    }

    private static void assertAccepted(SemverRange range, String version) {
        assertTrue(range.satisfies(Semver.fromString(version)), version + " must be accepted");
    }

    private static void assertRejected(SemverRange range, String version) {
        assertFalse(range.satisfies(Semver.fromString(version)), version + " must be rejected");
    }
}

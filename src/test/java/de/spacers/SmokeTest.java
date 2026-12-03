package de.spacers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

// Checks that JUnit runs; real tests for ship math follow in later parts.
class SmokeTest {
    @Test
    void modId() {
        assertEquals("spacers", SpaceRS.MODID);
    }
}

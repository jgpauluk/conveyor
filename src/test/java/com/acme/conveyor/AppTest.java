package com.acme.conveyor;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for simple App.
 */
public class AppTest {

    @Test
    public void ParseVersion_ValidString_ReturnsVersion() {
        assertEquals(new Version(0,1,1), Version.parse("0.1.1"));
    }

    @Test
    public void ParseVersion_InvalidString_ThrowsException() {
        assertThrows(NumberFormatException.class, () -> Version.parse("1.0"));
    }

    @Test
    public void ParseVersion_ToStringParse_Roundtrip() {
        Version v = new Version(1, 2, 3);
        assertEquals(v, Version.parse(v.toString()));
    }
}

package com.acme.conveyor;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VersionTest {

    @Test
    public void parse_validString_returnsVersion() {
        assertEquals(new Version(0,1,1), Version.parse("0.1.1"));
    }

    @Test
    public void parse_missingPatchInString_throwsException() {
        assertThrowsExactly(NumberFormatException.class, () -> Version.parse("1.0"));
    }

    @Test
    public void parse_toStringParse_roundtrip() {
        Version v = new Version(1, 2, 3);
        assertEquals(v, Version.parse(v.toString()));
    }
}

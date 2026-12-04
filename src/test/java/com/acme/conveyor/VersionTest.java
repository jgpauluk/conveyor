package com.acme.conveyor;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VersionTest {

    @Test
    public void parse_validString_returnsVersion() {
        assertEquals(new Version(0,1,1), Version.parse("0.1.1"));
    }

    @Test
    public void parse_toString_returnsValidString() {
        assertEquals("1.2.3", new Version(1,2,3).toString());
    }

    @Test
    public void parse_missingPatchInString_throwsException() {
        assertThrowsExactly(IllegalArgumentException.class, () -> Version.parse("1.0"));
    }

    @Test
    public void parse_stringWithLeadingZero_throwsException() {
        assertThrowsExactly(IllegalArgumentException.class, () -> Version.parse("01.0.0"));
    }

    @Test
    public void parse_stringWithPositiveSign_throwsException() {
        assertThrowsExactly(IllegalArgumentException.class, () -> Version.parse("+1.0.3"));
    }

    @Test
    public void parse_negativeValue_throwsException() {
        assertThrowsExactly(IllegalArgumentException.class, () -> Version.parse("0.-1.0"));
    }

    @Test
    public void parse_trailingDots_throwsException() {
        assertThrowsExactly(IllegalArgumentException.class, () -> Version.parse("1.2.3.."));
    }

    @Test
    public void constructor_negativeValue_throwsException() {
        assertThrowsExactly(IllegalArgumentException.class, () -> new Version(0, -1, 0));
    }

    @Test
    public void parse_toStringParse_roundtrip() {
        Version v = new Version(1, 2, 3);
        assertEquals(v, Version.parse(v.toString()));
    }
}

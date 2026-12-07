package com.acme.conveyor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

public class VersionTest {

    @ParameterizedTest(name = "{0} parses to {1}.{2}.{3}")
    @CsvSource({"0.0.0, 0, 0, 0", "0.1.1, 0, 1, 1", "10.20.30, 10, 20, 30", "1.0.0, 1, 0, 0", "2147483647.0.0, 2147483647, 0, 0"})
    void parse_validString_returnsVersion(String text, int major, int minor, int patch) {
        assertEquals(new Version(major, minor, patch), Version.parse(text));
    }

    @Test
    void toString_returnsDottedNumbers() {
        assertEquals("1.2.3", new Version(1, 2, 3).toString());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"1.0", "01.0.0", "+1.0.3", "0.-1.0", "1.2.3..", "1.2.3.", "a.b.c", "1.2.3.4", "2147483648.0.0"})
    void parse_badString_throwsException(String version) {
        assertThrowsExactly(IllegalArgumentException.class, () -> Version.parse(version));
    }
/*
    @Test
    void parse_missingPatchInString_throwsException() {
        assertThrowsExactly(IllegalArgumentException.class, () -> Version.parse("1.0"));
    }

    @Test
    void parse_stringWithLeadingZero_throwsException() {
        assertThrowsExactly(IllegalArgumentException.class, () -> Version.parse("01.0.0"));
    }

    @Test
    void parse_stringWithPositiveSign_throwsException() {
        assertThrowsExactly(IllegalArgumentException.class, () -> Version.parse("+1.0.3"));
    }

    @Test
    void parse_negativeValue_throwsException() {
        assertThrowsExactly(IllegalArgumentException.class, () -> Version.parse("0.-1.0"));
    }

    @Test
    void parse_trailingDots_throwsException() {
        assertThrowsExactly(IllegalArgumentException.class, () -> Version.parse("1.2.3.."));
    }
*/
    @Test
    void constructor_negativeValue_throwsException() {
        assertThrowsExactly(IllegalArgumentException.class, () -> new Version(0, -1, 0));
    }

    @Test
    void toStringThenParse_returnsSameVersion() {
        Version v = new Version(1, 2, 3);
        assertEquals(v, Version.parse(v.toString()));
    }
}

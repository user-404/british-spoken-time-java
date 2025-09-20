package org.example.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BritishSpokenTimeTest {

    @Test
    void testExactHours() {
        assertEquals("one o'clock", BritishSpokenTime.toBritishSpokenForm("01:00"));
        assertEquals("noon", BritishSpokenTime.toBritishSpokenForm("12:00"));
        assertEquals("midnight", BritishSpokenTime.toBritishSpokenForm("00:00"));
    }
}

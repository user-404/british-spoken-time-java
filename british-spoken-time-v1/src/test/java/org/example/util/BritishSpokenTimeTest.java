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

    @Test
    void testPastMinutes() {
        assertEquals("five past two", BritishSpokenTime.toBritishSpokenForm("02:05"));
        assertEquals("ten past three", BritishSpokenTime.toBritishSpokenForm("03:10"));
        assertEquals("quarter past four", BritishSpokenTime.toBritishSpokenForm("04:15"));
        assertEquals("twenty past five", BritishSpokenTime.toBritishSpokenForm("05:20"));
        assertEquals("twenty-five past six", BritishSpokenTime.toBritishSpokenForm("06:25"));
        assertEquals("half past seven", BritishSpokenTime.toBritishSpokenForm("07:30"));
    }

    @Test
    void testToMinutes() {
        assertEquals("twenty-five to eight", BritishSpokenTime.toBritishSpokenForm("07:35"));
        assertEquals("twenty to nine", BritishSpokenTime.toBritishSpokenForm("08:40"));
        assertEquals("quarter to ten", BritishSpokenTime.toBritishSpokenForm("09:45"));
        assertEquals("ten to eleven", BritishSpokenTime.toBritishSpokenForm("10:50"));
        assertEquals("five to twelve", BritishSpokenTime.toBritishSpokenForm("11:55"));
    }

    @Test
    void testDigitalMinutes() {
        assertEquals("six thirty-two", BritishSpokenTime.toBritishSpokenForm("06:32"));
        assertEquals("ten forty-seven", BritishSpokenTime.toBritishSpokenForm("10:47"));
    }

}

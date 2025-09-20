package org.example.util;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class BritishSpokenTime {

    private BritishSpokenTime(){

    }

    private static final Map<Integer, String> numberToWords = new HashMap<>();
    private static final Logger logger = Logger.getLogger(BritishSpokenTime.class.getName());

    static {
        numberToWords.put(0, "o'clock");
        numberToWords.put(1, "one");
        numberToWords.put(2, "two");
        numberToWords.put(3, "three");
        numberToWords.put(4, "four");
        numberToWords.put(5, "five");
        numberToWords.put(6, "six");
        numberToWords.put(7, "seven");
        numberToWords.put(8, "eight");
        numberToWords.put(9, "nine");
        numberToWords.put(10, "ten");
        numberToWords.put(11, "eleven");
        numberToWords.put(12, "twelve");
        numberToWords.put(13, "thirteen");
        numberToWords.put(14, "fourteen");
        numberToWords.put(15, "quarter");
        numberToWords.put(16, "sixteen");
        numberToWords.put(17, "seventeen");
        numberToWords.put(18, "eighteen");
        numberToWords.put(19, "nineteen");
        numberToWords.put(20, "twenty");
        numberToWords.put(21, "twenty-one");
        numberToWords.put(22, "twenty-two");
        numberToWords.put(23, "twenty-three");
        numberToWords.put(24, "twenty-four");
        numberToWords.put(25, "twenty-five");
        numberToWords.put(26, "twenty-six");
        numberToWords.put(27, "twenty-seven");
        numberToWords.put(28, "twenty-eight");
        numberToWords.put(29, "twenty-nine");
        numberToWords.put(30, "half");
    }

    public static String toBritishSpokenForm(String timeStr) {
        LocalTime time = LocalTime.parse(timeStr, DateTimeFormatter.ofPattern("HH:mm"));
        int hour = time.getHour();
        int minute = time.getMinute();
//        logger.info("given time: {hour} -> "+hour+ " {minute} -> "+minute);

        if (hour == 0 && minute == 0) return "midnight";
        if (hour == 12 && minute == 0) return "noon";

        String hourWord = numberToWords.get((hour % 12 == 0) ? 12 : hour % 12);
        String nextHourWord = numberToWords.get(((hour + 1) % 12 == 0) ? 12 : (hour + 1) % 12);
//        logger.info("{hour in word} -> "+hourWord+ " {nextHour in word} -> "+nextHourWord);

        if (minute == 0) {
            return hourWord + " o'clock";
        } if (minute == 15 || minute == 30 || minute == 5 || minute == 10 || minute == 20 || minute == 25) {
            return numberToWords.get(minute) + " past " + hourWord;
        } if (minute == 35 || minute == 40 || minute == 45 || minute == 50 || minute == 55) {
            int remaining = 60 - minute;
            if (remaining == 15) {
                return "quarter to " + nextHourWord;
            }
            else {
                return numberToWords.get(remaining) + " to " + nextHourWord;
            }
        }

        return hourWord + " " + getDigitalMinute(minute);
    }

    private static String getDigitalMinute(int minute) {
        if (minute < 20) {
            return numberToWords.get(minute);
        }
        int tens = minute / 10;
        int ones = minute % 10;
        String tensWord;
        switch (tens) {
            case 2 -> tensWord = "twenty";
            case 3 -> tensWord = "thirty";
            case 4 -> tensWord = "forty";
            case 5 -> tensWord = "fifty";
            default -> tensWord = "";
        }
        return ones == 0 ? tensWord : tensWord + "-" + numberToWords.get(ones);
    }
}




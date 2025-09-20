package org.example;

import org.example.util.BritishSpokenTime;

import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        if (args.length == 0) {
            logger.info("Please provide time(s) in HH:mm format as command line arguments.");
            logger.info("Example: java -jar british-spoken-time.jar 01:00 14:15 22:32");
            return;
        }

        for (String timeStr : args) {
            try {
                String spokeTime = BritishSpokenTime.toBritishSpokenForm(timeStr);
                logger.info(timeStr + " -> " + spokeTime);

            } catch (Exception e) {
                logger.warning(timeStr + " -> Invalid time format");
            }
        }

    }
}
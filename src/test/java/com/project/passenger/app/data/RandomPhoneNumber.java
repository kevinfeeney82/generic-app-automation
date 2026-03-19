package com.project.passenger.app.data;

import java.util.Random;

public class RandomPhoneNumber {
    public static String randomizePhoneNumber(String phoneNumber) {
        StringBuilder sb = new StringBuilder(phoneNumber);
        Random rand = new Random();
        // Randomize wxyz
        int wxyzStartIndex = phoneNumber.length() - 4;
        for (int i = wxyzStartIndex; i < phoneNumber.length(); i++) {
            char c = phoneNumber.charAt(i);
            if (Character.isDigit(c)) {
                sb.setCharAt(i, getRandomDigit(rand));
            }
        }
        return sb.toString();
    }

    public static String randomizePhoneNumber() {
        Random rand = new Random();
        int suffix;

        do {
            int firstDigit = rand.nextInt(5);        // 0-4
            int secondDigit = rand.nextInt(10);      // 0-9
            int thirdDigit = rand.nextInt(10);       // 0-9
            suffix = firstDigit * 100 + secondDigit * 10 + thirdDigit;
        } while (suffix <= 10);  // Regenerate if 0-10

        return String.format("5005550%03d", suffix);
    }

    public static String extendedRandomizePhoneNumber(String phoneNumber) {
        String[] prefixes = {/*"659", "656", "657",*/ "757"};
        Random rand = new Random();

        // Pick a random prefix
        String randomPrefix = prefixes[rand.nextInt(prefixes.length)];

        StringBuilder sb = new StringBuilder(phoneNumber);
        // Replace first 3 digits with the random prefix
        for (int i = 0; i < 3; i++) {
            sb.setCharAt(i, randomPrefix.charAt(i));
        }

        // Randomize last 4 digits (wxyz)
        int wxyzStartIndex = phoneNumber.length() - 4;
        for (int i = wxyzStartIndex; i < phoneNumber.length(); i++) {
            char c = phoneNumber.charAt(i);
            if (Character.isDigit(c)) {
                sb.setCharAt(i, getRandomDigit(rand));
            }
        }

        return sb.toString();
    }


    public static String generateLoginCode(String phoneNumber) {
        String loginCode = phoneNumber.substring(phoneNumber.length() - 3);
        return loginCode + loginCode;
    }

    public static char getRandomDigit(Random rand) {
        return (char) (rand.nextInt(10) + '0');
    }
}

package com.project.passenger.app.data;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Random;

public class TestData {
//    public final static double LOCATION_LATITUDE = 45.48350057296275;//montreal
//    public final static double LOCATION_LONGITUDE = -73.57436681012436;

    public final static double LOCATION_LATITUDE = 53.34945101240913;
    public final static double LOCATION_LONGITUDE = -6.260331199848795;

    public static HashMap<String, String> location() {
        HashMap<String, String> location = new HashMap<>();

        location.put("lat", Double.toString(LOCATION_LATITUDE));
        location.put("long", Double.toString(LOCATION_LONGITUDE));

        return location;
    }

    public static long epochTime() {
        return Instant.now().getEpochSecond();
    }

    public static String generateRandomString(int length) {
        String characters = "abcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        Random rand = new Random();

        for (int i = 0; i < length; i++) {
            int index = rand.nextInt(characters.length());
            sb.append(characters.charAt(index));
        }

        return sb.toString();
    }

    public static String todaysDate() {
        LocalDate today = LocalDate.now();
        DateTimeFormatter customFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String formattedDate = today.format(customFormat);
        System.out.println("Today's date in custom format: " + formattedDate);

        return formattedDate;
    }

    public static String todaysDate_yyyymmdd() {
        LocalDate today = LocalDate.now();
        DateTimeFormatter customFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = today.format(customFormat);
        System.out.println("Today's date in custom format: " + formattedDate);

        return formattedDate;
    }

    public static String currentTime() {
        LocalTime now = LocalTime.now(); // Get the current time
        DateTimeFormatter customFormat = DateTimeFormatter.ofPattern("HH:mm:ss"); // Define the format
        String formattedTime = now.format(customFormat); // Format the time
        System.out.println("Current time in custom format: " + formattedTime);

        return formattedTime;
    }
}
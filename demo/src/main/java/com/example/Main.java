package com.example;

import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int langChoice;
        String language;
        String country;
        Locale local;
        ResourceBundle r;

        // Check if running in interactive mode
        if (System.console() != null && sc.hasNextInt()) {
            System.out.println("Select your preferred language:");
            System.out.println("1. English");
            System.out.println("2. Finnish");
            System.out.println("3. Japanese");
            System.out.println("4. Swedish");
            langChoice = sc.nextInt();
        } else {
            // Default to English if no interactive input available
            System.out.println("Running in non-interactive mode. Using English as default language.");
            langChoice = 1;
        }

        switch (langChoice) {
            case 1:
                language = "en";
                country = "US";
                break;
            case 2:
                language = "fi";
                country = "FI";
                break;
            case 3:
                language = "ja";
                country = "JP";
                break;
            case 4:
                language = "sv";
                country = "SE";
                break;
            default:
                language = "en";
                country = "US";
                break;
        }
        
        local = new Locale(language, country);
        r = ResourceBundle.getBundle("MessagesBundle", local);

        int numberOfItems = 2; // Default value
        int quantity = 0;
        int price = 0;
        int totalPrice = 0;

        if (System.console() != null && sc.hasNextInt()) {
            System.out.println(r.getString("enterNumberItems"));
            numberOfItems = sc.nextInt();
        } else {
            System.out.println("Using default: 2 items");
        }

        for (int i = 0; i < numberOfItems; i++) {
            if (System.console() != null && sc.hasNextInt()) {
                System.out.println(r.getString("priceOfItems") + " " + (i + 1));
                price = sc.nextInt();
                System.out.println(r.getString("quantityOfItems") + " " + (i + 1));
                quantity = sc.nextInt();
            } else {
                // Default values for non-interactive mode
                price = 10 + i * 5; // Default prices: 10, 15, etc.
                quantity = 2; // Default quantity
                System.out.println("Item " + (i + 1) + ": price=" + price + ", quantity=" + quantity);
            }
            totalPrice += quantity * price;
        }

        System.out.println(r.getString("totalCost") + " " + totalPrice);
        sc.close();
    }
}
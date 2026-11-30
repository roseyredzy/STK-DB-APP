package view;

import java.math.BigDecimal;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

import java.util.Scanner;

public abstract class BaseView {
    protected static final Scanner sc = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter
        .ofPattern("uuuu-MM-dd").withResolverStyle(ResolverStyle.STRICT);

    public void showMsg(String msg) {
        System.out.println(msg);
    }

    // first arg would b like [ERROR] and second is the message
    public void showMsg(String announcer, String msg) {
        System.out.println("[" + announcer + "]: " + msg);
    }

    public void showHeader(String title) {
        System.out.println("\n=========================================+-. . .");
        System.out.println(title.toUpperCase());
        System.out.println("=========================================+-. . .");
    }

    public boolean promptConfirmation(String message) {
        System.out.print(message + " (y/n): ");
        String input = sc.nextLine().trim().toLowerCase();
        return input.equals("y") || input.equals("yes");
    }
    
    protected int promptInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                showMsg("ERROR", "Enter a valid whole number.");
            }
        }
    }

    protected String promptString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            showMsg("ERROR", "Input cannot be empty.");
        }
    }

    protected BigDecimal promptDecimal(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return new BigDecimal(input);
            } catch (NumberFormatException e) {
                showMsg("ERROR", "Invalid decimal format. (Example: 100.00)");
            }
        }
    }

    protected LocalDate promptDate(String prompt) {
        while (true) {
            System.out.print(prompt + " (YYYY-MM-DD): ");
            String input = sc.nextLine().trim();
            try {
                return LocalDate.parse(input, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                showMsg("ERROR:", "Please use YYYY-MM-DD format (Example: 2026-12-25).");
            }
        }
    }

}

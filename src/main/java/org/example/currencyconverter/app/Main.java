package org.example.currencyconverter.app;

import java.util.Scanner;
import org.example.currencyconverter.service.CurrencyConvertService;
import org.example.currencyconverter.service.ExchangeRateService;
import org.example.currencyconverter.exceptions.APIException;

public class Main {
    public static void main(String[] args) {
        try (Scanner scan = new Scanner(System.in)) {
            CurrencyConvertService currencyConvertService = new CurrencyConvertService();
            ExchangeRateService exchangeRateService = new ExchangeRateService();
            int choice;

            do {
                System.out.println("""
                        1. Convert Currency
                        2. Get Exchange Rate
                        3. Exit
                        """);
                System.out.print("Enter your choice: ");
                while (!scan.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    scan.next();
                }
                choice = scan.nextInt();
                scan.nextLine();

                switch (choice) {
                    case 1 -> {
                        String fromCurrency = getCurrencyInput(scan, "Enter the from currency: ");
                        String toCurrency = getCurrencyInput(scan, "Enter the to currency: ");
                        System.out.print("Enter the amount: ");
                        while (!scan.hasNextDouble()) {
                            System.out.println("Invalid input. Please enter a valid amount.");
                            scan.next();
                        }
                        double amount = scan.nextDouble();
                        scan.nextLine();
                        if (amount <= 0) {
                            System.out.println("Amount must be greater than zero.");
                            continue;
                        }
                        try {
                            double convertedAmount = currencyConvertService.getConvertCurrency(fromCurrency, toCurrency, amount);
                            System.out.println("Converted Amount: " + convertedAmount);
                        } catch (APIException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                    case 2 -> {
                        String fromCurrency = getCurrencyInput(scan, "Enter the from currency: ");
                        String toCurrency = getCurrencyInput(scan, "Enter the to currency: ");
                        try {
                            double exchangeRate = exchangeRateService.getExchangeRate(fromCurrency, toCurrency);
                            System.out.println("Exchange Rate: " + exchangeRate);
                        } catch (APIException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                    case 3 -> System.out.println("Thank you for using the Currency Converter!");
                    default -> System.out.println("Invalid choice. Please select a valid option.");
                }
            } while (choice != 3);

        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }

    private static String getCurrencyInput(Scanner scan, String prompt) {
        System.out.print(prompt);
        return scan.nextLine().toUpperCase();
    }
}
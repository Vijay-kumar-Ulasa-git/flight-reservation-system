package com.example.flight;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        FlightService flightService = new FlightService();
        seedFlights(flightService);

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    searchFlights(flightService);
                    break;
                case "2":
                    bookFlight(flightService);
                    break;
                case "3":
                    viewReservations(flightService);
                    break;
                case "4":
                    running = false;
                    System.out.println("Exiting. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Flight Reservation System ---");
        System.out.println("1. Search for flights");
        System.out.println("2. Book a flight");
        System.out.println("3. View my reservations");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void seedFlights(FlightService flightService) {
        flightService.addFlight(new Flight("F100", "Paris",
                LocalDateTime.of(LocalDate.now().plusDays(1), LocalTime.of(10, 0)), 50));
        flightService.addFlight(new Flight("F101", "Paris",
                LocalDateTime.of(LocalDate.now().plusDays(1), LocalTime.of(15, 30)), 30));
        flightService.addFlight(new Flight("F200", "London",
                LocalDateTime.of(LocalDate.now().plusDays(2), LocalTime.of(9, 0)), 20));
    }

    private static void searchFlights(FlightService flightService) {
        System.out.print("Enter destination: ");
        String destination = scanner.nextLine();

        System.out.print("Enter date (YYYY-MM-DD): ");
        String dateInput = scanner.nextLine();
        LocalDate date = LocalDate.parse(dateInput);

        List<Flight> flights = flightService.searchFlights(destination, date);
        if (flights.isEmpty()) {
            System.out.println("No flights found.");
        } else {
            System.out.println("Available flights:");
            for (int i = 0; i < flights.size(); i++) {
                System.out.println((i + 1) + ". " + flights.get(i));
            }
        }
    }

    private static void bookFlight(FlightService flightService) {
        System.out.print("Enter your name: ");
        String customerName = scanner.nextLine();

        System.out.print("Enter destination: ");
        String destination = scanner.nextLine();

        System.out.print("Enter date (YYYY-MM-DD): ");
        String dateInput = scanner.nextLine();
        LocalDate date = LocalDate.parse(dateInput);

        List<Flight> flights = flightService.searchFlights(destination, date);
        if (flights.isEmpty()) {
            System.out.println("No flights available for that destination and date.");
            return;
        }

        System.out.println("Available flights:");
        for (int i = 0; i < flights.size(); i++) {
            System.out.println((i + 1) + ". " + flights.get(i));
        }

        System.out.print("Select flight number from the list: ");
        int flightChoice = Integer.parseInt(scanner.nextLine());
        if (flightChoice < 1 || flightChoice > flights.size()) {
            System.out.println("Invalid flight selection.");
            return;
        }

        Flight selectedFlight = flights.get(flightChoice - 1);

        System.out.print("Enter number of seats to book: ");
        int seats = Integer.parseInt(scanner.nextLine());

        try {
            Reservation reservation = flightService.bookFlight(customerName, selectedFlight, seats);
            System.out.println("Booking successful: " + reservation);
        } catch (IllegalArgumentException e) {
            System.out.println("Booking failed: " + e.getMessage());
        }
    }

    private static void viewReservations(FlightService flightService) {
        System.out.print("Enter your name: ");
        String customerName = scanner.nextLine();

        List<Reservation> reservations = flightService.getReservationsForCustomer(customerName);
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
        } else {
            System.out.println("Your reservations:");
            reservations.forEach(System.out::println);
        }
    }
}

package com.dinar;

import com.dinar.booking.CarBooking;
import com.dinar.booking.CarBookingService;
import com.dinar.car.Car;
import com.dinar.user.User;
import com.dinar.user.UserService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        CarBookingService carBooking = new CarBookingService();
        UserService userService = new UserService();

        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n1 - Book Car\n2 - Delete Booking\n3 - View All User Booked Cars"
                        + "\n4 - View All Bookings\n5 - View Available Cars"
                        + "\n6 - View Available Electric Cars\n7 - View All Users\n8 - Exit");
                try {
                    String choice = input.nextLine().trim();
                    switch (choice) {
                        case "1":
                            System.out.print("userId : ");
                            UUID userId = UUID.fromString(input.nextLine().trim());
                            System.out.print("carId : ");
                            UUID carId = UUID.fromString(input.nextLine().trim());
                            System.out.print("startDate : ");
                            LocalDate startDate = LocalDate.parse(input.nextLine().trim());
                            System.out.print("endDate : ");
                            LocalDate endDate = LocalDate.parse(input.nextLine().trim());
                            CarBooking saved = carBooking.bookCar(userId, carId, startDate, endDate);

                            if (saved != null) {
                                System.out.println("Booked: " + saved.getUuid() + "  Total: " + saved.getPrice());
                            }
                            break;

                        case "2":
                            String cancelled = carBooking.CancelCarBookingById(input.nextLine().trim());
                            if (cancelled != null) {
                                System.out.println("Cancelled booking " + cancelled);
                            }
                            break;
                        case "3":
                            System.out.print("Enter the Id : ");
                            String id = input.nextLine().trim();
                            for (CarBooking carBooking1 : carBooking.getCarBookingsByUserId(id)){
                                System.out.println(carBooking1.getCar().getBrand());
                            }
                            break;
                        case "4":
                            for (CarBooking carBooking1 : carBooking.getAllCarBookings())
                            {
                                System.out.println(carBooking1);
                            }
                            break;
                        case "5":
                            for (Car car : carBooking.getAllAvailableCars())
                            {
                                System.out.println(car.getBrand());
                            }
                            break;
                        case "6":
                            for (Car car : carBooking.getAllAvailableElectricCars())
                            {
                                System.out.println(car.getBrand());
                            }
                            break;
                        case "7":
                            for (User user : userService.getAllUsers()){
                                System.out.println(user.getName());
                            }
                            break;
                        case "8":
                            return;
                        default:
                            System.out.println("Choose a number from 1 to 8.");
                    }
                } catch (DateTimeParseException | IllegalArgumentException invalidInput) {
                    System.out.println("Check the ID and rental dates.");
                } catch (java.util.NoSuchElementException endOfInput) {
                    return;
                }
            }
        }
    }
}

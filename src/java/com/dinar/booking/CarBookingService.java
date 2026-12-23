package com.dinar.booking;

import com.dinar.car.Car;
import com.dinar.car.CarService;
import com.dinar.user.UserService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.UUID;

public class CarBookingService {

    private CarBookingDao carBookingDao;
    private CarService carService;
    private UserService userService;

    public CarBookingService() {
        carBookingDao = new CarBookingDao();
        carService = new CarService();
        userService = new UserService();
    }

    public boolean isCarAvailable(String carId)
    {
        for (CarBooking carBooking : carBookingDao.getCarBookings()) {
            if (carBooking == null) {
                continue;
            }
            if (carBooking.getCar().getUuid().toString().equals(carId) && carBooking.getBookingStatus().equals(BookingStatus.ACTIVE)) {
                return false;
            }
        }
        return true;
    }

    public Car[] getAllAvailableElectricCars() {
        int count = 0;
        Car[] cars = new Car[carService.getAllCars().length];
        for (Car car : carService.getAllCars()) {
            if (car.isElectric() && isCarAvailable(car.getUuid().toString())) {
                cars[count] = car;
                count++;
            }
        }
        return Arrays.copyOf(cars, count);
    }

    public Car[] getAllAvailableCars()
    {
        int count = 0;
        var cars = carService.getAllCars();
        Car[] availableCars = new Car[cars.length];
        for (Car car : cars)
        {
            if (isCarAvailable(car.getUuid().toString()))
            {
                availableCars[count] = car;
                count++;
            }
        }
        return Arrays.copyOf(availableCars, count);
    }


    public CarBooking[] getAllCarBookings()
    {
        return carBookingDao.getCarBookings();
    }

    public CarBooking[] getCarBookingsByUserId(String id)
    {
        int count = 0;

        CarBooking[] cars = new CarBooking[carBookingDao.getCarBookings().length];

        for (CarBooking carBooking : carBookingDao.getCarBookings()) {
            if (carBooking == null) {
                continue;
            }

            if (carBooking.getUser().getUuid().toString().equals(id) && carBooking.getBookingStatus().equals(BookingStatus.ACTIVE)) {
                cars[count] = carBooking;
                count++;
            }
        }
        return Arrays.copyOf(cars, count);
    }

    public String CancelCarBookingById(String id) {
        var carBooking = carBookingDao.getCarBookingById(id);
        if (carBooking == null) {
            System.out.println("CarBooking Not Found");
            return null;
        }
        carBooking.setBookingStatus(BookingStatus.CANCELLED);
        return carBooking.getUuid().toString();
    }

    public CarBooking bookCar(UUID userId, UUID carId, LocalDate startDate, LocalDate endDate) {
        var car = carService.getCarById(carId.toString());
        var user = userService.getUserById(userId.toString());
        if (user == null) {
            System.out.println("User Not Found");
            return null;
        }
        if (car == null) {
            System.out.println("Car Not Found");
            return null;
        }

        if (startDate.isBefore(LocalDate.now()) || !endDate.isAfter(startDate)) {
            throw new IllegalArgumentException();
        }

        if (!isCarAvailable(carId.toString()))
        {
            System.out.println("the car is not available");
            return null;
        }


        long numberOfDays = ChronoUnit.DAYS.between(startDate, endDate);
        BigDecimal price = BigDecimal.valueOf(numberOfDays).multiply(car.getRentalPricePerDay());
        var carBooking = new CarBooking(car, user, BookingStatus.ACTIVE, price, startDate, endDate, LocalDateTime.now());
        return carBookingDao.save(carBooking);
    }
}
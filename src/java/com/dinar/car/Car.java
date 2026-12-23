package com.dinar.car;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class Car {
    private UUID uuid;
    private String regNumber;
    private BigDecimal RentalPricePerDay;
    private Brand brand;
    private boolean isElectric;

    public Car(UUID uuid, String registrationNumber, BigDecimal RentalPricePerDay, Brand brand, boolean isElectric) {
        this.uuid = uuid;
        this.regNumber = registrationNumber;
        this.RentalPricePerDay = RentalPricePerDay;
        this.brand = brand;
        this.isElectric = isElectric;
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getRegNumber() {
        return regNumber;
    }

    public BigDecimal getRentalPricePerDay() {
        return RentalPricePerDay;
    }

    public Brand getBrand() {
        return brand;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return isElectric == car.isElectric && Objects.equals(uuid, car.uuid) && Objects.equals(regNumber, car.regNumber) && Objects.equals(RentalPricePerDay, car.RentalPricePerDay) && brand == car.brand;
    }

    @Override
    public int hashCode() {
        return Objects.hash(uuid, regNumber, RentalPricePerDay, brand, isElectric);
    }

    @Override
    public String toString() {
        return "Car{" +
                "uuid=" + uuid +
                ", regNumber='" + regNumber + '\'' +
                ", RentalPricePerDay=" + RentalPricePerDay +
                ", brand=" + brand +
                ", isElectric=" + isElectric +
                '}';
    }

    public boolean isElectric() {
        return isElectric;
    }
}

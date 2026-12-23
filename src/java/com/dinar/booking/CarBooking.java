package com.dinar.booking;

import com.dinar.car.Car;
import com.dinar.user.User;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class CarBooking {
    private UUID uuid;
    private Car car;
    private User user;
    private BookingStatus bookingStatus;
    private BigDecimal price;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDateTime bookedAt;

    public CarBooking(Car car, User user, BookingStatus bookingStatus, BigDecimal price, LocalDate startDate, LocalDate endDate, LocalDateTime bookedAt) {
        this.uuid = UUID.randomUUID();
        this.car = car;
        this.user = user;
        this.bookingStatus = bookingStatus;
        this.price = price;
        this.startDate = startDate;
        this.endDate = endDate;
        this.bookedAt = bookedAt;
    }

    public Car getCar() {
        return car;
    }

    public User getUser() {
        return user;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }


    public UUID getUuid() {
        return uuid;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public LocalDateTime getBookedAt() {
        return bookedAt;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    @Override
    public String toString() {
        return "CarBooking{" +
                "uuid=" + uuid +
                ", car=" + car +
                ", user=" + user +
                ", bookingStatus=" + bookingStatus +
                ", price=" + price +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", bookedAt=" + bookedAt +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CarBooking that = (CarBooking) o;
        return Objects.equals(uuid, that.uuid) && Objects.equals(car, that.car) && Objects.equals(user, that.user) && bookingStatus == that.bookingStatus && Objects.equals(price, that.price) && Objects.equals(startDate, that.startDate) && Objects.equals(endDate, that.endDate) && Objects.equals(bookedAt, that.bookedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(uuid, car, user, bookingStatus, price, startDate, endDate, bookedAt);
    }
}

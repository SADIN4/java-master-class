package com.dinar.car;


import java.math.BigDecimal;
import java.util.UUID;

public class CarDao {
    private static final Car[] cars;

    static {
        cars = new Car[]{
                new Car(
                        UUID.fromString("a12b34c5-6789-4def-8123-456789abcdef"),
                        "ABC-123",
                        new BigDecimal("85.00"),
                        Brand.TESLA,
                        true
                ),
                new Car(
                        UUID.fromString("b23c45d6-7890-4abc-9234-567890abcdef"),
                        "DEF-456",
                        new BigDecimal("65.00"),
                        Brand.TOYOTA,
                        false
                ),
                new Car(
                        UUID.fromString("d45e67f8-9012-4cde-b456-789012abcdef"),
                        "JKL-321",
                        new BigDecimal("95.00"),
                        Brand.MERCEDES,
                        false
                ),
                new Car(
                        UUID.fromString("e56f78a9-0123-4def-8567-890123abcdef"),
                        "MNO-654",
                        new BigDecimal("75.00"),
                        Brand.AUDI,
                        true
                )
        };
    }

    public Car[] getAllCars()
    {
        return cars;
    }

    public Car getCarById(String id)
    {
        for (Car car : cars)
        {
            if (car.getUuid().toString().equals(id))
            {
                return car;
            }
        }
        return null;
    }
}

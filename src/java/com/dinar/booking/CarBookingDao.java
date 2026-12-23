package com.dinar.booking;


public class CarBookingDao {

    private static CarBooking[] carBookings;

    static
    {
        carBookings = new CarBooking[10];
    }


    public CarBooking[] getCarBookings()
    {
        return carBookings;
    }

    public CarBooking save(CarBooking carBooking)
    {
        for (int i=0; i < carBookings.length; i++)
        {
            if(carBookings[i] == null)
            {
                carBookings[i] = carBooking;
                return carBooking;
            }
        }
       return null;
    }

    public CarBooking getCarBookingById(String carBookingId)
    {
        for (CarBooking carBooking : carBookings)
        {
            if (carBooking == null)
            {
                continue;
            }
            if (carBooking.getUuid().toString().equals(carBookingId))
            {
                return carBooking;
            }
        }
        return null;
    }
}

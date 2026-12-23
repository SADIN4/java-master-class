package com.dinar.car;


public class CarService {

    private CarDao carDao;

    public CarService() {
        carDao = new CarDao();
    }

    public Car getCarById(String id) {
        return carDao.getCarById(id);
    }

    public Car[] getAllCars() {
        return carDao.getAllCars();
    }

}

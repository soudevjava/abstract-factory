package com.dev.abstractfactory;

import com.dev.abstractfactory.product.Car;
import com.dev.abstractfactory.product.MotorCycle;
import com.dev.abstractfactory.service.VehicleService;
import com.dev.abstractfactory.service.VehicleType;

public class Main {

    public static void main(String[] args) {
        VehicleService service = new VehicleService();

        for (VehicleType type : VehicleType.values()) {
            System.out.println("=== " + type + " ===");

            Car car = service.createCar(type);
            MotorCycle moto = service.createMotorCycle(type);

            car.drive();
            moto.ride();

            System.out.println();
        }
    }
}


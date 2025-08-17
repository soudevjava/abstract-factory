package com.dev.abstractfactory.factory;

import com.dev.abstractfactory.product.Car;
import com.dev.abstractfactory.product.MotorCycle;

public interface IVehicleFactory {
    Car createCar();
    MotorCycle createMotorCycle();
}

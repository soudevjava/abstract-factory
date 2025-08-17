package com.dev.abstractfactory.factory;

import com.dev.abstractfactory.product.Car;
import com.dev.abstractfactory.product.MotorCycle;
import com.dev.abstractfactory.product.car.CarElectric;
import com.dev.abstractfactory.product.motocycle.MotorCycleElectric;


public class ElectricVehicleFactory implements IVehicleFactory {
    @Override
    public Car createCar() {
        return new CarElectric();
    }

    @Override
    public MotorCycle createMotorCycle() {
        return new MotorCycleElectric();
    }
}

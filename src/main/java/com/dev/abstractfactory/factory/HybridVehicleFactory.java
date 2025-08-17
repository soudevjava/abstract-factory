package com.dev.abstractfactory.factory;

import com.dev.abstractfactory.product.Car;
import com.dev.abstractfactory.product.MotorCycle;
import com.dev.abstractfactory.product.car.CarHybrid;
import com.dev.abstractfactory.product.motocycle.MotorCycleHybrid;

public class HybridVehicleFactory implements IVehicleFactory {
    @Override
    public Car createCar() {
        return new CarHybrid();
    }

    @Override
    public MotorCycle createMotorCycle() {
        return new MotorCycleHybrid();
    }
}

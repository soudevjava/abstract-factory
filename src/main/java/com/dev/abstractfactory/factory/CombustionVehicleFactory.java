package com.dev.abstractfactory.factory;

import com.dev.abstractfactory.product.Car;
import com.dev.abstractfactory.product.car.CarCombustion;
import com.dev.abstractfactory.product.motocycle.MotorCycleCombustion;

public class CombustionVehicleFactory implements IVehicleFactory {
    @Override
    public Car createCar() {
        return new CarCombustion();
    }

    @Override
    public MotorCycleCombustion createMotorCycle() {
        return new MotorCycleCombustion();
    }
}

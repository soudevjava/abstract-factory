package com.dev.abstractfactory.service;

import com.dev.abstractfactory.factory.CombustionVehicleFactory;
import com.dev.abstractfactory.factory.ElectricVehicleFactory;
import com.dev.abstractfactory.factory.HybridVehicleFactory;
import com.dev.abstractfactory.factory.IVehicleFactory;
import com.dev.abstractfactory.product.Car;
import com.dev.abstractfactory.product.MotorCycle;

import java.util.EnumMap;
import java.util.Map;

public class VehicleService {

    private final Map<VehicleType, IVehicleFactory> factories = new EnumMap<>(VehicleType.class);

    public VehicleService() {
        factories.put(VehicleType.COMBUSTION, new CombustionVehicleFactory());
        factories.put(VehicleType.HYBRID,     new HybridVehicleFactory());
        factories.put(VehicleType.ELECTRIC,   new ElectricVehicleFactory());
    }

    public Car createCar(VehicleType type) {
        return factories.get(type).createCar();
    }

    public MotorCycle createMotorCycle(VehicleType type) {
        return factories.get(type).createMotorCycle();
    }
}

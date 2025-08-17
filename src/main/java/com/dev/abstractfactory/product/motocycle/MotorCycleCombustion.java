package com.dev.abstractfactory.product.motocycle;

import com.dev.abstractfactory.product.MotorCycle;

public class MotorCycleCombustion implements MotorCycle {
    @Override
    public void ride() {
        System.out.println("Pilotando moto a combustão 🔥");
    }
}

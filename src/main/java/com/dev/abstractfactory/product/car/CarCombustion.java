package com.dev.abstractfactory.product.car;

import com.dev.abstractfactory.product.Car;

public class CarCombustion implements Car {
    @Override
    public void drive() {
        System.out.println("Dirigindo carro a combustão 🔥");
    }
}

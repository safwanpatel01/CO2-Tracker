package com.safwan.emissions;

public class EmissionCalculator {

    public double calculateForTransport(TransportType transport, double distance) {
        return transport.getCo2Emission() * distance;
    }

    public double calculateForCar(CarModel car, double distance) {
        return car.getCo2Emission() * distance;
    }
}
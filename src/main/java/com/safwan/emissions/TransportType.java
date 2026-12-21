package com.safwan.emissions;

public enum TransportType {
    FOOT(0.0),
    BICYCLE(0.0),
    BUS(68.0),
    TRAIN(14.0),
    PLANE(255.0);

    private final double co2Emission;

    TransportType(double co2Emission) {
        this.co2Emission = co2Emission;
    }

    public double getCo2Emission() {
        return co2Emission;
    }
}
package com.safwan.emissions;

public enum CarModel {
    VW_GOLF("VW Golf", 125.0),
    VW_POLO("VW Polo", 121.0),
    OPEL_CORSA("Opel Corsa", 105.0),
    OPEL_ASTRA("Opel Astra", 126.0),
    SKODA_FABIA("Skoda Fabia", 118.0),
    FORD_FIESTA("Ford Fiesta", 123.0),
    AUDI_A3("Audi A3", 125.0),
    BMW_1_SERIES("BMW 1 Series", 132.0),
    FIAT_500("Fiat 500 (Electric)", 0.0),
    TOYOTA_YARIS("Toyota Yaris Hybrid", 86.0);

    private final String modelName;
    private final double co2Emission;

    CarModel(String modelName, double co2Emission) {
        this.modelName = modelName;
        this.co2Emission = co2Emission;
    }

    public String getModelName() {
        return modelName;
    }

    public double getCo2Emission() {
        return co2Emission;
    }
}
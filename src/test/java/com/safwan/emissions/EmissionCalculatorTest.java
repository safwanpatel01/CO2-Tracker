package com.safwan.emissions;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EmissionCalculatorTest {

    private final EmissionCalculator calculator = new EmissionCalculator();

    @Test
    void calculateForBus() {
        assertEquals(680.0, calculator.calculateForTransport(TransportType.BUS, 10.0), 0.0001);
    }

    @Test
    void calculateForTrain() {
        assertEquals(1400.0, calculator.calculateForTransport(TransportType.TRAIN, 100.0), 0.0001);
    }

    @Test
    void calculateForPlane() {
        assertEquals(25500.0, calculator.calculateForTransport(TransportType.PLANE, 100.0), 0.0001);
    }

    @Test
    void calculateForZeroEmissionTransport() {
        assertEquals(0.0, calculator.calculateForTransport(TransportType.FOOT, 5.0), 0.0001);
        assertEquals(0.0, calculator.calculateForTransport(TransportType.BICYCLE, 20.0), 0.0001);
    }

    @Test
    void calculateForVwGolf() {
        assertEquals(12500.0, calculator.calculateForCar(CarModel.VW_GOLF, 100.0), 0.0001);
    }

    @Test
    void calculateForHybridAndElectricCar() {
        assertEquals(8600.0, calculator.calculateForCar(CarModel.TOYOTA_YARIS, 100.0), 0.0001);
        assertEquals(0.0, calculator.calculateForCar(CarModel.FIAT_500, 100.0), 0.0001);
    }

    @Test
    void calculateWithZeroDistance() {
        assertEquals(0.0, calculator.calculateForTransport(TransportType.BUS, 0.0), 0.0001);
        assertEquals(0.0, calculator.calculateForCar(CarModel.VW_GOLF, 0.0), 0.0001);
    }
}
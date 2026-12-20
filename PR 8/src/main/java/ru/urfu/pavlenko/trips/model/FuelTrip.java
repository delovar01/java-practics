package ru.urfu.pavlenko.trips.model;

import ru.urfu.pavlenko.trips.exception.InvalidTripException;

import java.util.Objects;

public class FuelTrip extends Trip {
    private double fuelConsumption;
    private Fuel fuel;

    public FuelTrip(double distance, RoadType road, double fuelConsumption, Fuel fuel) {
        super(distance, road);

        if (!(fuelConsumption > 0)) {
            throw new InvalidTripException("Расход должен быть положительным, а получено " + fuelConsumption);
        }

        this.fuelConsumption = fuelConsumption;
        this.fuel = fuel;
    }

    @Override
    public double calculateCost() {
        return getDistance() * fuelConsumption * getRoad().getCoefficient() * fuel.price() / 100;
    }

    @Override
    public String[] toCsv() {
        return new String[]{"FUEL", getRoad().name(), getDistance() + "", fuelConsumption + "", fuel.name(), fuel.price() + ""};
    }

    @Override
    public String toString() {
        return "Поездка на бензине: " + super.toString() +
                ", Расход бензина: " + fuelConsumption +
                ", Топливо: " + fuel.name();
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;

        FuelTrip trip = (FuelTrip) o;
        return fuelConsumption == trip.fuelConsumption &&
                fuel.equals(trip.fuel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), fuelConsumption, fuel);
    }
}

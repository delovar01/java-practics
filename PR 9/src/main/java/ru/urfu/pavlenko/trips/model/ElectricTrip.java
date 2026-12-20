package ru.urfu.pavlenko.trips.model;

import ru.urfu.pavlenko.trips.exception.InvalidTripException;

import java.util.Objects;

public class ElectricTrip extends Trip {
    private double energyConsumption;
    private double electricityPrice;

    public ElectricTrip(double distance, RoadType road, double energyConsumption, double electricityPrice) {
        super(distance, road);

        if (!(energyConsumption > 0) || !(electricityPrice > 0)) {
            throw new InvalidTripException("Расход и цена должны быть положительными");
        }

        this.energyConsumption = energyConsumption;
        this.electricityPrice = electricityPrice;
    }

    @Override
    public double calculateCost() {
        return getDistance() * energyConsumption * getRoad().getCoefficient() * electricityPrice / 100;
    }

    @Override
    public String[] toCsv() {
        return new String[]{"ELECTRIC", getRoad().name(), getDistance() + "", energyConsumption + "", "", electricityPrice + ""};
    }

    @Override
    public String toString() {
        return "Поездка на электричестве: " + super.toString() +
                ", Расход электричества: " + energyConsumption +
                ", Цена кВ*ч: " + electricityPrice;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;

        ElectricTrip trip = (ElectricTrip) o;
        return energyConsumption == trip.energyConsumption &&
                electricityPrice == trip.electricityPrice;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), energyConsumption, electricityPrice);
    }
}

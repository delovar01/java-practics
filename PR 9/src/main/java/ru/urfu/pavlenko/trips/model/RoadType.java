package ru.urfu.pavlenko.trips.model;

public enum RoadType {
    CITY(1.3),
    HIGHWAY(0.9),
    MIXED(1.0);

    private double coefficient;

    RoadType(double coefficient) {
        this.coefficient = coefficient;
    }

    public double getCoefficient() {
        return coefficient;
    }
}

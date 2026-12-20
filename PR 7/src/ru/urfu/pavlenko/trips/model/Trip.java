package ru.urfu.pavlenko.trips.model;

import ru.urfu.pavlenko.trips.exception.InvalidTripException;

public abstract class Trip implements Comparable<Trip> {
    private double distance;
    private RoadType road;

    public Trip(double distance, RoadType road) {
        if (distance <= 0) {
            throw new InvalidTripException("Дистанция должна быть положительна, а получено " + distance);
        }
        this.distance = distance;
        this.road = road;
    }

    public double getDistance() {
        return distance;
    }

    public RoadType getRoad() {
        return road;
    }

    public abstract double calculateCost();

    @Override
    public int compareTo(Trip other) {
        return Double.compare(calculateCost(), other.calculateCost());
    }

    @Override
    public String toString() {
        return "Дистанция: " + distance +
                ", Дорога: " + road +
                ", Стоимость поездки: " + calculateCost();
    }
}

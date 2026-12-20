package ru.urfu.pavlenko.trips.model;

import ru.urfu.pavlenko.trips.exception.InvalidTripException;

import java.util.Objects;

public abstract class Trip implements Comparable<Trip> {
    public static final double MAX_DISTANCE = 20000;

    private double distance;
    private RoadType road;

    public Trip(double distance, RoadType road) {
        if (!(distance > 0)) {
            throw new InvalidTripException("Дистанция должна быть положительна, а получено " + distance);
        }
        if (distance > MAX_DISTANCE) {
            throw new InvalidTripException("Дистанция не может быть больше " + MAX_DISTANCE);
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

    public abstract String[] toCsv();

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Trip trip = (Trip) o;
        return distance == trip.distance && road == trip.road;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), distance, road);
    }
}

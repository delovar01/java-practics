package ru.urfu.pavlenko.trips.model;

public record Fuel(String name, double price) implements Comparable<Fuel> {
    public Fuel {
        if (!(price > 0)) {
            throw new IllegalArgumentException("Цена топлива должна быть положительна");
        }
    }

    @Override
    public int compareTo(Fuel other) {
        return Double.compare(price, other.price);
    }
}

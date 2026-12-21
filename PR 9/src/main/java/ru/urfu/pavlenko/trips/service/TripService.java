package ru.urfu.pavlenko.trips.service;

import ru.urfu.pavlenko.trips.model.Fuel;
import ru.urfu.pavlenko.trips.model.FuelTrip;
import ru.urfu.pavlenko.trips.model.RoadType;
import ru.urfu.pavlenko.trips.model.Trip;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TripService {
    private List<Trip> trips = new ArrayList<>();

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }

    public List<Trip> getTrips() {
        return trips;
    }

    public int size() {
        return trips.size();
    }

    public void add(Trip trip) {
        trips.add(trip);
    }

    public Trip remove(int number) {
        return trips.remove(number - 1);
    }

    public List<Trip> sortedTrips() {
        List<Trip> copy = new ArrayList<>(trips);
        Collections.sort(copy);
        return copy;
    }

    public double totalCost() {
        double sum = 0;
        for (Trip trip : trips) {
            sum += trip.calculateCost();
        }
        return sum;
    }

    public int countByRoad(RoadType road) {
        int count = 0;
        for (Trip trip : trips) {
            if (trip.getRoad() == road) {
                count++;
            }
        }
        return count;
    }

    public double costByRoad(RoadType road) {
        double sum = 0;
        for (Trip trip : trips) {
            if (trip.getRoad() == road) {
                sum += trip.calculateCost();
            }
        }
        return sum;
    }

    public Fuel cheapestFuel() {
        List<Fuel> fuels = new ArrayList<>();
        for (Trip trip : trips) {
            if (trip instanceof FuelTrip) {
                fuels.add(((FuelTrip) trip).getFuel());
            }
        }

        if (fuels.isEmpty()) {
            return null;
        }

        Collections.sort(fuels);
        return fuels.get(0);
    }
}

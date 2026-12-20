package ru.urfu.pavlenko.trips.service;

import ru.urfu.pavlenko.trips.exception.InvalidTripException;
import ru.urfu.pavlenko.trips.exception.TripParseException;
import ru.urfu.pavlenko.trips.model.ElectricTrip;
import ru.urfu.pavlenko.trips.model.Fuel;
import ru.urfu.pavlenko.trips.model.FuelTrip;
import ru.urfu.pavlenko.trips.model.RoadType;
import ru.urfu.pavlenko.trips.model.Trip;

public class TripService {
    public static Trip parseTrip(String line) throws TripParseException {
        String[] p = line.split(";");

        try {
            RoadType road = parseRoad(p[1]);
            double distance = Double.parseDouble(p[2]);
            double consumption = Double.parseDouble(p[3]);

            if (p[0].equals("FUEL")) {
                Fuel fuel = new Fuel(p[4], Double.parseDouble(p[5]));
                return new FuelTrip(distance, road, consumption, fuel);
            }
            if (p[0].equals("ELECTRIC")) {
                return new ElectricTrip(distance, road, consumption, Double.parseDouble(p[4]));
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new TripParseException("В строке не хватает данных: " + line);
        } catch (NumberFormatException e) {
            throw new TripParseException("В строке вместо числа текст: " + line);
        } catch (IllegalArgumentException e) {
            throw new TripParseException("Цена топлива должна быть положительна: " + line);
        } catch (InvalidTripException e) {
            throw new TripParseException("Некорректные данные поездки: " + e.getMessage());
        }

        throw new TripParseException("Неизвестный тип поездки: " + p[0]);
    }

    private static RoadType parseRoad(String text) throws TripParseException {
        try {
            return RoadType.valueOf(text);
        } catch (IllegalArgumentException e) {
            throw new TripParseException("Неизвестный тип дороги: " + text);
        }
    }

    public static double totalCost(Trip[] trips) {
        double sum = 0;
        for (Trip trip : trips) {
            sum += trip.calculateCost();
        }
        return sum;
    }

    public static Trip getTrip(Trip[] trips, int number) {
        return trips[number - 1];
    }
}

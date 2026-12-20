package ru.urfu.pavlenko.trips.service;

import ru.urfu.pavlenko.trips.exception.InvalidTripException;
import ru.urfu.pavlenko.trips.exception.TripParseException;
import ru.urfu.pavlenko.trips.model.ElectricTrip;
import ru.urfu.pavlenko.trips.model.Fuel;
import ru.urfu.pavlenko.trips.model.FuelTrip;
import ru.urfu.pavlenko.trips.model.RoadType;
import ru.urfu.pavlenko.trips.model.Trip;

public class TripFactory {
    public static Trip createTrip(String[] p) throws TripParseException {
        try {
            RoadType road = parseRoad(p[1]);
            double distance = Double.parseDouble(p[2]);
            double consumption = Double.parseDouble(p[3]);

            if (p[0].equals("FUEL")) {
                Fuel fuel = new Fuel(p[4], Double.parseDouble(p[5]));
                return new FuelTrip(distance, road, consumption, fuel);
            }
            if (p[0].equals("ELECTRIC")) {
                return new ElectricTrip(distance, road, consumption, Double.parseDouble(p[5]));
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new TripParseException("В строке не хватает данных");
        } catch (NumberFormatException e) {
            throw new TripParseException("В строке вместо числа текст");
        } catch (IllegalArgumentException e) {
            throw new TripParseException("Цена топлива должна быть положительна");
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
}

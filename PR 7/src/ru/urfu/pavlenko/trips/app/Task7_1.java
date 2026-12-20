package ru.urfu.pavlenko.trips.app;

import ru.urfu.pavlenko.trips.exception.InvalidTripException;
import ru.urfu.pavlenko.trips.exception.TripParseException;
import ru.urfu.pavlenko.trips.model.ElectricTrip;
import ru.urfu.pavlenko.trips.model.Fuel;
import ru.urfu.pavlenko.trips.model.FuelTrip;
import ru.urfu.pavlenko.trips.model.RoadType;
import ru.urfu.pavlenko.trips.model.Trip;
import ru.urfu.pavlenko.trips.service.TripService;

import java.util.Arrays;

public class Task7_1 {
    public static void main(String[] args) {
        Fuel ai92 = new Fuel("АИ-92", 58);

        Trip[] trips = {
                new FuelTrip(500, RoadType.HIGHWAY, 8, ai92),
                new ElectricTrip(500, RoadType.MIXED, 15, 5),
                new FuelTrip(300, RoadType.CITY, 7, ai92)
        };

        System.out.println("Обычный запуск:");
        Arrays.sort(trips);
        for (Trip trip : trips) {
            System.out.println(trip);
        }
        System.out.println("Всего за все поездки: " + TripService.totalCost(trips));

        System.out.println();
        System.out.println("Чтение поездок из строк:");
        String[] lines = {
                "FUEL;CITY;120;9;АИ-95;63",
                "ELECTRIC;HIGHWAY;250;14;5",
                "FUEL;CITY;abc;9;АИ-95;63",
                "FUEL;SKY;120;9;АИ-95;63",
                "ELECTRIC;CITY;100",
                "FUEL;CITY;-50;9;АИ-95;63",
                "FUEL;CITY;50;9;АИ-95;0",
                "BIKE;CITY;10;1"
        };
        for (String line : lines) {
            try {
                Trip trip = TripService.parseTrip(line);
                System.out.println("Прочитано: " + trip);
            } catch (TripParseException e) {
                System.out.println("Ошибка чтения: " + e.getMessage());
            }
        }

        System.out.println();
        System.out.println("Некорректные данные поездки:");
        try {
            Trip trip = new FuelTrip(-100, RoadType.CITY, 8, ai92);
            System.out.println(trip);
        } catch (InvalidTripException e) {
            System.out.println("Поездку создать не удалось: " + e.getMessage());
        }

        try {
            Trip trip = new ElectricTrip(100, RoadType.CITY, 0, 5);
            System.out.println(trip);
        } catch (InvalidTripException e) {
            System.out.println("Поездку создать не удалось: " + e.getMessage());
        }

        System.out.println();
        System.out.println("Поездка по номеру:");
        try {
            System.out.println(TripService.getTrip(trips, 2));
            System.out.println(TripService.getTrip(trips, 7));
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Поездки с таким номером нет");
        }

        try {
            Fuel bad = new Fuel("Вода", 0);
            System.out.println(bad);
        } catch (IllegalArgumentException e) {
            System.out.println("Топливо создать не удалось: " + e.getMessage());
        }
    }
}

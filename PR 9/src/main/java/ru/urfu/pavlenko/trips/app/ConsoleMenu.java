package ru.urfu.pavlenko.trips.app;

import ru.urfu.pavlenko.trips.exception.InvalidTripException;
import ru.urfu.pavlenko.trips.model.ElectricTrip;
import ru.urfu.pavlenko.trips.model.Fuel;
import ru.urfu.pavlenko.trips.model.FuelTrip;
import ru.urfu.pavlenko.trips.model.RoadType;
import ru.urfu.pavlenko.trips.model.Trip;
import ru.urfu.pavlenko.trips.service.TripService;
import ru.urfu.pavlenko.trips.service.TripStorage;

import java.io.IOException;
import java.util.List;

public class ConsoleMenu {
    private ConsoleInput input;
    private TripService service;
    private TripStorage storage;

    public ConsoleMenu(ConsoleInput input, TripService service, TripStorage storage) {
        this.input = input;
        this.service = service;
        this.storage = storage;
    }

    public void run() {
        int b = -1;

        while (b != 0) {
            System.out.println("----Главное меню----");
            System.out.println("1-Список поездок");
            System.out.println("2-Добавить поездку на бензине");
            System.out.println("3-Добавить поездку на электричестве");
            System.out.println("4-Удалить поездку");
            System.out.println("5-Поездки по стоимости");
            System.out.println("6-Статистика");
            System.out.println("0-Выход");

            b = input.readIn("Выберите пункт меню", 0, 6);

            if (b == 1) {
                printTrips(service.getTrips());
            } else if (b == 2) {
                addFuelTrip();
            } else if (b == 3) {
                addElectricTrip();
            } else if (b == 4) {
                removeTrip();
            } else if (b == 5) {
                printTrips(service.sortedTrips());
            } else if (b == 6) {
                printStat();
            }
        }

        System.out.println("Программа завершена");
    }

    private void printTrips(List<Trip> trips) {
        if (trips.isEmpty()) {
            System.out.println("Поездок пока нет");
            return;
        }

        int i = 1;
        for (Trip trip : trips) {
            System.out.println(i + ". " + trip);
            i++;
        }
    }

    private void addFuelTrip() {
        double distance = input.readDouble("Введите расстояние (км)", Trip.MAX_DISTANCE);
        RoadType road = input.readRoad();
        double consumption = input.readDouble("Введите расход (л на 100 км)", 100);
        String name = input.readText("Введите название топлива");
        double price = input.readDouble("Введите цену литра", 1000);

        try {
            addTrip(new FuelTrip(distance, road, consumption, new Fuel(name, price)));
        } catch (InvalidTripException e) {
            System.out.println("Поездка не добавлена: " + e.getMessage());
        }
    }

    private void addElectricTrip() {
        double distance = input.readDouble("Введите расстояние (км)", Trip.MAX_DISTANCE);
        RoadType road = input.readRoad();
        double consumption = input.readDouble("Введите расход (кВт*ч на 100 км)", 100);
        double price = input.readDouble("Введите цену кВт*ч", 1000);

        try {
            addTrip(new ElectricTrip(distance, road, consumption, price));
        } catch (InvalidTripException e) {
            System.out.println("Поездка не добавлена: " + e.getMessage());
        }
    }

    private void addTrip(Trip trip) {
        service.add(trip);
        System.out.println("Поездка добавлена");
        save();
    }

    private void removeTrip() {
        if (service.size() == 0) {
            System.out.println("Поездок пока нет");
            return;
        }

        printTrips(service.getTrips());
        int number = input.readIn("Введите номер поездки для удаления", 1, service.size());
        service.remove(number);
        System.out.println("Поездка удалена");
        save();
    }

    private void printStat() {
        System.out.println("Всего поездок: " + service.size());
        System.out.printf("Общая стоимость: %.2f%n", service.totalCost());

        for (RoadType road : RoadType.values()) {
            System.out.printf("%s: поездок %d, стоимость %.2f%n", road, service.countByRoad(road), service.costByRoad(road));
        }

        Fuel fuel = service.cheapestFuel();
        if (fuel != null) {
            System.out.println("Самое дешевое топливо: " + fuel.name() + ", цена " + fuel.price());
        }
    }

    private void save() {
        try {
            storage.save(service.getTrips());
        } catch (IOException e) {
            System.out.println("Не удалось сохранить файл: " + e.getMessage());
        }
    }
}

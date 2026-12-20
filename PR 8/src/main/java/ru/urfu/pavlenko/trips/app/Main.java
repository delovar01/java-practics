package ru.urfu.pavlenko.trips.app;

import ru.urfu.pavlenko.trips.service.TripService;
import ru.urfu.pavlenko.trips.service.TripStorage;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        TripService service = new TripService();
        TripStorage storage = new TripStorage("trips.csv");

        try {
            service.setTrips(storage.load());
            System.out.println("Загружено поездок: " + service.size());
        } catch (IOException | UncheckedIOException e) {
            System.out.println("Не удалось прочитать файл: " + e.getMessage());
        }

        ConsoleMenu menu = new ConsoleMenu(new ConsoleInput(sc), service, storage);
        menu.run();
    }
}

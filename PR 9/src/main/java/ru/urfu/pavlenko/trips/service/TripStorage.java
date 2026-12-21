package ru.urfu.pavlenko.trips.service;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;
import ru.urfu.pavlenko.trips.exception.TripParseException;
import ru.urfu.pavlenko.trips.model.Trip;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TripStorage {
    private Path file;

    public TripStorage(String fileName) {
        this.file = Path.of(fileName);
    }

    public List<Trip> load() throws IOException {
        List<Trip> trips = new ArrayList<>();

        if (!Files.exists(file)) {
            return trips;
        }

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .get();

        try (Reader reader = Files.newBufferedReader(file);
             CSVParser parser = format.parse(reader)) {
            for (CSVRecord record : parser) {
                try {
                    trips.add(TripFactory.createTrip(record.values()));
                } catch (TripParseException e) {
                    System.out.println("Строка " + record.getRecordNumber() + " пропущена: " + e.getMessage());
                }
            }
        }

        return trips;
    }

    public void save(List<Trip> trips) throws IOException {
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader("type", "road", "distance", "consumption", "fuelName", "price")
                .get();

        try (Writer writer = Files.newBufferedWriter(file);
             CSVPrinter printer = new CSVPrinter(writer, format)) {
            for (Trip trip : trips) {
                printer.printRecord(Arrays.asList(trip.toCsv()));
            }
        }
    }
}

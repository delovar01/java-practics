import java.util.Objects;
abstract class Trip {
    private double distance;

    Trip(double distance) {
        if (distance <= 0) {
            throw new IllegalArgumentException("Дистанция должна быть положительна");
        }
        this.distance = distance;
    }

    public double getDistance() {
        return distance;
    }

    public abstract double calculateCost();

    @Override
    public String toString() {
        return "Дистанция: " + distance +
                ", Стоимость поездки: " + calculateCost();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Trip trip = (Trip) o;
        return distance == trip.distance;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), distance);
    }
}

class FuelTrip extends Trip {
    private double fuelConsumption;
    private double fuelPrice;

    FuelTrip(double distance, double fuelConsumption, double fuelPrice) {
        super(distance);

        if (fuelConsumption <= 0 || fuelPrice <= 0) {
            throw new IllegalArgumentException("Consumption and price must be positive");
        }

        this.fuelConsumption = fuelConsumption;
        this.fuelPrice = fuelPrice;
    }

    @Override
    public double calculateCost() {
        return getDistance() * fuelConsumption * fuelPrice / 100;
    }

    @Override
    public String toString() {
        return "Поездка на бензине: " + super.toString() +
                ", Расход бензина: " + fuelConsumption +
                ", Цена бензина: " + fuelPrice;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;

        FuelTrip trip = (FuelTrip) o;
        return fuelConsumption == trip.fuelConsumption &&
                fuelPrice == trip.fuelPrice;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), fuelConsumption, fuelPrice);
    }
}

class ElectricTrip extends Trip {
    private double energyConsumption;
    private double electricityPrice;

    ElectricTrip(double distance, double energyConsumption, double electricityPrice) {
        super(distance);

        if (energyConsumption <= 0 || electricityPrice <= 0) {
            throw new IllegalArgumentException("Consumption and price must be positive");
        }

        this.energyConsumption = energyConsumption;
        this.electricityPrice = electricityPrice;
    }

    @Override
    public double calculateCost() {
        return getDistance() * energyConsumption * electricityPrice / 100;
    }

    @Override
    public String toString() {
        return "Поездка на электричестке: " + super.toString() +
                ", Расход электричества: " + energyConsumption +
                ", Цена кВ*ч: " + electricityPrice;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;

        ElectricTrip trip = (ElectricTrip) o;
        return energyConsumption == trip.energyConsumption &&
                electricityPrice == trip.electricityPrice;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), energyConsumption, electricityPrice);
    }
}

public class Task4_3 {
    public static void main(String[] args) {
        Trip[] trips = {
                new FuelTrip(500, 8, 60),
                new ElectricTrip(500, 15, 5),
                new FuelTrip(300, 7, 60),
                new ElectricTrip(200, 12, 5)
        };

        for (Trip trip : trips) {
            System.out.println(trip);
            System.out.println("Цена поездки: " + trip.calculateCost());
            System.out.println();
        }

        Trip trip1 = new FuelTrip(500, 8, 60);
        Trip trip2 = new FuelTrip(500, 8, 60);

        System.out.println("Equals: " + trip1.equals(trip2));
        System.out.println("HashCode 1: " + trip1.hashCode());
        System.out.println("HashCode 2: " + trip2.hashCode());
    }
}

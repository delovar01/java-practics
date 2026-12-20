import java.util.Arrays;
import java.util.Objects;

enum RoadType {
    CITY(1.3),
    HIGHWAY(0.9),
    MIXED(1.0);

    private double coefficient;

    RoadType(double coefficient) {
        this.coefficient = coefficient;
    }

    public double getCoefficient() {
        return coefficient;
    }
}

record Fuel(String name, double price) implements Comparable<Fuel> {
    Fuel {
        if (price <= 0) {
            throw new IllegalArgumentException("Цена топлива должна быть положительна");
        }
    }

    @Override
    public int compareTo(Fuel other) {
        return Double.compare(price, other.price);
    }
}

abstract class Trip implements Comparable<Trip> {
    private double distance;
    private RoadType road;

    Trip(double distance, RoadType road) {
        if (distance <= 0) {
            throw new IllegalArgumentException("Дистанция должна быть положительна");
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

class FuelTrip extends Trip {
    private double fuelConsumption;
    private Fuel fuel;

    FuelTrip(double distance, RoadType road, double fuelConsumption, Fuel fuel) {
        super(distance, road);

        if (fuelConsumption <= 0) {
            throw new IllegalArgumentException("Расход должен быть положительным");
        }

        this.fuelConsumption = fuelConsumption;
        this.fuel = fuel;
    }

    @Override
    public double calculateCost() {
        return getDistance() * fuelConsumption * getRoad().getCoefficient() * fuel.price() / 100;
    }

    @Override
    public String toString() {
        return "Поездка на бензине: " + super.toString() +
                ", Расход бензина: " + fuelConsumption +
                ", Топливо: " + fuel.name();
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;

        FuelTrip trip = (FuelTrip) o;
        return fuelConsumption == trip.fuelConsumption &&
                fuel.equals(trip.fuel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), fuelConsumption, fuel);
    }
}

class ElectricTrip extends Trip {
    private double energyConsumption;
    private double electricityPrice;

    ElectricTrip(double distance, RoadType road, double energyConsumption, double electricityPrice) {
        super(distance, road);

        if (energyConsumption <= 0 || electricityPrice <= 0) {
            throw new IllegalArgumentException("Consumption and price must be positive");
        }

        this.energyConsumption = energyConsumption;
        this.electricityPrice = electricityPrice;
    }

    @Override
    public double calculateCost() {
        return getDistance() * energyConsumption * getRoad().getCoefficient() * electricityPrice / 100;
    }

    @Override
    public String toString() {
        return "Поездка на электричестве: " + super.toString() +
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

public class Task6_1 {
    static double totalCost(Trip[] trips) {
        double sum = 0;
        for (Trip trip : trips) {
            sum += trip.calculateCost();
        }
        return sum;
    }

    static String roadInfo(Trip trip) {
        switch (trip.getRoad()) {
            case CITY:
                return "Город, расход растет из-за пробок";
            case HIGHWAY:
                return "Трасса, расход меньше обычного";
            default:
                return "Смешанная дорога, обычный расход";
        }
    }

    static int countByRoad(Trip[] trips, RoadType road) {
        int count = 0;
        for (Trip trip : trips) {
            if (trip.getRoad() == road) {
                count++;
            }
        }
        return count;
    }

    static Fuel cheapestFuel(Fuel[] fuels) {
        Fuel[] copy = Arrays.copyOf(fuels, fuels.length);
        Arrays.sort(copy);
        return copy[0];
    }

    public static void main(String[] args) {
        Fuel ai92 = new Fuel("АИ-92", 58);
        Fuel ai95 = new Fuel("АИ-95", 63);
        Fuel diesel = new Fuel("ДТ", 66);
        Fuel[] fuels = {ai95, diesel, ai92};

        Fuel best = cheapestFuel(fuels);
        System.out.println("Самое дешевое топливо: " + best);

        Trip[] trips = {
                new FuelTrip(500, RoadType.HIGHWAY, 8, best),
                new ElectricTrip(500, RoadType.MIXED, 15, 5),
                new FuelTrip(300, RoadType.CITY, 7, ai95),
                new ElectricTrip(200, RoadType.CITY, 12, 5),
                new FuelTrip(50, RoadType.CITY, 9, diesel)
        };

        System.out.println();
        System.out.println("До сортировки:");
        for (Trip trip : trips) {
            System.out.println(trip);
        }

        Arrays.sort(trips);

        System.out.println();
        System.out.println("После сортировки по стоимости:");
        for (Trip trip : trips) {
            System.out.println(trip);
            System.out.println(roadInfo(trip));
        }

        System.out.println();
        for (RoadType road : RoadType.values()) {
            System.out.println(road + " (коэффициент " + road.getCoefficient() + "): " + countByRoad(trips, road));
        }

        System.out.println();
        System.out.println("Всего за все поездки: " + totalCost(trips));
    }
}

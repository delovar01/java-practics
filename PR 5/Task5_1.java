//Продолжаем работу над собственным проектом из предыдущих практических работ:
//
//        Создать иерархию минимум из абстрактного базового класса и двух конкретных наследников либо создать собственный интерфейс и реализовать его минимум в двух классах.
//        Обработать объекты через общий тип: ссылку абстрактного класса или интерфейса, массив либо список общего типа.
//        Выбрать и реализовать один интерфейс: Comparable<T> или Iterable<T>.
//        Показать запуск программы и объяснить, за что отвечают абстрактный класс или выбранный интерфейс в этой модели.
//
//Взял поездки из ПР4. Trip абстрактный, FuelTrip и ElectricTrip наследники.
//Comparable сравнивает поездки по стоимости, чтобы сортировать через Arrays.sort.
import java.util.Arrays;
import java.util.Objects;
abstract class Trip implements Comparable<Trip> {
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
    public int compareTo(Trip other) {
        return Double.compare(calculateCost(), other.calculateCost());
    }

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

public class Task5_1 {
    static double totalCost(Trip[] trips) {
        double sum = 0;
        for (Trip trip : trips) {
            sum += trip.calculateCost();
        }
        return sum;
    }

    public static void main(String[] args) {
        Trip[] trips = {
                new FuelTrip(500, 8, 60),
                new ElectricTrip(500, 15, 5),
                new FuelTrip(300, 7, 60),
                new ElectricTrip(200, 12, 5),
                new FuelTrip(50, 9, 62)
        };

        System.out.println("До сортировки:");
        for (Trip trip : trips) {
            System.out.println(trip);
        }

        Arrays.sort(trips);

        System.out.println();
        System.out.println("После сортировки по стоимости:");
        for (Trip trip : trips) {
            System.out.println(trip);
        }

        System.out.println();
        System.out.println("Самая дешевая: " + trips[0].calculateCost());
        System.out.println("Самая дорогая: " + trips[trips.length - 1].calculateCost());
        System.out.println("Всего за все поездки: " + totalCost(trips));
    }
}

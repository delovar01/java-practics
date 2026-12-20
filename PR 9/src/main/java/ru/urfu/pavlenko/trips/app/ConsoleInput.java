package ru.urfu.pavlenko.trips.app;

import ru.urfu.pavlenko.trips.model.RoadType;

import java.util.Scanner;

public class ConsoleInput {
    private Scanner sc;

    public ConsoleInput(Scanner sc) {
        this.sc = sc;
    }

    public int readIn(String promt, int min, int max) {
        while (true) {
            System.out.println(promt);

            if (!sc.hasNextInt()) {
                System.out.println("Это не число, попробуй еще раз");
                sc.next();
            } else {
                int x = sc.nextInt();

                if (x >= min && x <= max) {
                    return x;
                }

                System.out.println("Нет такого выбора, еще раз");
            }
        }
    }

    public double readDouble(String promt, double max) {
        while (true) {
            System.out.println(promt);

            if (!sc.hasNextDouble()) {
                System.out.println("Ошибка, нужно вводить число, попробуйте еще раз");
                sc.next();
            } else {
                double x = sc.nextDouble();

                if (x > 0 && x <= max) {
                    return x;
                }

                System.out.println("Ошибка, значение должно быть больше 0 и не больше " + max + ", попробуйте еще раз.");
            }
        }
    }

    public String readText(String promt) {
        sc.nextLine();

        while (true) {
            System.out.println(promt);
            String s = sc.nextLine().trim();

            if (!s.isEmpty()) {
                return s;
            }

            System.out.println("Строка не должна быть пустой");
        }
    }

    public RoadType readRoad() {
        RoadType[] roads = RoadType.values();

        System.out.println("Тип дороги:");
        for (int i = 0; i < roads.length; i++) {
            System.out.println((i + 1) + "-" + roads[i] + " (коэффициент " + roads[i].getCoefficient() + ")");
        }

        int b = readIn("Выберите тип дороги", 1, roads.length);
        return roads[b - 1];
    }
}

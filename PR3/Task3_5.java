
import java.util.Locale;
import java.util.Scanner;

public class Task3_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        int b = 1;

        while (b != 0) {
            System.out.println("----Главное меню----\n1-Информация о программе\n2-Информация о разработчике\n3-Выполнить расчет\n0-Выход");

            b = readIn(sc, "Введите действие", 0, 3);

            if (b == 1) {
                System.out.println("Данная программа производит расчет стоимости поездки на машине");

            } else if (b == 2) {
                System.out.println("Программу разрабатывал студент 2 курса УрФУ Прикладного ИИ Павленко Степан Андреевич");

            } else if (b == 3) {
                double[] a = readData(sc);
                double c = raschet(a);
                printResult(c);
            }
        }

        sc.close();
    }

    static double[] readData(Scanner sc) {
        double[] a = new double[3];

        a[0] = readDist(sc, "Расстояние, которое собираетесь преодолеть, км: ");
        a[1] = readRasx(sc, "Введите расход Вашего автомобиля на 100км: ");
        a[2] = readPrice(sc, "Введите актуальную цену литра: ");

        return a;
    }

    static double raschet(double[] a) {
        return a[2] * (a[1] * (a[0] / 100));
    }

    static void printResult(double c) {
        System.out.println("Стоимость Вашей поездки " + c + " руб");
    }

    static double readDist(Scanner sc, String promt) {
        while (true) {
            System.out.println(promt);

            if (!sc.hasNextDouble()) {
                System.out.println("Ошибка, нужно вводить число, попробуйте еще раз");
                sc.next();
            } else {
                double x = sc.nextDouble();

                if (x > 0) {
                    return x;
                }

                System.out.println("Ошибка, Вы ввели отрицательное значение, попробуйте еще раз.");
            }
        }
    }

    static double readRasx(Scanner sc, String promt) {
        while (true) {
            System.out.println(promt);

            if (!sc.hasNextDouble()) {
                System.out.println("Ошибка, нужно вводить число, попробуйте еще раз");
                sc.next();
            } else {
                double x = sc.nextDouble();

                if (x > 0) {
                    return x;
                }

                System.out.println("Ошибка, Вы ввели отрицательное значение, попробуйте еще раз.");
            }
        }
    }

    static double readPrice(Scanner sc, String promt) {
        while (true) {
            System.out.println(promt);

            if (!sc.hasNextDouble()) {
                System.out.println("Ошибка, нужно вводить число, попробуйте еще раз");
                sc.next();
            } else {
                double x = sc.nextDouble();

                if (x > 0) {
                    return x;
                }

                System.out.println("Ошибка, Вы ввели отрицательное значение, попробуйте еще раз.");
            }
        }
    }

    static int readIn(Scanner sc, String promt, int min, int max) {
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
}

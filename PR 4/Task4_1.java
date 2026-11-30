//Создайте класс Triangle с закрытыми координатами трёх вершин типа double.
//
//        Реализуйте вычисление длин сторон.
//        Реализуйте вычисление площади и периметра.
//        Если вершины совпадают или три точки лежат на одной прямой, выбрасывайте стандартное исключение IllegalArgumentException. Например:
//
//        throw new IllegalArgumentException("Вырожденный треугольник");
//
//        Создайте несколько объектов и продемонстрируйте работу каждого метода.



import java.util.Scanner;
import java.lang.Math;
class Triangle{
    private double ax, ay;
    private double bx, by;
    private double cx, cy;

    Triangle(double ax, double ay, double bx, double by, double cx, double cy){
        this.ax = ax;
        this.ay = ay;
        this.bx = bx;
        this.by = by;
        this.cx = cx;
        this.cy = cy;
        if ((ax == bx && ay == by) || (bx == cx && by == cy) || (cx == ax && cy == ay) || ((bx-ax)*(cy-ay)-(cx-ax)*(by-ay))==0) {
            throw new IllegalArgumentException("Вырожденный треугольник");
        }
    }
    double lenAB(){
        double ab = Math.sqrt(Math.pow(bx-ax, 2)+ Math.pow(by-ay, 2));
        return ab;
    }
    double lenBC(){
        double bc = Math.sqrt(Math.pow(bx-cx, 2)+ Math.pow(by-cy, 2));
        return bc;
    }
    double lenCA(){
        double ca = Math.sqrt(Math.pow(cx-ax, 2)+ Math.pow(cy-ay, 2));
        return ca;
    }

    double argP(){
        double P = lenAB() + lenBC() + lenCA();
        return P;
    }
    double argS(){
        double p = argP() / 2;
        double S = Math.sqrt(p*(p-lenAB())*(p-lenBC())*(p-lenCA()));
        return S;
    }

}


public class Task4_1 {
    public static void main(String[] args) {
        Triangle t1 = new Triangle(0, 0, 3, 0, 0, 4);
        Triangle t2 = new Triangle(0, 0, 5, 0, 2, 4);
        Triangle t3 = new Triangle(1, 1, 4, 1, 2, 5);

        System.out.println("Периметр: " + t1.argP());
        System.out.println("Площадь: " + t1.argS());

        System.out.println("Периметр: " + t2.argP());
        System.out.println("Площадь: " + t2.argS());

        System.out.println("Периметр: " + t3.argP());
        System.out.println("Площадь: " + t3.argS());
    }
}

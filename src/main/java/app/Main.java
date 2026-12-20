package app;

import basics.Balance;
import basics.Bell;
import basics.Button;
import basics.OddEvenSeparator;
import basics.Table;
import exceptions.InvalidSizeException;
import exceptions.MissingBaseException;
import geometry2d.Circle;
import geometry2d.Figure;
import geometry2d.Rectangle;
import geometry3d.Cylinder;

public class Main {

    public static void main(String[] args) {
        demoButton();
        demoBalance();
        demoBell();
        demoSeparator();
        demoTable();
        demoGeometry();
    }

    private static void title(String text) {
        System.out.println();
        System.out.println("=== " + text + " ===");
    }

    private static void demoButton() {
        title("Задание 1. Button");
        Button button = new Button();
        for (int i = 0; i < 3; i++) {
            button.click();
        }
    }

    private static void demoBalance() {
        title("Задание 2. Balance");
        Balance balance = new Balance();
        balance.addLeft(5);
        balance.addRight(3);
        balance.result();
        balance.addRight(2);
        balance.result();
        balance.addRight(1);
        balance.result();
    }

    private static void demoBell() {
        title("Задание 3. Bell");
        Bell bell = new Bell();
        for (int i = 0; i < 4; i++) {
            bell.sound();
        }
    }

    private static void demoSeparator() {
        title("Задание 4. OddEvenSeparator");
        OddEvenSeparator separator = new OddEvenSeparator();
        int[] numbers = {7, 2, 9, 4, 4, 15, 0, -3, 12};
        for (int n : numbers) {
            separator.addNumber(n);
        }
        System.out.print("Чётные: ");
        separator.even();
        System.out.print("Нечётные: ");
        separator.odd();
    }

    private static void demoTable() {
        title("Задание 5. Table");
        Table table = new Table(3, 4);
        for (int i = 0; i < table.rows(); i++) {
            for (int j = 0; j < table.cols(); j++) {
                table.setValue(i, j, i * table.cols() + j);
            }
        }
        System.out.println(table);
        System.out.println("Строк: " + table.rows() + ", столбцов: " + table.cols());
        System.out.println("Значение [1][2]: " + table.getValue(1, 2));
        System.out.println("Среднее: " + table.average());
    }

    private static void demoGeometry() {
        title("Задание 6. Пакеты geometry2d, geometry3d, exceptions");
        try {
            Figure[] figures = {new Circle(2), new Rectangle(3, 4.5)};
            for (Figure f : figures) {
                System.out.printf("%s: S = %.3f, P = %.3f%n", f, f.area(), f.perimeter());
                Cylinder cylinder = new Cylinder(f, 10);
                System.out.printf("%s: V = %.3f%n", cylinder, cylinder.volume());
            }
        } catch (InvalidSizeException | MissingBaseException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            System.out.println(new Circle(-1));
        } catch (InvalidSizeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            System.out.println(new Cylinder(null, 5));
        } catch (MissingBaseException | InvalidSizeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            System.out.println(new Cylinder(new Rectangle(1, 1), 0));
        } catch (MissingBaseException | InvalidSizeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}

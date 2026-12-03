package ru.petrova.main;

import ru.petrova.geometry.Circle;
import ru.petrova.geometry.Point;
import ru.petrova.geometry.Point3D;
import ru.petrova.geometry.PolygonalChain;
import ru.petrova.geometry.Rectangle;
import ru.petrova.geometry.Shape;
import ru.petrova.geometry.Square;
import ru.petrova.geometry.Triangle;
import ru.petrova.model.PhoneBook;
import ru.petrova.model.Student;

import java.util.Scanner;

import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class Main {
    private static final Scanner in = new Scanner(System.in);
    private final String programName;

    public Main() {
        this.programName = "Лабораторная работа №3, вариант 9";
    }

    public String getProgramName() { return programName; }

    public static void main(String[] args) {
        Main main = new Main();
        System.out.println(main.getProgramName());

        if (args.length >= 2) {
            try {
                System.out.println("Из аргументов командной строки: " + args[0] + "^" + args[1] + " = " + power(args[0], args[1]));
            } catch (NumberFormatException e) {
                System.out.println("Аргументы не являются числами.");
            }
        }

        System.out.println("\n--- Меню лабораторной работы №3 ---");
        while (true) {
            System.out.println("1. Задание 1.9 - Диапазон оценок (Студент)");
            System.out.println("2. Задание 2.3 - Телефонный справочник");
            System.out.println("3. Задание 3.5 - Трехмерная точка");
            System.out.println("4. Задание 4.4 - Фигуры");
            System.out.println("5. Задание 5.3 - Общая площадь фигур");
            System.out.println("6. Задание 5.6 - Замкнутый квадрат");
            System.out.println("7. Задание 6.2 - Сравнение точек");
            System.out.println("8. Задание 7.3 - Возведение в степень");
            System.out.println("9. Задание 8.4 - Клонирование точки");
            System.out.println("0. Выход");
            int choice = readChoice("Выберите задание: ");

            try {
                switch (choice) {
                    case 1: demoStudent(); break;
                    case 2: demoPhoneBook(); break;
                    case 3: demoPoint3D(); break;
                    case 4: demoShapes(); break;
                    case 5: demoTotalArea(); break;
                    case 6: demoClosedSquare(); break;
                    case 7: demoPoint(); break;
                    case 8: demoPower(); break;
                    case 9: demoClone(); break;
                    case 0:
                        System.out.println("Выход.");
                        return;
                    default:
                        System.out.println("Нет такого задания.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    public static double power(String xs, String ys) {
        return pow(parseInt(xs), parseInt(ys));
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = in.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Пустой ввод. Пожалуйста, введите число.");
                continue;
            }
            try {
                return parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: \"" + input + "\" не является целым числом. Попробуйте ещё раз.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = in.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Пустой ввод. Пожалуйста, введите число.");
                continue;
            }
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: \"" + input + "\" не является числом. Попробуйте ещё раз.");
            }
        }
    }

    // Новый метод: запрашивает положительное дробное число
    private static double readPositiveDouble(String prompt) {
        while (true) {
            double value = readDouble(prompt);
            if (value <= 0) {
                System.out.println("Значение должно быть положительным. Попробуйте ещё раз.");
                continue;
            }
            return value;
        }
    }

    private static int readChoice(String prompt) {
        return readInt(prompt);
    }

    private static String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = in.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Пустой ввод. Пожалуйста, введите значение.");
                continue;
            }
            return input;
        }
    }

    private static String readPhone(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = in.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Пустой ввод. Пожалуйста, введите номер телефона.");
                continue;
            }
            if (!input.matches("[0-9+\\-() ]+")) {
                System.out.println("Некорректный формат телефона. Допускаются только цифры, знаки +, -, скобки и пробелы.");
                continue;
            }
            return input;
        }
    }

    private static void printHeader(String title) {
        System.out.println("--- " + title + " ---");
    }

    private static Point readPoint(String label) {
        printHeader("Ввод координат: " + label);
        double x = readDouble(label + ", координата X: ");
        double y = readDouble(label + ", координата Y: ");
        return new Point(x, y);
    }

    private static void demoPoint() {
        printHeader("Задание 6.2: Сравнение точек");
        Point p = readPoint("Первая точка");
        Point q = readPoint("Вторая точка");
        System.out.println("Первая точка: " + p);
        System.out.println("Вторая точка: " + q);
        System.out.println("Точки равны? " + (p.equals(q) ? "да" : "нет"));
    }

    private static void demoClone() {
        printHeader("Задание 8.4: Клонирование точки");
        Point p = readPoint("Исходная точка");
        Point copy = p.clone();
        System.out.println("Оригинал: " + p);
        System.out.println("Клон: " + copy);
        System.out.println("Клон — это тот же объект? " + (copy == p ? "да" : "нет (создана копия)"));
        System.out.println("Они равны? " + (p.equals(copy) ? "да" : "нет"));
    }

    private static void demoPoint3D() {
        printHeader("Задание 3.5: Трехмерная точка");
        double x = readDouble("Трехмерная точка, координата X: ");
        double y = readDouble("Трехмерная точка, координата Y: ");
        double z = readDouble("Трехмерная точка, координата Z: ");
        Point3D p = new Point3D(x, y, z);
        System.out.println("Создана точка: " + p);
        Point flat = new Point(x, y);
        System.out.println("Сравнение с обычной точкой " + flat + ": "
                + (p.equals(flat) ? "равны" : "не равны (разные размерности)"));
    }

    private static void demoStudent() {
        printHeader("Задание 1.9: Диапазон оценок");
        String name = readNonEmptyString("Имя студента: ");
        Student st = new Student(name);
        while (true) {
            System.out.println("\n1-добавить оценки 2-посмотреть список оценок 0-назад");
            int action = readInt("Действие: ");
            switch (action) {
                case 1:
                    System.out.println("Вводите оценки (2..5), 0 - завершить.");
                    while (true) {
                        int grade = readInt("Оценка: ");
                        if (grade == 0) break;
                        try {
                            st.addGrade(grade);
                        } catch (IllegalArgumentException e) {
                            System.out.println("Некорректная оценка, попробуйте ещё раз.");
                        }
                    }
                    break;
                case 2:
                    System.out.println("Список оценок: " + st.getGrades());
                    System.out.println("Средний балл: " + String.format("%.2f", st.getAverage()));
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Нет такого действия.");
            }
        }
    }

    private static void demoPhoneBook() {
        printHeader("Задание 2.3: Телефонный справочник");
        PhoneBook pb = new PhoneBook();
        while (true) {
            System.out.println("\n1-добавить 2-найти 3-удалить 4-есть ли имя/телефон 5-поиск по началу имени 6-показать 7-кол-во 0-назад");
            int action = readInt("Действие: ");
            switch (action) {
                case 1:
                    String phone = readPhone("Телефон: ");
                    String name = readNonEmptyString("Имя: ");
                    String old = pb.add(phone, name);
                    System.out.println(old != null ? "Имя уже было, старый телефон: " + old : "Добавлено.");
                    break;
                case 2:
                    String searchName = readNonEmptyString("Имя для поиска: ");
                    String result = pb.get(searchName);
                    System.out.println(result == null ? "Не найден" : "Телефон: " + result);
                    break;
                case 3:
                    String removeName = readNonEmptyString("Имя для удаления: ");
                    System.out.println("Удалено: " + pb.remove(removeName));
                    break;
                case 4:
                    String checkName = readNonEmptyString("Имя для проверки: ");
                    System.out.println("Имя в списке: " + pb.containsName(checkName));
                    String checkPhone = readPhone("Телефон для проверки: ");
                    System.out.println("Телефон в списке: " + pb.containsPhone(checkPhone));
                    break;
                case 5:
                    String prefix = readNonEmptyString("Начало имени: ");
                    String[] found = pb.getNamesByPrefix(prefix);
                    System.out.println("Найдено имен: " + found.length);
                    for (String f : found) System.out.println("  " + f);
                    break;
                case 6:
                    System.out.println(pb);
                    break;
                case 7:
                    System.out.println("Контактов: " + pb.size());
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Нет такого действия.");
            }
        }
    }

    // Теперь использует readPositiveDouble для размеров
    private static Shape readShape() {
        System.out.println("Фигура: 1-круг 2-квадрат 3-прямоугольник 4-треугольник");
        int choice = readInt("Выбор фигуры: ");
        switch (choice) {
            case 1: {
                Point center = readPoint("Центр");
                double r = readPositiveDouble("Радиус: ");
                return new Circle(center, r);
            }
            case 2: {
                Point tl = readPoint("Левый верхний угол");
                double s = readPositiveDouble("Сторона: ");
                return new Square(tl, s);
            }
            case 3: {
                Point tl = readPoint("Левый верхний угол");
                double w = readPositiveDouble("Ширина: ");
                double h = readPositiveDouble("Высота: ");
                return new Rectangle(tl, w, h);
            }
            case 4: {
                Point a = readPoint("Вершина A");
                Point b = readPoint("Вершина B");
                Point cc = readPoint("Вершина C");
                return new Triangle(a, b, cc);
            }
            default:
                throw new IllegalArgumentException("Неверный выбор фигуры");
        }
    }

    private static void demoShapes() {
        printHeader("Задание 4.4: Фигуры");
        System.out.println("Создана: " + readShape());
    }

    private static void demoTotalArea() {
        printHeader("Задание 5.3: Общая площадь");
        int n = readInt("Сколько фигур? ");
        Shape[] shapes = new Shape[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Фигура " + (i + 1) + ":");
            shapes[i] = readShape();
        }
        System.out.println("Общая площадь = " + String.format("%.2f", Tasks5.totalArea(shapes)));
    }

    private static void demoClosedSquare() {
        printHeader("Задание 5.6: Замкнутый квадрат");
        Point tl = readPoint("Левый верхний угол квадрата");
        double s = readPositiveDouble("Сторона: ");
        Square sq = new Square(tl, s);
        PolygonalChain chain = sq.getPolygonalChain();
        System.out.println("Ломаная квадрата: " + chain);
        System.out.println("Её длина: " + String.format("%.2f", chain.getLength()));
    }

    private static void demoPower() {
        printHeader("Задание 7.3: Возведение в степень");
        int x = readInt("Основание X: ");
        int y = readInt("Показатель Y: ");
        System.out.println(x + "^" + y + " = " + power(String.valueOf(x), String.valueOf(y)));
    }

    @Override
    public String toString() {
        return programName;
    }
}

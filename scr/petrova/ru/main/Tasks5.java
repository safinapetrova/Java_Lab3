package ru.petrova.main;

import ru.petrova.geometry.Shape;

public class Tasks5 {
    private final String description = "Утилитарный класс для задач 5-го блока";

    public Tasks5() {
        // Конструктор есть, но инициализация уже выполнена выше
    }

    public String getDescription() {
        return description;
    }

    public static double totalArea(Shape[] shapes) {
        if (shapes == null) throw new IllegalArgumentException("Массив фигур не может быть null");
        double sum = 0;
        for (Shape s : shapes) {
            if (s == null) throw new IllegalArgumentException("Фигура не может быть null");
            sum += s.getArea();
        }
        return sum;
    }

    @Override
    public String toString() {
        return description;
    }
}

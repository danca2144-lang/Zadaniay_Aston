package com.example.figure;

public class Main {
    public static void main(String[] args) {
        Figure[] figures = {
                new Circle(5, "Красный", "Черный"),
                new Rectangle(4, 6, "Синий", "Розовый"),
                new Triangle(3, 4, 5, "Зеленый", "Жёлтый")
        };
        for (Figure figure : figures) {
            figure.printInfo();
        }
    }
}

package org.example;

import java.util.Arrays;

public class Main {
    public static int processArray(String[][] array) throws ArraySizeException, ArrayDataException {
        int expectedSize = 4;
        int sum = 0;

        if (array.length != expectedSize) {
            throw new ArraySizeException("Неверное количество строк. Ожидается 4х4.");
        }
        for (int i = 0; i < array.length; i++) {
            if (array[i].length != expectedSize) {
                throw new ArraySizeException("Неверное количество столбцов в строке " + (i + 1) + "Ожидается 4х4.");
            }
        }

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                try {
                    sum += Integer.parseInt(array[i][j]);
                } catch (NumberFormatException e) {
                    throw new ArrayDataException("Ошибка в ячейке [" + i + "][" + j + "]: значение '" + array[i][j] + "' не является числом.");
                }
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        String[][] testArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "asd"},
                {"13", "14", "15", "16"}
        };

        try {
            int result = processArray(testArray);
            System.out.println("Сумма Элементов массива: " + result);
        } catch (ArraySizeException e) {
            System.out.println("Ошибка размера массива: " + e.getMessage());
        } catch (ArrayDataException e) {
            System.out.println("Ошибка данных в массиве: " + e.getMessage());
        }

        System.out.println("\n--- Демонстрация ---");
        String[] smallArray = {"a", "b", "c"};

        try {
            String[] destArray = new String[1];
            System.arraycopy(smallArray, 0, destArray, 0, 5);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Поймано исключение: " + e.getClass().getSimpleName());
            System.out.println("Сообщение: " + e.getMessage());
        }
    }
}
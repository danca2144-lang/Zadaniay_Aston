package org.example;
class Main {

    public static void main(String[] args) {
        System.out.println("Задание первое:");
        printThreeWords();
        System.out.println("Задание второе:");
        checkSumSign();
        System.out.println("Задание третье:");
        printColor();
        System.out.println("Задание четвертое:");
        compareNumbers();
        System.out.println("Задание пятое");
        System.out.println(checkSumInRange(9, 7));
        System.out.println("Задание шестое");
        checkPositive(-4);
        System.out.println("Задание седьмое");
        System.out.println(isNegative(5));
        System.out.println("Задание восьмое");
        printStringNTimes("Чувства", 4);
        System.out.println("Задание девятое");
        System.out.println(isLeapYear(2026));
        System.out.println("Задание десятое");
        invertArray();
        System.out.println("Задание одиннадцать");
        fillArray1To100();
        System.out.println("Задание двенадцать");
        multiplyLessThanSix();
        System.out.println("Задание тринадцать");
        fillDiagonal();
        System.out.println("Задание четырнадцать");
        System.out.println(createArray(5, 0));
    }

    private static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    public static void checkSumSign() {
        int a = 5;
        int b = 3;
        int sum = a + b;
        if (sum >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    public static void printColor() {
        int value = 70;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");

        }
    }

    public static void compareNumbers() {
        int a = 9;
        int b = 7;
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a <= b");
        }
    }

    public static boolean checkSumInRange(int a, int b) {
        int sum = a + b;
        return (sum >= 10 && sum <= 20);
    }

    public static void checkPositive(int number) {
        if (number >= 0) {
            System.out.println("Положительное");
        } else {
            System.out.println("Отрицательное");
        }
    }

    public static boolean isNegative(int number) {
        return number < 0;
    }

    public static void printStringNTimes(String str, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println(str);
        }
    }

    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else return year % 4 == 0;
    }

    public static void invertArray() {
        int[] arr = {1, 1, 0, 0, 0, 1, 0, 1, 1, 0, 0};
        for (int i = 0; i < arr.length;
             i++) {
            if (arr[i] == 0) {
                arr[i] = 1;
            } else {
                arr[i] = 0;
            }
            System.out.println(arr[i] + "");
        }
    }

    public static void fillArray1To100() {
        int[] arr = new int[100];
        for (int i = 0; i < 100; i++) {
            arr[i] = i + 1;
            System.out.println(arr[i] + "");

        }
    }

    public static void multiplyLessThanSix() {
        int[] arr = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] *= 2;
            }
            System.out.println(arr[i]);
        }
    }

    public static void fillDiagonal() {
        int size = 5;
        int[][] matrix = new int[size][size];

        for (int i = 0; i < size; i++) {
            matrix[i][i] = 1;
        }

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int[] createArray(int len, int initialValue) {
        int[] result = new int[len];
        for (int i = 0; i < len; i++) {
            result[i] = initialValue;
        }
        for (int element : result) {
            System.out.print(element + " ");
        }
        System.out.println();

        return result;
    }
}

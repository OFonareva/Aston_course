import java.util.Arrays;

public class Main {

    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    public static void checkSumSign() {
        int a = 5;
        int b = -10;
        int sum = a + b;
        if (sum >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    public static void printColor() {
        int value = 50;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value > 0 && value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
    }

    public static void compareNumbers() {
        int a = 7;
        int b = 3;
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    public static boolean isSumInRange(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }

    public static void printSign(int num) {
        if (num >= 0) {
            System.out.println("Положительное");
        } else {
            System.out.println("Отрицательное");
        }
    }

    public static boolean isNegative(int num) {
        return num < 0;
    }

    public static void printStringMultipleTimes(String str, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(str);
        }
    }

    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else {
            return year % 4 == 0;
        }
    }

    public static void invertArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                arr[i] = 1;
            } else if (arr[i] == 1) {
                arr[i] = 0;
            }
        }
    }

    public static int[] createAndFillArray100() {
        int[] arr = new int[100];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
        }
        return arr;
    }

    public static void processArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] *= 2;
            }
        }
    }

    public static int[][] createDiagonalMatrix(int size) {
        int[][] matrix = new int[size][size];
        for (int i = 0; i < size; i++) {
            matrix[i][i] = 1;
        }
        return matrix;
    }

    public static int[] createArray(int len, int initialValue) {
        int[] arr = new int[len];
        Arrays.fill(arr, initialValue);
        return arr;
    }

    // Вспомогательный метод для печати двумерного массива
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Задача 1 ===");
        printThreeWords();

        System.out.println("\n=== Задача 2 ===");
        checkSumSign();

        System.out.println("\n=== Задача 3 ===");
        printColor();

        System.out.println("\n=== Задача 4 ===");
        compareNumbers();

        System.out.println("\n=== Задача 5 ===");
        System.out.println("Сумма 8 и 7 в [10,20]? " + isSumInRange(8, 7));
        System.out.println("Сумма 12 и 0 в [10,20]? " + isSumInRange(12, 0));

        System.out.println("\n=== Задача 6 ===");
        printSign(0);
        printSign(-5);

        System.out.println("\n=== Задача 7 ===");
        System.out.println("Число -3 отрицательное? " + isNegative(-3));
        System.out.println("Число 0 отрицательное? " + isNegative(0));

        System.out.println("\n=== Задача 8 ===");
        printStringMultipleTimes("Java", 3);

        System.out.println("\n=== Задача 9 ===");
        System.out.println("2024 високосный? " + isLeapYear(2024));
        System.out.println("1900 високосный? " + isLeapYear(1900));
        System.out.println("2000 високосный? " + isLeapYear(2000));

        System.out.println("\n=== Задача 10 ===");
        int[] binaryArray = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        System.out.println("До:    " + Arrays.toString(binaryArray));
        invertArray(binaryArray);
        System.out.println("После: " + Arrays.toString(binaryArray));

        System.out.println("\n=== Задача 11 ===");
        int[] array100 = createAndFillArray100();
        // Выведем только первые 10 и последние 10 элементов для наглядности
        System.out.print("Первые 10: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(array100[i] + " ");
        }
        System.out.print("... Последние 10: ");
        for (int i = 90; i < 100; i++) {
            System.out.print(array100[i] + " ");
        }
        System.out.println();

        System.out.println("\n=== Задача 12 ===");
        int[] array12 = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        System.out.println("До:    " + Arrays.toString(array12));
        processArray(array12);
        System.out.println("После: " + Arrays.toString(array12));

        System.out.println("\n=== Задача 13 ===");
        int[][] matrix = createDiagonalMatrix(5);
        System.out.println("Матрица 5x5 с единицами на главной диагонали:");
        printMatrix(matrix);

        System.out.println("\n=== Задача 14 ===");
        int[] customArray = createArray(7, 42);
        System.out.println("Массив длиной 7, заполненный значением 42: " + Arrays.toString(customArray));
    }
}
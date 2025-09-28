import java.lang.Math;

public class MathOperations {
    public static void main(String[] args) {
        //Создайте класс MathOperations с методами:
        //add(int x, int y) — возвращает сумму двух чисел
        //subtract(int x, int y) — разницу
        //multiply(int x, int y) — произведение
        //divide(int x, int y) — результат деления в double
        //В main вызовите каждый метод с произвольными числами и выведите результат.
        int add1 = add(5, 3);
        System.out.println("the sum of two numbers is " + add1);
        int sub1 = subtract(3, 5);
        System.out.println("the difference between these two numbers is " + sub1);
        int mult1 = multiply(6, 2);
        System.out.println("the product of these tho numbers is " + mult1);
        double div1 = divide(10.5, 3);
        System.out.println("the division of these two numbers is " + div1);

        //Условие:
        //Создайте метод findMax(int a, int b), который возвращает большее из двух чисел.
        //Вызовите метод в main и выведите результат.
        int max = findMax(10, 2);
        System.out.println("the biggest number is " + max);

        //Условие:
        //Создайте метод difference(int x, int y), который возвращает модуль разности двух чисел.
        //Проверьте метод в main.
        int dif1 = difference(1, 10);
        System.out.println("the absolute difference is " + dif1);

        //Условие:
        //Создайте два метода:
        //squareArea(int side) — возвращает площадь квадрата
        //squarePerimeter(int side) — возвращает периметр
        //Вызовите оба метода в main с примером.
        int area = squareArea(5);
        System.out.println("the square of this area is " + area);
        int perimeter = squarePerimeter(2);
        System.out.println("the perimeter of this square is " + perimeter);

        //Условие:
        //Создайте метод convertSecondsToMinutes(int seconds), который возвращает количество минут (целых или дробных).
        //Вызовите метод в main и выведите результат.
        double minute = convertSecondsToMinutes(100);
        System.out.println("the number of minutes is " + minute);

        //Условие:
        //Создайте метод averageSpeed(double distance, double time), который возвращает среднюю скорость (distance / time).
        //Вызовите метод с разными значениями.
        double speed = averageSpeed(100, 2);
        System.out.println("the average speed is " + speed);
        double speed2 = averageSpeed(120, 3);
        System.out.println("the average speed is " + speed2);

        //Условие:
        //Создайте метод circleCircumference(double radius), который возвращает длину окружности по формуле 2πr.
        //Проверьте работу на нескольких значениях.
        double circumference = circleCircumference(3);
        System.out.println("the circumference is " + circumference);
        double circumference2 = circleCircumference(5);
        System.out.println("the circumference is " + circumference2);

        //Условие:
        //Создайте метод calculatePercentage(double total, double part) — возвращает, какой процент от общего составляет часть.
        //Пример: 25 из 200 → 12.5%
        double percentage = calculatePercentage(100,20);
        System.out.println("the percentage is " + percentage);

        //Условие:
        //Создайте два метода:
        //celsiusToFahrenheit(double c) — перевод в Фаренгейты: C × 9 / 5 + 32
        //fahrenheitToCelsius(double f) — перевод в Цельсий: (F − 32) × 5 / 9
        //Проверьте оба метода в main.
        double fahrenheit = celsiusToFahrenheit(30);
        System.out.println("the number of fahrenheit is " + fahrenheit);
        double celsius = fahrenheitToCelsius(80);
        System.out.println("the number of celsius is " + celsius);

    }

    public static int add(int x, int y) {
        return x + y;
    }

    public static int subtract(int x, int y) {
        return x - y;
    }

    public static int multiply(int x, int y) {
        return x * y;
    }

    public static double divide(double x, double y) {
        return (double) x / y;
    }

    public static int findMax(int a, int b) {
        return Math.max(a, b);
    }

    public static int difference(int x, int y) {
        return Math.abs(x - y);
    }

    public static int squareArea(int side) {
        return side * side;
    }

    public static int squarePerimeter(int side) {
        return side * 4;
    }

    public static double convertSecondsToMinutes(int seconds) {
        return (double) seconds / 60;
    }

    public static double averageSpeed(double distance, double time) {
        return (double) distance / time;
    }

    public static double circleCircumference(double radius) {
        return (double) radius * 2 * Math.PI;
    }
    public static double calculatePercentage(double total, double part) {
        return (double) part / total * 100;
    }
    public static double celsiusToFahrenheit(double c) {
        return c * 9 / 5 + 32 ;
    }
    public static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }
}

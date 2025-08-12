import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println("Addition: " + add(a, b));
        System.out.println("Subtraction: " + subtract(a, b));
        System.out.println("Multiplication: " + multiply(a, b));
        System.out.println("Division: " + divide(a, b));
        System.out.println("Modulus: " + modulus(a, b));
        scanner.close();
    }

    public static int add(int x, int y) {
        return x + y;}

    public static int subtract(int x, int y) {
        return x - y;}

    public static int multiply(int x, int y) {
        return x * y;}

    public static float divide(int x, int y) {
        if (y == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        return (float) x / y;}

    public static int modulus(int x, int y) {
        if (y == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        return x % y;
    }
}

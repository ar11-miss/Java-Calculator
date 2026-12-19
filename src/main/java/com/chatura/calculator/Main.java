package com.chatura.calculator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.println("JAVA CALCULATOR");

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.println("5. Modulus");

        System.out.print("Choose operation: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> System.out.println("Result: " + calc.add(a, b));
            case 2 -> System.out.println("Result: " + calc.subtract(a, b));
            case 3 -> System.out.println("Result: " + calc.multiply(a, b));
            case 4 -> System.out.println("Result: " + calc.divide(a, b));
            case 5 -> System.out.println("Result: " + calc.modulus(a, b));
            default -> System.out.println("Invalid choice!");
        }

        sc.close();
    }
}

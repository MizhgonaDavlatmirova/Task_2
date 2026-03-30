package HW_03_01;

import java.util.Scanner;

public class Calc {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first number:");
        double calc = scanner.nextDouble();

        System.out.println("Enter operator (+ - *):");
        String operation = scanner.next();

        System.out.println("Enter second number:");
        double calc1 = scanner.nextDouble();

        switch (operation) {
            case "+":
                System.out.println("Result:" + (calc + calc1) );
                break;
            case "-":
                System.out.println("Result:" + (calc - calc1) );
                break;
            case "*":
                System.out.println("Result:" + (calc * calc1) );
                break;
            default:
                System.out.println("Another calculation:");
        }





    }
}


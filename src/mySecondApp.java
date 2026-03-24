package pl.pp;

import java.util.Scanner;

public class mySecondApp {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.println("Please enter your name:");
        String forename = scanner.nextLine();

        System.out.println("Please enter your surname:");
        String surname = scanner.nextLine();

        System.out.println("Welcome " + forename + " " + surname);


        double x = 10;
        double y = 2;

        double result = x + y;
        System.out.println("x + y = " + result);

        result = x - y;
        System.out.println("x - y = " + result);

        result = x * y;
        System.out.println("x * y = " + result);

        result = x / y;
        System.out.println("x / y = " + result);

        result = x % y;
        System.out.println("x % y = " + result);

        System.out.println("Enter two numbers:");
        double first = scanner.nextDouble();
        double second = scanner.nextDouble();

        System.out.println("Sum = " + (first + second));


        int num = 10;
        int doubleNum = num * 2;
        int squareNum = num * num;

        System.out.println("num = " + num);
        System.out.println("Double = " + doubleNum);
        System.out.println("Square = " + squareNum);


        System.out.println("Enter your age in years:");
        int age = scanner.nextInt();

        int seconds = age * 365 * 24 * 60 * 60;
        System.out.println("My age in seconds: " + seconds);

        scanner.close();
    }
}

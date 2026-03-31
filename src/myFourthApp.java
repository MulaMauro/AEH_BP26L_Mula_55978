import java.util.Scanner;

public class myFourthApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int option;

        do {
            System.out.println("\nMAIN MENU:");
            System.out.println("1 - Sum of squares");
            System.out.println("2 - Calculator");
            System.out.println("0 - Exit");

            System.out.print("Choose option: ");
            option = input.nextInt();

            if (option == 1) {
                int lower, upper;

                System.out.print("Enter lower and upper integer limits: ");
                lower = input.nextInt();
                upper = input.nextInt();

                while (upper > lower) {
                    int sum = 0;

                    for (int i = lower; i <= upper; i++) {
                        sum += i * i;
                    }

                    System.out.println("The sums of the squares from "
                            + (lower * lower) + " to "
                            + (upper * upper) + " is " + sum);

                    System.out.print("Enter next set of limits: ");
                    lower = input.nextInt();
                    upper = input.nextInt();
                }

                System.out.println("Done");
            }

            else if (option == 2) {
                char choice;

                do {
                    System.out.println("\nCalculator Menu:");
                    System.out.println("a - add");
                    System.out.println("s - subtract");
                    System.out.println("m - multiply");
                    System.out.println("d - divide");
                    System.out.println("q - quit calculator");

                    System.out.print("Choose option: ");
                    choice = input.next().charAt(0);

                    if (choice == 'q') break;

                    if (choice != 'a' && choice != 's' && choice != 'm' && choice != 'd') {
                        System.out.println("Invalid option!");
                        continue;
                    }

                    double num1, num2;

                    System.out.print("Enter first number: ");
                    while (!input.hasNextDouble()) {
                        System.out.println("Invalid number, try again:");
                        input.next();
                    }
                    num1 = input.nextDouble();

                    System.out.print("Enter second number: ");
                    while (!input.hasNextDouble()) {
                        System.out.println("Invalid number, try again:");
                        input.next();
                    }
                    num2 = input.nextDouble();

                    switch (choice) {
                        case 'a':
                            System.out.println("Result: " + (num1 + num2));
                            break;
                        case 's':
                            System.out.println("Result: " + (num1 - num2));
                            break;
                        case 'm':
                            System.out.println("Result: " + (num1 * num2));
                            break;
                        case 'd':
                            if (num2 == 0) {
                                System.out.println("Cannot divide by zero!");
                            } else {
                                System.out.println("Result: " + (num1 / num2));
                            }
                            break;
                    }

                } while (true);
            }

        } while (option != 0);

        System.out.println("Program finished.");
    }
}

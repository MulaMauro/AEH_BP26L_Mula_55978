import java.util.Scanner;

public class myFifthApp {

    public static void printCharacter(char ch, int times, int lines) {
        for (int i = 0; i < lines; i++) {
            for (int j = 0; j < times; j++) {
                System.out.print(ch);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = input.next().charAt(0);

        System.out.print("How many times per line: ");
        int times = input.nextInt();

        System.out.print("How many lines: ");
        int lines = input.nextInt();

        printCharacter(ch, times, lines);
    }
}
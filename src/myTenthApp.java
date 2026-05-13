import java.util.*;

public class myTenthApp {

    public static void main(String[] args) {

        int[] numbers = {1, 2, 3, 4, 5, -3, -2, -1};

        int[] result = countAndSumElements(numbers);

        System.out.println("Negative numbers: " + result[0]);
        System.out.println("Sum of positive numbers: " + result[1]);
    }

    public static int[] countAndSumElements(int[] input) {

        if (input == null || input.length == 0) {
            return new int[]{};
        }

        int negativeCount = 0;
        int positiveSum = 0;

        for (var element : input) {

            if (element < 0) {
                negativeCount++;
            }

            if (element > 0) {
                positiveSum += element;
            }
        }

        return new int[]{negativeCount, positiveSum};
    }
}
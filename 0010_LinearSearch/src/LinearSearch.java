import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author PHAM KHAC VINH
 */
public class LinearSearch {

    int inputPositiveNumber(String message) {
        Scanner scanner = new Scanner(System.in);
        // loop until user enters valid positive number
        while (true) {
            System.out.println(message);
            String input = scanner.nextLine().trim();
            try {
                int number = Integer.parseInt(input);
                // check if number is positive
                if (number > 0) {
                    return number;
                } else {
                    System.out.println("Please input positive decimal number!!");
                }
            } catch (Exception e) {
                System.out.println("Please input positive decimal number!!");
            }
        }
    }

    void generateRandomArray(int[] array) {
        Random random = new Random();
        // loop through each element to assign random value
        for (int index = 0; index < array.length; index++) {
            array[index] = random.nextInt(array.length);
        }
    }

    void searchAndDisplayIndex(int searchNumber, int[] array) {
        // loop through array to find search number
        for (int index = 0; index < array.length; index++) {
            // check if current element matches search number
            if (array[index] == searchNumber) {
                System.out.format("Found %s at index: %s\n", searchNumber, index);
                return;
            }
        }
        System.out.println("Not found !!");
    }

    void displayArray(int[] array) {
        System.out.println("The array: " + Arrays.toString(array));
    }

}

/**
 *
 * @author PHAM KHAC VINH
 */
public class Main {
    public static void main(String[] args) {
        LinearSearch linearSearch = new LinearSearch();

        // Step 1: Input number of array elements
        int numberOfArray = linearSearch.inputPositiveNumber("Enter number of array: ");

        // Step 2: Create array with input size
        int[] array = new int[numberOfArray];

        // Step 3: Generate random numbers for array elements
        linearSearch.generateRandomArray(array);

        // Step 4: Display the array
        linearSearch.displayArray(array);

        // Step 5: Input search number
        int searchNumber = linearSearch.inputPositiveNumber("Enter search number: ");

        // Step 6: Search and display index of search number
        linearSearch.searchAndDisplayIndex(searchNumber, array);
    }
}

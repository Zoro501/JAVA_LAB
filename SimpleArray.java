public class SimpleArray {
    public static void main(String[] args) {
        // Declare and initialize an integer array
        int[] numbers = {10, 20, 30, 40, 50};

        // Print the array elements
        System.out.println("Array elements:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Element at index " + i + ": " + numbers[i]);
        }

        // Calculate and print the sum of array elements
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        System.out.println("Sum of array elements: " + sum);
    }
}

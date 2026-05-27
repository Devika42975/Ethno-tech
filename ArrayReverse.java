// Program 2: Reverse an array and print it
public class ArrayReverse {
    public static void main(String[] args) {
        // Initialize array
        int[] numbers = {5, 10, 15, 20, 25};
        
        // Display original array
        System.out.println("Original array: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        
        // Reverse array
        int[] reversed = new int[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            reversed[i] = numbers[numbers.length - 1 - i];
        }
        
        // Display reversed array
        System.out.println("\nReversed array: ");
        for (int num : reversed) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}

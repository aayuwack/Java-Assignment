package Assignment1;

public class NumberSeries {
	
	public static void main(String[] args) {
        int[] odds = new int[50];
        int[] evens = new int[50];
        int oddIdx = 0, evenIdx = 0;

        // Logic to store numbers
        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) {
                odds[oddIdx++] = i;
            } else {
                evens[evenIdx++] = i;
            }
        }

        // Printing Odd Numbers
        System.out.println("Odd Numbers:");
        for (int n : odds) System.out.print(n + " ");

        // Printing Even Numbers
        System.out.println("\n\nEven Numbers:");
        for (int n : evens) System.out.print(n + " ");
    }

}

package Assignment1;

import java.util.Scanner;

public class storeandprint {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double[] prices = new double[10];
		double total = 0;
		
		System.out.println("Enter the prices of 10 books:");
		
		for (int i = 0; i<10; i++) {
			
			System.out.print("Price of book " + (i+1) + ":");
			prices[i] = sc.nextDouble();
			total += prices[i];
		}
		
		double average = total / 10;
		
		System.out.println("\n--- Summary ---");
        System.out.printf("Total Price:   %.2f\n", total);
        System.out.printf("Average Price: %.2f\n", average);

        sc.close();
		
		
	}

}

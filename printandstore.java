package Assignment1;

import java.util.Scanner;

public class printandstore {
	
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	String[] cities = new String[6];
	
	System.out.println("Enter the names of 6 cities:");
	
	for (int i = 0; i < 6; i++) {
        System.out.print("City " + (i + 1) + ": ");
        cities[i] = sc.nextLine();
    }
	
	System.out.println("\nList of Cities:");
    for (int i = 0; i < 6; i++) {
        System.out.println(cities[i]);
    }
	
}

}

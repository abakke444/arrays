/**
 * Programmer: Annikken
 * Program Description: This program gets numbers from the user and then sorts them into arrays that contains negative, odd, and even numbers.
 * Issues: None
 */
import java.util.Scanner;

public class FunWithNumbersAB {

	public static void main(String[] args) {
		Scanner reader = new Scanner (System.in);
		int number;
		int loop = 0;
		int sum = 0;
		int[] neg = new int[100];
		int[] even = new int[100];
		int[] odd = new int[100];

		System.out.println("-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-");
		System.out.println("Welcome to Arrayfun!!");
		System.out.println("-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-");
		System.out.println("");

		System.out.println("Enter a number. (or 0 to exit)");
		//negative if
		number = reader.nextInt();
		if (number < 0) {
			neg[loop] = number; //assigns number to 0 (no loops yet)
		}
		//odd or even if else if
		if (number%2 == 0) {
			even[loop] = number;
		}
		else if (number%1 == 0) {
			odd[loop] = number;	
		}

		//sum calculation
		sum = sum + number;

		loop++; //first loop (goes from 0 to 1)

		while (number != 0) {

			System.out.println("Enter another number. (or 0 to exit)");
			number = reader.nextInt();

			if (number !=0) {

				if (number < 0) {
					neg[loop] = number; //assigns number after 1st loop to 1 and then 2nd loop to 2, etc
				}

				if (number%2 == 0) {
					even[loop] = number;	
				}
				else if (number%1 == 0) {
					odd[loop] = number;	
				}
				loop++; //counts loop (goes from 1 to 2 to 3 to 4 ... etc.)
			}
			else {

			}

			//keeps track of sum
			sum = sum + number; 
		} 
		System.out.println("");
		System.out.println("-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-"); System.out.println("");
		System.out.print("Even numbers: ");
		for (int i=0;i<loop;i++) {
			if (even[i] == 0) {

			}
			else {
				System.out.print(even[i] + " ");
			}
		}

		System.out.println(""); System.out.println("");
		System.out.print("Odd numbers: ");
		for (int i=0;i<loop;i++) { //does a for loop for the amount of times looped
			if (odd[i] == 0) {
				//if the number = 0, don't print
			}
			else {
				System.out.print(odd[i] + " ");
			}
		}

		System.out.println(""); System.out.println("");
		System.out.print("Negative numbers: ");
		for (int i=0;i<loop;i++) {
			if (neg[i] == 0) {

			}
			else {
				System.out.print(neg[i] + " ");
			}
		}

		System.out.println(""); System.out.println("");
		System.out.println("Sum: " + sum);
		System.out.println("");

		System.out.println("-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-");
		System.out.println("Have a nice day!!");
		System.out.println("-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-0-");

		reader.close(); //closed the reader
	}

}

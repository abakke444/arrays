/**
 * Programmer: Annikken
 * Program Description: This program uses different ways to print arrays.
 * Issues: None
 */
import java.util.Scanner;

public class FirstArraysAB {

	public static void main(String[] args) {
		/////////////////////////////////////////Problem #1
		int[] nums = new int[15];
		nums[0] = 1;

		for (int i=0;i<nums.length;i++) {
			nums[i] = 1 + i; //added 1 + i to increase the number

		}

		printArrays(nums);

		/////////////////////////////////////////Problem #2
		int[] nums2 = new int[20]; //20 times
		nums2[0] = 30; //starts at 30

		for (int i=0;i<nums2.length;i++) {
			nums2[i] = 30 + i; //30 + i to increase the value by 30 (30+1, 30+2, 30+3, ...etc.)

		}

		printArrays(nums2);

		/////////////////////////////////////////Problem #3
		int[] nums3 = new int[50]; //50 times

		for (int i=0; i<nums3.length; i++) {
			nums3[i]=nums3.length-i; //starts at 50 then subtracts 1, 2, 3, 4...etc.
		}

		printArrays(nums3);

		/////////////////////////////////////////Problem #4
		String[] names = {"Thor", "Hans", "Shawn", "Ivan", "Harvey", "Zach", "Pedro", "Max"};

		printArrays(names);

		/////////////////////////////////////////Problem #5
		Scanner reader = new Scanner (System.in);
		String[] sport = new String[3];
		
		System.out.println("What is your favourite sport?");
		sport[0] = reader.nextLine(); //you can assign the user input to each value like this!!
		System.out.println("What is your second favourite sport?");
		sport[1] = reader.nextLine();
		System.out.println("What is your third favourite sport?");
		sport[2] = reader.nextLine();

		printArrays(sport);

		reader.close(); //closed the reader

	}

	/////////////////////////////////////////Problem #6
	public static void printArrays(int[] array) {

		//prints the int array
		for (int i=0; i<array.length; i++) {
			System.out.println(array[i]);
		}
	}


	public static void printArrays(String[] array) {

		//prints the string array
		for (int i=0; i<array.length; i++) {
			System.out.println(array[i]);
		}
	}


}

import java.util.Random;

public class arrayHW {
	
	public static void generate2D(int[][] table) {
		Random generator = new Random();
		
		for (int i=0; i<table.length; i++) {
			for (int j=0; j<table[i].length; j++) {
				table[i][j] = generator.nextInt(10) + 1;
				//add print statement in here if you want to see the output
			}

		}
		
	}

	public static void main(String[] args) {
		int highest = 0;
		int average = 0;
		int sum = 0;
		String name = null;
		int[][] table = new int[3][4];

		generate2D(table);

		for (int i=0;i<table.length;i++) {
			switch (i) {
			case 0:
				//for loop
				for (int j = 0; j<table[i].length;j++) {
					sum = sum + table[i][j];
				}
				//average calculation
				average = sum / table.length;
				System.out.println("Student 1 Average: " + average);

				//highest calculation
				if (average > highest) {
					highest = average;
					name = "Student 1";
				}
				break;
			case 1: 
				sum = 0;
				//for loop
				for (int j = 0; j<table[i].length;j++) {
					sum = sum + table[i][j];
				}
				//average calculation
				average = sum / table.length;
				System.out.println("Student 2 Average: " + average);

				//highest calculation
				if (average > highest) {
					highest = average;
					name = "Student 2";
				}
				break;
			case 2: 
				sum = 0;
				//for loop
				for (int j = 0; j<table[i].length;j++) {
					sum = sum + table[i][j];
				}
				//average calculation
				average = sum / table.length;
				System.out.println("Student 3 Average: " + average);

				//highest calculation
				if (average > highest) {
					highest = average;
					name = "Student 3";
				}
				break;
			}
		}

		System.out.println("Highest Average " + "(" + name + "): " + highest);

	}	

}





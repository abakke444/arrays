/**
 * Programmer: Annikken
 * Program Description: This program uses a method (generate2D) and Random to generate random numbers to fill in an array and then prints it out.
 * Issues: None
 */
import java.util.Random;

public class Array2DAB {
	public static void generate2D(int[][] table) {
		Random generator = new Random(); //random to generate the array
		
		for (int i=0; i<table.length; i++) {
			for (int j=0; j<table[i].length; j++) {
				
				table[i][j] = generator.nextInt(20) + 1; //generates 1 through 20
				System.out.println(table[i][j]);
				
			}

		}
		
	}
	
	public static void main(String[] args) {
		int[][] table = new int[5][4];
		
		generate2D(table); //passes the table through the generate2D method
		
		System.out.println("Have a nice day!");
	}

}

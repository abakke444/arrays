/**
 * Programmer: Annikken
 * Program Description: This program takes olympic athlete results from an input file and then prints to an outfile as well as converting minutes to seconds using a method and calculates the winner (and a randomly generated farewell message).
 * Issues: None
 */
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.Random;

public class SuperCombinedTestAB {

	public static void main(String[] args) throws FileNotFoundException {
		Scanner inFile = new Scanner (new FileReader ("athletes.txt"));
		//inFile takes info from "athletes.txt"
		PrintWriter outFile = new PrintWriter ("results.txt");
		//outFile makes "results.txt"
		Random generator = new Random();
		//generator is randomiser

		double total = 0;
		String name;
		String winner = null;
		String country;
		String winningC = null;
		int minutes; int minutes2;
		double seconds; double seconds2;
		double smallest = 99999;

		System.out.println("Welcome to Super Combined Skiing!");
		System.out.println("Calculating winner...");
		
		//for loop to simulate loading
		for (int i=0;i<3;i++) {
		System.out.println("...");
		}
		

		//while file has info
		while (inFile.hasNext()) {

			name = inFile.nextLine();
			country = inFile.nextLine();
			minutes = inFile.nextInt();
			seconds = inFile.nextDouble();
			minutes2 = inFile.nextInt();
			seconds2 = inFile.nextDouble();
			inFile.nextLine(); //indent needed to jump from the numbers line to the next athlete (since nextDouble doesn't indent)


			outFile.println(name);
			//created total variable to keep the total amount of seconds
			total = minToSecs(minutes) + minToSecs(minutes2) + seconds + seconds2;
			outFile.println("Total: " + total);
			outFile.println(" "); //just to have space between each athlete
			
			//calculates the smallest amount of seconds (shortest time = winner)
			if (total < smallest) {

				smallest = total;
				winner = name;
				winningC = country;

			}
		}

		System.out.println("Gold Medalist: " + winner);
		System.out.println(winningC);
		System.out.println(smallest);
		
		System.out.println("------------------------------------------");

		//randomly generates from 1-3
		int random = generator.nextInt(3) + 1;

		//switch to have a random message from 1-3
		switch (random) {

		case 1:
			System.out.println("See you later! Have a nice day!");
			break;
		case 2:
			System.out.println("Hasta luego! Que tenga un buen día!");
			break;
		case 3:
			System.out.println("Bis später! Hast einen guten Tag!");
			break;
		default: //this is to check if the randomiser calculation was incorrect
			System.out.println("Out of bounds!");
			break;

		}
		
		System.out.println("------------------------------------------");

		//closed inFile and outFile
		inFile.close();
		outFile.close();

	}

	//calculates from minutes to seconds
	public static double minToSecs(int minutes) {

		return 60 * minutes;

	}
}



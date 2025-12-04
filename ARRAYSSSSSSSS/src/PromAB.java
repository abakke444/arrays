import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Programmer: Annikken
 * Program Description: This program uses an arraylist of arrays to put students into busses. The students are dependent on user input and the busses will be created according to the number of students (and seats). The user will then choose what bus array they want to look into.
 * Issues: None
 */

public class PromAB {

	public static void main(String[] args) {
		Scanner reader = new Scanner (System.in);

		final int NUMSEATS = 72;
		ArrayList <String[]> busses = new ArrayList <String[]>();

		int students;
		int counter = 0;
		int whatBus = 0;
		int busCounter = 0; //busCounter is designed to be the manipulatable i in the for loop

		System.out.println("How many students attending prom?");
		students = reader.nextInt();

		//this is to initialise the bus array
		String[] bus = new String [NUMSEATS];

		for (int i=0;i<students;i++) {	//for loop to fill the array

			busCounter++; //busCounter goes from 0 to 1 on first loop, however, the busCounter later immediately goes back to 0 due to if statement

			if (i % NUMSEATS == 0) {
				//busCounter resets so bus[busCounter] does not go out of bounds.
				busCounter = 0;

				//bus array gets added to the busses array-arraylist
				busses.add(bus); 
				//this will cause busses[0] to be empty because it has been added before it has been filled (this won't matter because there is no bus 0 anyways)

				//bus array then gets reset
				bus = new String [NUMSEATS];

				//counter to keep track of busses
				counter++;
				System.out.println("Students on bus " + (counter));
			}
			System.out.println("Enter Name:");
			if (i == 0) { //java moment
				reader.nextLine();
			}

			//busCounter instead of i so it can be manipulated
			bus[busCounter] = reader.nextLine();

			
			if (i == (students-1)) {
				//will add the last set of students into bus (counts for both even and uneven)
				for (int j=0;j<NUMSEATS;j++) {
					//this fills any null with "N/A" (extra empty seats are "N/A" instead of "null")
					if (bus[j] == (null)) {
						bus[j] = "N/A";
					}
				}
				busses.add(bus);
			}
		}

		System.out.println("You will have " + counter + " busses going to the prom!");
		System.out.println("What bus would you like to print?");

		whatBus = reader.nextInt();

		//this will assure the user that the filled arraylist starts at [1] and not [0] (and other out-of-bounds things)
		while (whatBus <= 0 || whatBus > busses.size()) {
			System.out.println("Select a valid bus!");
			whatBus = reader.nextInt();
		}



		//grabbing the specific bus that the user inputted and prints it
		for (int i=whatBus;i>=whatBus;i--) {
			System.out.println(Arrays.toString(busses.get(i)));
		}

		System.out.println("Have a nice day!");

		reader.close(); //closed the reader

	}

}
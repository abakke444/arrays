/**
 * Programmer: Annikken
 * Program Description: This program puts several students into an arraylist and then removes some depending on factors like random chance ("detention") and first letter.
 * Issues: None
 */
import java.util.ArrayList;
import java.util.Random;

public class reviewAB {

	public static void main(String[] args) {
		Random generator = new Random();

		ArrayList<String> names = new ArrayList <String> ();
		
		//all students currently taking java
		names.add("Cole Buttafoco");
		names.add("Peyton Fernandes");
		names.add("Benjamin Manchester-Howell");
		names.add("Ryan Morgan");
		names.add("Holly Nichols");
		names.add("Dimitrios Passias");
		names.add("Jonathan Pearson"); 
		names.add("Anthony Robbins");
		names.add("Elisha Rogatch");
		names.add("Tiffany Semexant");
		names.add("Evan Seuffert");
		names.add("Aidan Sullivan");
		names.add("Annikken Bakke");
		
		System.out.println(names);
		System.out.println(names.size());
		
		//I must be removed
		names.remove("Annikken Bakke");
		
		//People who took java previously
		names.add("John Morrissey");
		names.add("Muhannad");
		
		System.out.println(names);
		System.out.println(names.size());
		
		//generates the detention index
		int detention = generator.nextInt(names.size()); //is this correct?
		System.out.println(names.get(detention) + " has detention and has been removed.");
		
		names.remove(detention);
		
		//removes all people whose 1st character starts with A
		for (int i=0;i<names.size();i++) {
			if (names.get(i).charAt(0) =='A') {
				names.remove(i);
			}	
		}
		
		System.out.println("All the people whose names start with the letter 'A' have been removed.");
		System.out.println(names);
		System.out.println(names.size());

		
		System.out.println("Have a nice day!");
	}

}

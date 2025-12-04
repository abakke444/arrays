/**
 * Programmer: Annikken
 * Program Description: This program plays with array lists.
 * Issues: None
 */
import java.util.ArrayList;

public class arraytest {

	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList <String> ();
		
		list.add("poopoo");
		list.add("cheesecheese");
		list.add("feefee");
		
		System.out.println("Initial size of list: " +  list.size()); 

		//you can assign your array spot to a variable
		String chinee = list.get(1); //0, ->1<-, 2
		
		System.out.println("Position of list: " +  chinee); 
		System.out.println("Despite being the 2nd position, cheesecheese is actually marked as: " + list.indexOf(chinee));
		System.out.println("Spot 0: " + list.get(0));
		
		list.remove(0);
		
		//list size is now smaller
		System.out.println("Initial size of list: " +  list.size()); 
		System.out.println("Spot 0: " + list.get(0)); //the 2nd position is now the first position 0 <- 1
		
		list.clear();
		
		System.out.println("Initial size of list: " +  list.size()); 
		
		list.add("poopoo");
		list.add("cheesecheese");
		list.add("feefee");
		
		//new style
		for (String item : list) {
		    System.out.println(item);
		}
		//old style
		for (int i=0;i<list.size();i++)
			System.out.println (list.get(i));

	}

}

/**
 * Programmer: Annikken
 * Program Description: This program finds ways to remove things from arraylists.
 * Issues: None
 */
import java.util.ArrayList;

public class ArrayListRemove {

	public static void main(String[] args) {
		ArrayList<Integer> alist = new ArrayList <Integer> ();
		ArrayList<String> blist = new ArrayList <String> ();
		ArrayList<Integer> clist = new ArrayList <Integer> ();

		alist.add(1);

		//using a for loop to add each even number to alist
		for (int i=2; i<=6;i+=2) {
			alist.add(i);
		}

		System.out.println("Original: " + alist);

		/*errors out
		for (int num: alist) {
			if (num%2==0) {
				alist.remove(num);
			}
		}
		
		System.out.println(alist);
		 */

		//int num: alist doesn't work for this
		for (int num=0;num<alist.size();num++) {
			if (alist.get(num)%2==0) {
				alist.remove(num);
				num--; //num-- needed
			}
		}
		System.out.println("New version (1st method): " + alist);

		//int num: alist doesn't work for this either
		for (int num=0;num<alist.size();num++) {
			if (alist.get(num)%2==0) {
				clist.add(alist.get(num));
			}
		}
		alist.removeAll(clist);
		//this one is the best and cleanest

		System.out.println("New version (2nd method): " + alist);
		
		System.out.println("Have a nice day!");
	}

}

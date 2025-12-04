import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;


public class thesegradesdontmakesense {

	public static void main(String[] args) throws FileNotFoundException {
		Scanner inFile = new Scanner (new FileReader ("grades.txt"));
		//inFile takes info from "studentinfo.txt"

		int[] stats = new int[5];

		for (int i=0;i<stats.length;i++) { 
			stats[i] = inFile.nextInt();
		}

		int[] forensix = new int[5];

		for (int i=0;i<stats.length;i++) { 
			forensix[i] = inFile.nextInt();
		}

		double kid = avg(stats);

		System.out.println("(rounded) Stat grade avg: " + Math.round(kid));
		System.out.println("(not rounded) Stat grade avg: " + kid);

		kid = avg(forensix);

		System.out.println("------------------------------------------------------");
		System.out.println("(rounded) Forensix grade avg: " + Math.round(kid));
		System.out.println("(not rounded) Forensix grade avg: " + kid);
		System.out.println(" ");
		System.out.println("??????????????????????????????????????????????????????");
		System.out.println("Stats grade shown on Powerschool: 79");
		System.out.println("Forensix grade shown on Powerschool: 80");
		System.out.println("??????????????????????????????????????????????????????");

		inFile.close();
	}

	public static double avg(int[] array) {
		int sum = 0;
		for (int value : array) {
			sum += value;
		}
		return (double) sum / array.length;
	}

}

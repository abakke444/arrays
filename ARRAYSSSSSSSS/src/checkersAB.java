import java.util.Scanner;

/**
 * Programmer: Annikken
 * Program Description: This program makes a checkerboard.
 * Issues: None
 */
public class checkersAB {

	//checkValidSelect is for the one you're selecting
	public static boolean checkValidSelect(int row1, int col1) {
		if (row1 > 8 || col1 > 8) {
			return false;
		}
		return true;
	}
	
	//this code i cannot comprehend i tried doing a check for there being a piece (table !=0) and it still read as false even though there wasn't anything there
	public static boolean IfPiece(int table) { 
		//it doesn't like passing 2d arrays it only passes it as an int
		if (table == 0) {
			//this works for it not having a piece and there being a piece at the same time... i don't know how and i don't know why. it's driving me nuts
			return false;
		}
		return true;
	}

	public static void tableTest(int table) { //table needs to be int for some reason
		System.out.println(table);
	}
	//this checks if the inputted table value doesn't have a 0
	//public static boolean tableNotFull(int table) { //table needs to be int for some reason
	//if (table == 0) {
	//this means the value of table[row][col] has something other than 0 in it
	//return false;
	//}
	//return true;
	//}

	//checkValidMove is for the place you want to move to
	public static boolean checkValidMove(int row2, int col2, int row1, int col1) {
		if (row2 > 8 || col2 > 8) {
			return false;
		}
		else if (row1 == row2 && col1 == col2) {
			return false;
		}
		return true;
	}

	public static void main(String[] args) {
		Scanner reader = new Scanner (System.in);

		int[][] table = new int[8][8];

		//for loop for row
		for (int i=0; i<table.length; i++) {
			//for loop for column
			for (int j=0; j<table[i].length; j++) {
				//switch the row
				switch (i) {
				case 0: //row 0
					if (j%2==0) { //if the column is even
						table[i][j] = 1; //make it a 1
					}
					else {
						table[i][j] = 0; //if not make 0
					}
					System.out.print(table[i][j] + " ");
					break;
				case 1:
					if (j%2==0) {
						table[i][j] = 0;
					}
					else {
						table[i][j] = 1;	
					}
					if (j == 0) { //start at next line
						System.out.println("| " + (i-1));
					}
					System.out.print(table[i][j] + " ");
					break;
				case 2:
					if (j%2==0) {
						table[i][j] = 1;
					}
					else {
						table[i][j] = 0;	
					}
					if (j == 0) {
						System.out.println("| " + (i-1));
					}
					System.out.print(table[i][j] + " ");
					break;
					//open space
				case 3: 
				case 4:
					table[i][j] = 0;
					if (j == 0) {
						System.out.println("| " + (i-1));
					}
					System.out.print(table[i][j] + " ");
					break;
				case 5:
					if (j%2==0) {
						table[i][j] = 0;
					}
					else {
						table[i][j] = 1;	
					}
					if (j == 0) {
						System.out.println("| " + (i-1));
					}
					System.out.print(table[i][j] + " ");
					break;
				case 6:
					if (j%2==0) {
						table[i][j] = 1;
					}
					else {
						table[i][j] = 0;	
					}
					if (j == 0) {
						System.out.println("| " + (i-1));
					}
					System.out.print(table[i][j] + " ");
					break;
				case 7:
					if (j%2==0) {
						table[i][j] = 0;
					}
					else {
						table[i][j] = 1;	
					}
					if (j == 0) {
						System.out.println("| " + (i-1));
					}
					System.out.print(table[i][j] + " ");
					break;
				}

			}

		}
		System.out.println("| " + 7); //it makes up a whole new row that isnt in my switch case!?!!?
		System.out.println("-----------------");
		System.out.println("0 " + "1 " + "2 " + "3 " + "4 " + "5 " + "6 " + "7");

		int row1;
		int col1;
		int row2;
		int col2;

		System.out.println(" ");

		/////////////////////////////////////////////////////////////////////////////////////////////SELECT

		//this checks if the row and column you are selecting is out of bounds
		do {
			System.out.println("Please enter the row that the piece you want to select is in.");
			row1 = reader.nextInt();

			System.out.println("Please enter the column that the piece you want to select is in.");
			col1 = reader.nextInt();

		} while (checkValidSelect(row1, col1) == false);

		//this checks if your piece has a 1 in it (there is a piece in ur board)
		while (IfPiece(table[col1][row1]) == false) {
			//this checks if out of bounds (yes i am doing a do while loop in a while loop)
			do {
				System.out.println("There is nothing here.");
				System.out.println("Please enter the row that the piece you want to select is in.");
				row1 = reader.nextInt();

				System.out.println("Please enter the column that the piece you want to select is in.");
				col1 = reader.nextInt();

			} while (checkValidSelect(row1, col1) == false);
		}


		/////////////////////////////////////////////////////////////////////////////////////////////MOVE

		do {
			System.out.println("Please enter the row of the place you want to move your piece to.");
			row2 = reader.nextInt();

			System.out.println("Please enter the column of the place you want to move your piece to.");
			col2 = reader.nextInt();

		} while (checkValidMove(row2, col2, row1, col1) == false);

		//this checks if your piece has a 1 in it (there is a piece in ur board)
		while (IfPiece(table[col2][row2]) == false) {
			//this checks if out of bounds (yes i am doing a do while loop in a while loop)
			do {
				System.out.println("There is something here.");
				System.out.println("Please enter the row of the place you want to move your piece to.");
				row2 = reader.nextInt();

				System.out.println("Please enter the column of the place you want to move your piece to.");
				col2 = reader.nextInt();

			} while (checkValidMove(row2, col2, row1, col1) == false);
		}

		//if table is empty, change the values of the inputted rows and columns
			table[row1][col1] = 0;
			table[row2][col2] = 1;
		System.out.println(" ");

		for (int i=0; i<table.length; i++) {
			for (int j=0; j<table[i].length; j++) {
				if (j==0) {
					//System.out.println("| " + (i));
					System.out.println(" ");
				}
				System.out.print(table[i][j] + " ");
			}
		}
		reader.close(); //closed the reader
	}
}
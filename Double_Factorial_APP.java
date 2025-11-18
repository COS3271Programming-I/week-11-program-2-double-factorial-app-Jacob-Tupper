package double_factorial_app;

import java.io.PrintStream;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Double_Factorial_APP {
	static Scanner usin = new Scanner(System.in);
	
	static int checker() {
		PrintStream so = System.out;
		
		int number = 0;
		String TRASH;
		
		while (1==1) {
			try {
			//Asking user for their input
			so.print("Enter a integer to be double Factorialized: ");
			number = usin.nextInt();
			if (number>0)return number;
			else {so.print("\nIncorrect input please enter a number above 0\n");continue;}
			}
			catch(InputMismatchException e) {
				so.print("\nIncorrect input please try again\n");
				TRASH = usin.nextLine();
				continue;
			}
	
		}
		
	}
	
	static int Double_FAC(int val) {
			if (val == 0 || val == -1) {
				return 1;
			}
			
			return Double_FAC(val-2)*val;
	}
	
	public static void main(String[] args) {
		//Created Variables
				PrintStream so = System.out;
				int number = 0, total = 0;
				
				//Asking user for their input
				number = checker();
				
				total = Double_FAC(number);
				
				//Prints the final value
				so.printf("The total after double factorial is %d", total);
				}		
	}


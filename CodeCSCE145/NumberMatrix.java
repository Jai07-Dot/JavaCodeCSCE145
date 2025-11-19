//by Jaira Settles
import java.util.Scanner; 

public class NumberMatrix {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); // Greet User
		System.out.println("Hello, its time to do a number matrix");
		System.out.println("Please enter the length");
		int length = sc.nextInt();
		System.out.println("Please enter the width");
		int width= sc.nextInt();
		// Create matrixs
		int[][] matrix1 = new int [length][width];
		int[][] matrix2 = new int [length][width];
		int[][] results = new int [length][width];
		// ask user to fill in the first matrix
		if (length== width) {
	System.out.println("Enter values for first matrix"); 

	for (int i = 0; i < length; i++) { 
		for (int j = 0; j < width; j++) {
		System.out.println("Enter value at index"+i+"and"+j); 
		matrix1[i][j] = sc.nextInt();
		}
	}// ask user to fill in the second matrix
	for (int i = 0; i < length; i++) {
		for (int j = 0; j < width; j++) {
		System.out.println("Enter value at index"+i+"and"+j); 
		matrix2[i][j] = sc.nextInt();
		}
	}
	
	// adding them together
	for (int i = 0; i < length; i++) { 
		for (int j = 0; j < width; j++) 
		results [i][j] = matrix1[i][j]+ matrix2[i][j];
		}
		// Create the result
		System.out.println("results after adding"); 
		for (int i = 0; i < length; i++) { 
			for (int j = 0; j < width; j++)
			System.out.println(results[i][j]+"");
		}
	}
	else {System.out.println("Error");
		
	}
		System.out.println();
		sc.close();
	}
}



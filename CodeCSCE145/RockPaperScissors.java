// By Jaira Settles
import java.util.Scanner;
import java.util.Random;//Create computer Scanner
public class RockPaperScissors {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	Random rand = new Random(); //Creates Scanner
	System.out.println("Are you ready to play a fun little game called Rock, Paper, Scissors!");
	String choice = sc.nextLine(); //Scans users choice
	boolean playagain= (true);
	while(playagain) { 
		int userScore = 0;
		int compScore = 0;
		//Only 3 Rounds
		for (int round = 1; round <= 3; round++) {
			System.out.println();
			System.out.println("Round" + round + "- Enter Rock, Paper, Scissors");
			String userChoice = sc.nextLine();
			int compNum = rand.nextInt(3);
			String compChoice ="";
			if (compNum == 0) {
			compChoice = "Rock";
			}//closes if statement
			else if (compNum == 1) {
				compChoice = "Paper";	
				}//closes else if
			else {
				compChoice = "Scissors";	
			}// close else
			//close for loop
		//closes while loop
	System.out.println("Computer Choice: " + compChoice);
	// Now decide a winner
	if (userChoice.equalsIgnoreCase("Rock") && compChoice.equalsIgnoreCase("Scissors") ||
	userChoice.equalsIgnoreCase("Paper") && compChoice.equalsIgnoreCase("Rock") ||
	userChoice.equalsIgnoreCase("Scissors") && compChoice.equalsIgnoreCase("Paper")) {
		System.out.println("You Have won this Round");
		userScore++;
	}// Creates a condition for the computer
	else if (compChoice.equalsIgnoreCase("Rock") && userChoice.equalsIgnoreCase("Scissors")
	|| compChoice.equalsIgnoreCase("Paper") && userChoice.equalsIgnoreCase("Rock")
		|| compChoice.equalsIgnoreCase("Scissors") && userChoice.equalsIgnoreCase("Paper")) {
		System.out.println("Computer has won this Round");
		compScore++;
	}// If the computer choice is = to user it creates a tie
	else if (userChoice.equalsIgnoreCase(compChoice)){
		System.out.println("You have tied");
	}
		else {
		System.out.println("invaild input try again");
	}
		}// end for loop
	System.out.println("Final Scores: Computer " + compScore +
			" | you " + userScore);
	if (userScore > compScore) {
		System.out.println("You Have Won");
	}
	else if (compScore > userScore) {
		System.out.println("Computer Has Won");
		}
	else {
		System.out.println("The game is a tie");
	}
	// ask user to play again
	System.out.println("Would you like to play again, (Yes/No)");
	String answer = sc.nextLine();
	if (!answer.equalsIgnoreCase("Yes")) {
		playagain = false;
		}
	}// ends while
	System.out.print("Play again soon");
	sc.close();

}//closes PSV
}//closes PC

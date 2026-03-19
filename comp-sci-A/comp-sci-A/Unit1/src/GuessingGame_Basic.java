import java.util.Scanner;

/**
 * @author Mr. Lum
 * 
 * This will become a basic guessing game.
 * 
 * A guessing game is when one player thinks of a number, 
 * and another makes attempts to figure out what that number is.
 * In our version of a guessing game, you, the programmer,
 * have to manually change the value of the answer number variables.
 * This allows us to control the values and ensure
 * 		our if statements are correctly working.
 * 
 * Some things we have to consider are:
 * - What are the pieces of information that we'll have to keep track of?
 * 		- (This informs us about how many / what the names of variables will be)
 * - What are the data types of those pieces of information?
 * 		- (This informs us about what those variables will be)
 * - How will we know if a user is correct or not?
 * 		- (This informs what sorts of code we will use)
 * 
 * 
 * Before each task is a conveniently-formatted description
 * of the task to accomplish for that exercise.
 * Each successive task leads you closer to the structure 
 * of a better guessing game, using more advanced and 
 * diverse programming techniques.
 */
public class GuessingGame_Basic {

	public static Scanner scan = new Scanner(System.in);
	
	/*
	 *	Task 0)
	 *
	 * 	Set up a guessing game in which the program uses the readInt
	 * 	method and stores it in a variable.
	 * 	The answer should be manually entered by the programmer
	 * 	and stored in a variable.
	 * 	If the guesser guesses the correct number, 
	 * 		then print out a congratulations message.
	 * 	If the guesser does not guess the correct number, 
	 * 		then print out a message asking them to try again.
	 */
	public static void task0() {
		System.out.println("Task 0");
		System.out.print("Enter the number to be guessed: ");
		//set up an answer variable
		int Num = readInt();
		//set up a guess variable and set its value to a call to readInt()
		System.out.print("Enter your guess: ");
		int guessNum = scan.nextInt();
		//set up your if statement logic
		if (guessNum == Num) {
			System.out.println("CORRECT!");
		} else {
			System.out.println("Incorrect...");
		}
		}
	/*
	 * Task 1)
	 * An alteration of Task 0.
	 * 
	 * If the guesser guesses the correct answer,
	 * 		then print out a congratulations message.
	 * If the guesser does not guess the correct number, 
	 * 		then compare the value of the guess to the answer.
	 * 		If the guess is less than the answer,
	 * 			then print out a message telling them to try a higher guess.
	 * 		If the guess is greater than the answer,
	 * 			then print out a message telling them to try a lower guess.
	 */
	public static void task1() {
		System.out.println("Task 1");
		System.out.print("Enter the number to be guessed: ");
		int Num = readInt();
		System.out.print("Enter your guess: ");
		int guessNum = scan.nextInt();
		if (guessNum == Num) {
			System.out.println("CORRECT!");
		} else if (guessNum <= Num) {
			System.out.println("Too Low...");
		} else if (guessNum >= Num) {
			System.out.println("Too High...");
		}
		}
	

	/*
	 *  Task 2)
	 *  An alteration of Task 0.
	 *  If the guesser guesses the correct answer,
	 *  	then print out a congratulations message.
	 *  Otherwise,
	 *  	print out a message telling them to try again.
	 */
	public static void task2() {
		System.out.println("Task 2");
		System.out.print("Enter the number to be guessed: ");
		int Num = readInt();
		System.out.print("Enter your guess: ");
		int guessNum = scan.nextInt();
		if (guessNum == Num) {
			System.out.println("CORRECT!");
		} else {
			System.out.println("Incorrect...Try Again");
		}
		}

	/*
	 *  Task 3)
	 *  A sort of combination of Task 1 and Task 2.
	 *  If the guesser guesses the correct answer,
	 *  	then print out a congratulations message.
	 *  Otherwise,
	 *  	If the guess is less than the answer,
	 *  		then print out a message telling them to try a higher guess.
	 *  	Otherwise,
	 *  		print out a message telling them to try a lower guess.
	 */
	public static void task3() {
		System.out.println("Task 3");
		System.out.print("Enter the number to be guessed: ");
		int Num = readInt();
		System.out.print("Enter your guess: ");
		System.out.println(Num);
		int guessNum = scan.nextInt();
		if (guessNum == Num) {
			System.out.println("CORRECT!");
		} else if (guessNum <= Num) {
			System.out.println("Too Low...Try a Higher Guess");
		} else if (guessNum >= Num) {
			System.out.println("Too High...Try a Lower Guess");
		}
	}
	/*
	 *  Task 4)
	 *  A refinement of Task 3.
	 *  
	 *  If the guesser guesses the correct answer,
	 *  	then print out a congratulations message.
	 *  Otherwise, if the guess is less than the answer,
	 *  	then print out a message telling them to try a higher guess.
	 *  Otherwise,
	 *  	print out a message telling them to try a lower guess.
	 *  
	 *  "hey! where's my method?"
	 *  i want YOU to write the method,
	 *  including the header and brackets!
	 */
	public static void task4() {
		System.out.println("Task 4");
		System.out.print("Enter the number to be guessed: ");
		int Num = readInt();
		System.out.print("Enter your guess: ");
		int guessNum = scan.nextInt();
		if (guessNum == Num) {
			System.out.println("CORRECT!");
		} else if (guessNum <= Num) {
			System.out.println("Too Low...Try a Higher Guess");
		}else if (guessNum >= Num) {
			System.out.println("Too High...Try a Lower Guess");
		}
	}
	
	
	
	/*
	 * 	OPTIONAL Task 5)
	 * 	Basically the same as Task readInt, except instead
	 *  	of the programmer manually typing in 
	 *  	the answer, it uses a random integer for the answer.
	 */

	public static int readInt() 
	{
		int value = 0;
		try {
			value = scan.nextInt();
		} catch (Exception e) {System.out.println(e);}
		return value;
	}

	public static void main(String[] args) {
		//task0();
		//task1();
		//task2();
		//task3();
		task4();
		//task5();
		//You should put code that calls task4() also
		
		
		//leave this line here so that there are fewer issues
		scan.close();
	}
}
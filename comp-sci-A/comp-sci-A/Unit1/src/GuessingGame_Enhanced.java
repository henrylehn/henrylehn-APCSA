import java.util.Scanner;
public class GuessingGame_Enhanced {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int Continue = 0;
        while (Continue != -1) {
        int attemptGuess = 0;
        int guessNum = 0;
        int bestScore = 0;
        while (guessNum != -1) {
        System.out.print("Enter the positive integer to be guessed: ");
        int Num = scan.nextInt();
		System.out.print("Enter your positive integer guess: ");
		guessNum = scan.nextInt();
		while (guessNum != Num) {
			System.out.print("Incorrect! Enter a new guess: ");
            guessNum = scan.nextInt();
            attemptGuess++;
        }
		}
        System.out.println("CORRECT!");
        if (bestScore > (attemptGuess + 1)) {
            bestScore = (attemptGuess + 1);
        }
        System.out.println("Number of attempts: " + (attemptGuess + 1));
        System.out.println("Best score so far: " + bestScore);
        System.out.print("Enter -1 to quit or any other number to play again: ");
        Continue = scan.nextInt();

        attemptGuess = 0;
    }
        scan.close();
    }
}


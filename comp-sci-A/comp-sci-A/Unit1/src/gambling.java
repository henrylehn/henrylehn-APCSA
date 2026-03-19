import java.util.Scanner;

public class gambling {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("Enter the first integer: ");
        int num1 = input.nextInt();
        System.out.print("Enter the second integer: ");
        int num2 = input.nextInt();
        System.out.print("Enter the third integer: ");
        int num3 = input.nextInt();
        System.out.print("Enter the fourth integer: ");
        int num4 = input.nextInt();
        System.out.print("Enter the fifth integer: ");
        int num5 = input.nextInt();
        System.out.println(num1 + " " + num2 + " " + num3 + " " + num4 + " " + num5);
        int randomNum1 = (int)(Math.random() * 10);
        int randomNum2 = (int)(Math.random() * 10);
        int randomNum3 = (int)(Math.random() * 10);
        int randomNum4 = (int)(Math.random() * 10);
        int randomNum5 = (int)(Math.random() * 10);
        System.out.println("The random numbers are: " + randomNum1 + " " + randomNum2 + " " + randomNum3 + " " + randomNum4 + " " + randomNum5);
        int matches = 0;
        if (num1 == randomNum1) {
            matches++; 
        }
        if (num2 == randomNum2) {
            matches++; 
        }
        if (num3 == randomNum3) {
            matches++;
        }
        if (num4 == randomNum4) {
            matches++;
        }
        if (num5 == randomNum5) {
            matches++;
        }
        if (matches >= 3) {
            System.out.println("You win!");
        } else {
            System.out.println("You lose!");
        }
        input.close();
    }

}

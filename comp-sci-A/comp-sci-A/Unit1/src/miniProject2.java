import java.util.Scanner; 

public class miniProject2 {
    public static void main(String[] args) {
        //accept input for a string, use random math class to pick a number between 0 and the length of the string and save it as a variable, then present the number
        //and the character at that position in the string
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String StringInput = input.nextLine();
        int stringLength = StringInput.length();
        int randomNum = (int)(Math.random() * stringLength);
        String randomChar =StringInput.substring(randomNum + 1, randomNum + 2);
        System.out.println("The length of the string is: " + stringLength);
        System.out.println("The random number is: " + randomNum);
        System.out.println("The " + randomNum + "th character is: " + randomChar);
        input.close();
    }
    
}

import java.util.Scanner;


public class NumberEntry {
    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
        System.out.print("Enter the first number (integer): ");
      int FirstNum = input.nextInt();
        System.out.println("You entered: " + FirstNum);
        System.out.print("Enter the second number (double): ");
      double SecondNum = input.nextDouble();
      System.out.println("You entered: " + SecondNum);
      System.out.println();
      System.out.println("The sum is: " + (FirstNum + SecondNum));
      System.out.println("The product is: " + (FirstNum * SecondNum));
      System.out.println("The difference is: " + (FirstNum - SecondNum));
      System.out.println("The quotient is: " + (FirstNum / SecondNum));
      System.out.println();
      input.close();
    }
}

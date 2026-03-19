import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
    System.out.println("Calculator");
    String operatorString = "+-*/aspt";
    Scanner input = new Scanner(System.in);
    System.out.print("Standard, Suprise Me: ");
    String userInput = input.nextLine();
    if (userInput.equals("Suprise Me") || userInput.equals("suprise me")) {
    Double randomNum1 = (Math.random()*400-200);
    int randomOperatorint = (int)(Math.random()*8);
    String randomOperator = operatorString.substring(randomOperatorint, randomOperatorint + 1);
    Double randomNum2 = (Math.random()*400-200);
    System.out.print("Enter the first number: " + randomNum1);
    input.nextLine();
    System.out.print("Enter the operator: ");
    if (randomOperator.indexOf("+") != -1) {
        System.out.print("+");}
    else if (randomOperator.indexOf("-") != -1) {
        System.out.print("-");}
    else if (randomOperator.compareTo("*") != 0) {
        System.out.print("*");}
    else if (randomOperator.compareTo("/") != 0) {
        System.out.print("/");}
    else if (randomOperator.equals("a")) {
        System.out.print("a");}
    else if (randomOperator.equals("s")) {
        System.out.print("s");}
    else if (randomOperator.equals("p")) {
        System.out.print("p");}
    input.nextLine();
    System.out.print("Enter the second number: " + randomNum2);
    input.nextLine();
     if (randomOperator.equals("+")) {
        System.out.println(randomNum1 + randomNum2);
    } else if (randomOperator.indexOf("-") != -1) {
        System.out.println(randomNum1 - randomNum2);
    } else if (randomOperator.indexOf("*") != -1) {
        System.out.println(randomNum1 * randomNum2);
    } else if (randomOperator.compareTo("/") != 0) {
        System.out.println(randomNum1 / randomNum2);
    } else if (randomOperator.compareTo("a") != 0) {
        System.out.println(Math.abs(randomNum1));
    } else if (randomOperator.equals("s")) {
        System.out.println(Math.sqrt(randomNum1));
    } else if (randomOperator.equals("p")) {
        System.out.println(Math.pow(randomNum1, randomNum2));    
    }else {
        System.out.println("Invalid operator");
    }
    } else {
    System.out.print("Enter the first number: ");
    double num1 = input.nextDouble();
    System.out.print("Enter the operator (+, -, *, /, abs, sqrt, pow, trunc): ");
    String operator = input.next();
    if (operator.equals("sqrt") || operator.equals("abs")) {
       if (operator.equals("abs")) {
        System.out.println("The result is: " + Math.abs(num1));
       } else if (operator.equals("sqrt")) {
        if (num1 >= 0) {
            System.out.println("The result is: " + Math.sqrt(num1));
        } else {
            System.out.println("Error: Cannot compute square root of a negative number");
        }
    } 
    } else{
        if (operator.equals("trunc")) {
            System.out.print("enter the desired decimal place: ");
            int decimalPlace = input.nextInt();
            String num1String = "" + num1;
            String truncNum = num1String.substring(0, decimalPlace + 1);
            System.out.println("The result is: " + truncNum);
        } else {
    System.out.print("Enter the second number: ");
    double num2 = input.nextDouble();
    if (operator.equals("+")) {
        System.out.println("The result is: " + (num1 + num2));
    }
    if (operator.equals("-")) {
        System.out.println("The result is: " + (num1 - num2));
    }
    if (operator.equals("*")) {
        System.out.println("The result is: " + (num1 * num2));
    }
    if (operator.equals("/")) {
        if (num2 != 0) {
            System.out.println("The result is: " + (num1 / num2));
        } else {
            System.out.println("Error: Division by zero");
        }
    } 
    if (operator.equals("pow")) {
        System.out.println("The result is: " + Math.pow(num1, num2));
    }
    }     
    }
    input.close();
    }
    }
}
//
 // @author Mr Lum
 // 
 // Practice with:
 // - creating arrays of varying data types
 // - creating arrays of varying sizes
 // - accessing values from arrays in a variety of indices
 // - changing values at varying indices in arrays
 //
 //
public class ArrayCreationPractice {
@SuppressWarnings("unused")
public static void main(String[] args) {
//Array Creation
// 
// Example: Code that creates a string
// array of size 7
//
String[] strArray = new String[7];

int[] intArray = new int[5];

double[] doubArray = new double[40];

//
// Practice: Write code that creates a Circle
// array of size 3
// 
// TIP: Make sure a Circle class is also in this
// package
//
int[] intArray2 = new int[] {1,2,3,4,5,6,7,8,9};
//
//Array Access
//
// Example: Code that accesses the 4th value in
// strArray
//
System.out.println(strArray[3]);
//
// Print the first number of your integer array.
System.out.println(intArray[0]);
//
// Print the last number of your double array.
System.out.println(doubArray[40]);
//
//
// Practice: Write code that accesses the second
// value in your Circle array
//
//Setting values in Arrays
//
// Example: Code that sets the value of the first
// value in the string array
//
strArray[0] = "a string";
//
// Practice: Write code that changes the first
// value in your integer array to a random integer
// between 0 and 9
intArray[0] = (int) (Math.random()*9);
//
// Practice: Write code that changes the last
// value in your double array to pi from the Math
// class
//
//
// Practice: Write code that sets the second
// value in your Circle array to a Circle with
// properties of your choice
//
//
// Practice: Write code that sets the last value
// of the integer array to the first value from
// the same array.

intArray[5] = intArray[0];
// 
// Do not hardcode the value; use the code that we
// learned for accessing values
//
}
}
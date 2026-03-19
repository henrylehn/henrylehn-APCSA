/**
 * @author Mr. Lum
 * 
 * A program to help you learn basic algorithms
 * and practice writing variations on those algorithms.
 * Focuses on traversing arrays using for loops, and
 * using if statements to do different actions depending
 * on the specific value.
 *
 * Something about this seems... familiar.
 *
 */

public class AlgorithmsWithArrays {

	/*
	 * BASIC ALGORITHM: Printing values from an array
	 * (of strings)
	 * 
	 * Traverses the array, element by element, and prints
//	 * each value.
//	 */
	public static void printArray(String[] str) {
		for (int i = 0; i < str.length; i++)
		{
			System.out.println(str[i]);
		}
	}
	
	/*
	 * PRACTICE 0:
	 * Traverses the array and prints every other value.
	 * Basically, prints only the even-indexed values.
	 * 
	 * HINT: How can we adjust the basic algorithm for
	 * printing every value?
	 */
	public static void printOtherLetter(String[] str) {
		for (int i = 0; i < str.length; i+=2)
		{
			System.out.println(str[i]);
		}
	}
	
	/*
	 * PRACTICE 1:
	 * Traverses the array, value by value, and 
	 * if the value is an e, prints it.
	 * 
	 * HINT: How can we adjust the basic algorithm for
	 * printing every value?
	 * HINT: What if statements are necessary?
	 */
	public static void printEs(String[] str) {
		for (int i = 0; i < str.length; i++){

			for (int j = 0; j < str[i].length(); j++)
			if (str[i].substring(j,j+1).equals("e")) {
			System.out.println(str[i].substring(j,j+1));
			}
		}
	}
	
	/*
	 * PRACTICE 2:
	 * Traverses the array, value by value, and
	 * if the value is not an e, prints it.
	 * 
	 * HINT: How can we adjust the printEs algorithm?
	 */
	
	public static void printNotEs(String[] str) {
		for (int i = 0; i < str.length; i++){

			for (int j = 0; j < str[i].length(); j++)
			if (!str[i].substring(j,j+1).equals("e")) {
			System.out.println(str[i].substring(j,j+1));
			}
		}
	}
	
	
//	/*
//	 * PRACTICE 3:
//	 * Traverses the array, value by value, and
//	 * if the letter is a vowel (a, e, i, o, or u),
//	 * prints it.
//	 * 
//	 * HINT: How can we adjust the printEs algorithm?
//	 * 
//	 * CHALLENGE: y is sometimes a vowel. If you encounter
//	 * a y, randomly decide to print it or not.
//	 */
	public static void printVowels(String[] str) {
			for (int i = 0; i < str.length; i++){
			for (int j = 0; j < str[i].length(); j++)
			if (str[i].substring(j,j+1).equals("a") || str[i].substring(j,j+1).equals("e") || str[i].substring(j,j+1).equals("i") || str[i].substring(j,j+1).equals("o") || str[i].substring(j,j+1).equals("u")) {
			System.out.println(str[i].substring(j,j+1));
			}
		}
	}	

	
	/*
	 * BASIC ALGORITHM: Counting how many values
	 * are in an array.
	 * 
	 * A very useful method for counting how 
	 * values are in an array.
	 * 
	 * Note that this one is set to return an int, so if
	 * you would like to print out the result, remember
	 * that you have to call System.out.print() in the
	 * method where this method is called.
	 */
	public static int countLetters(String[] str) {
		int count = 0;
		for (int i = 0; i < str.length; i++)
		{
			count++;
		}
		return count;
	}
	
	/*
	 * PRACTICE 4:
	 * Counts how many times the letter e appears
	 * in the array, and returns that number.
	 * 
	 * HINT: How can we adjust the basic algorithm for
	 * merely counting all members?
	 * HINT: Remember to change the return statement such
	 * that it doesn't return 0; that line is only there
	 * because otherwise it throws an error due to the 
	 * method being incomplete.
	 */
	public static int countEs(String[] str) {
		int count = 0;
		for (int i = 0; i < str.length; i++){
			for (int j = 0; j < str[i].length(); j++){
				if (str[i].substring(j,j+1).equals("e")) {
					count++;
				}
			}
		}
		System.out.println(count);
		return count;
	}
	
	/*
	 * PRACTICE 5:
	 * Counts how many vowels appear in the array.
	 * Reminder that vowels are a, e, i, o, and u.
	 * 
	 * HINT: How can we adjust the algorithm for merely
	 * counting the number of e's?
	 * 
	 * CHALLENGE: And sometimes, y.
	 */
	public static int countVowels(String[] str) {
		int count = 0;
		for (int i = 0; i < str.length; i++){
			for (int j = 0; j < str[i].length(); j++) {
				if (str[i].substring(j,j+1).equals("a") || str[i].substring(j,j+1).equals("e") || str[i].substring(j,j+1).equals("i") || str[i].substring(j,j+1).equals("o") || str[i].substring(j,j+1).equals("u")) {
					count++;
				}
			}
		}
		System.out.println(count);
		return count;
	}
	
	/*
	 * PRACTICE 5.5:
	 * ALMOST BASIC ALGORITHM: Traversing a collection in
	 * reverse (starting from the end of the collection
	 * and moving towards the beginning of it)
	 * 
	 * HINT: How can we adjust the basic algorithm for
	 * printing every letter in order?
	 */
	public static void printReverse(String[] str) {
			for (int i = str.length-1; i > -1; i--)
		{
			System.out.println(str[i]);
		}
	}
	
	/*
	 * BASIC ALGORITHM: Traversing a collection and 
	 * replacing target values with other values
	 * 
	 * Traverses the array, value by value.
	 * It normally prints every value, except if it were
	 * to print an e, it instead prints a 3.
	 */
	public static void replaceEs(String[] str) {
		for (int i = 0; i < str.length; i++)
		{
			if (str[i].equals("e"))
				System.out.print("3");
			else
				System.out.print(str[i]);
		}
	}
	
	/*
	 * PRACTICE 6:
	 * Traverses the array. It normally prints out every
	 * value, except if it were to print a value matching
	 * the target string, it instead prints a space.
	 * 
	 * HINT: How can we adjust the basic algorithm for
	 * replacing the e's?
	 */
	public static void removeLetters(String[] str,String target) {
			for (int i = 0; i < str.length; i++){
			if (str[i].equals(target))
				System.out.println(" ");
			else
				System.out.println(str[i]);
		}
	}
	
	/*
	 * PRACTICE 7:
	 * Traverses the array. It normally prints out every
	 * value, except if it were to print a value matching
	 * the target string, it instead prints the replacement
	 * string.
	 * 
	 * HINT: How can we adjust the basic algorithm for
	 * removing target letters?
	 */
	public static void replaceLetters(String[] str, String target, String replacement) {
				for (int i = 0; i < str.length; i++){
			if (str[i].equals(target))
				System.out.println(replacement);
			else
				System.out.println(str[i]);
		}
	}
	
	/*
	 * PRACTICE 8:
	 * Traverses the array. It will change the value
	 * of any member that matches the target string
	 * to the replacement string.
	 * 
	 * Note that this does not print values; instead, it
	 * will actually CHANGE the value in the array.
	 * 
	 * If you want to prove that it works, you should
	 * run code that prints the contents of the array.
	 */
	public static void trueReplaceLetters(String[] str, String target, String replacement) {
		for (int i = 0; i < str.length; i++){
			if (str[i].equals(target))
				str[i] = (replacement);
			else
				str[i] = (str[i]);
		}
	}

	public static void main(String[] args) {
		String[] strings = {"hello", "hi", "hey", "hola"};
		printArray(strings);
		System.out.println(" ");
		trueReplaceLetters(strings, "hi", "hi there");
		System.out.println(" ");
		printArray(strings);
	}
}

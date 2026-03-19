/**
 * @author Mr. Lum
 * 
 * A program to help you learn basic algorithms
 * and practice writing variations on those algorithms.
 * Focuses on traversing strings using for loops, and
 * using if statements to do different actions depending
 * on the specific letter.
 *
 */

public class AlgorithmsWithStrings {

	/*
	 * BASIC ALGORITHM: Printing characters from a string
	 * 
	 * Traverses the string, letter by letter, and prints
	 * each letter.
	 */
	public static void printString(String str) {
		for (int i = 0; i < str.length(); i++)
		{
			System.out.print(str.substring(i, i + 1));
		}
		System.out.println();
	}
	
	/*
	 * PRACTICE 0:
	 * 
	 * Traverses the string and prints every other letter.
	 * Basically, prints only the even-indexed characters.
	 * 
	 * HINT: How can we adjust the basic algorithm for
	 * printing every letter?
	 */
	public static void printOtherLetter(String str) {
		for (int i = 0; i < str.length(); i += 2) {
			System.out.print(str.substring(i, i + 1));
		}
		System.out.println();
	}
	
	/*
	 * PRACTICE 1:
	 * 
	 * Traverses the string, letter by letter, and 
	 * if the letter is an e, prints it.
	 * 
	 * HINT: How can we adjust the basic algorithm for
	 * printing every letter?
	 * HINT: What if statements are necessary?
	 */
	public static void printEs(String str) {
		for (int i = 0; i < str.length(); i++) {
			if (str.substring(i, i + 1).equals("e")) {
				System.out.print("e");
			}
		}
		System.out.println();
	}
	
	/*
	 * PRACTICE 2:
	 * 
	 * Traverses the string, letter by letter, and
	 * if the letter is not an e, prints it.
	 * 
	 * HINT: How can we adjust the printEs algorithm?
	 */
	public static void printNotEs(String str) {
				for (int i = 0; i < str.length(); i++) {
			if (!str.substring(i, i + 1).equals("e")) {
				System.out.print(str.substring(i, i + 1));
			}
		}
		System.out.println();
	}
	
	/*
	 * PRACTICE 3:
	 * 
	 * Traverses the string, letter by letter, and
	 * if the letter is a vowel (a, e, i, o, or u),
	 * prints it.
	 * 
	 * HINT: How can we adjust the printEs algorithm?
	 * 
	 * CHALLENGE: y is sometimes a vowel. If you encounter
	 * a y, randomly decide to print it or not.
	 */
	public static void printVowels(String str) {
				for (int i = 0; i < str.length(); i++) {
				String subStr = (str.substring(i, i + 1));
				if (subStr.equals("a") || subStr.equals("e") || subStr.equals("i") || subStr.equals("o") || subStr.equals("u")) {
				System.out.print(subStr);
			}
		}
		System.out.println();
	}
	
	/*
	 * BASIC ALGORITHM: Counting how many times something
	 * occurs in a string.
	 * 
	 * A very useful method for counting how many letters
	 * are in a string.
	 */
	public static int countLetters(String str) {
		int count = 0;
		for (int i = 0; i < str.length(); i++) {
			count++;
		}
		return count;
	}
	
	/*
	 * PRACTICE 4:
	 * 
	 * Counts how many times the letter e appears
	 * in the string, and returns that number.
	 * 
	 * HINT: How can we adjust the basic algorithm for
	 * merely counting all letters?
	 */
	public static int countEs(String str) {
		int count = 0;
		for (int i = 0; i < str.length(); i++) {
			if (str.substring(i,i + 1).equals("e")) {
				count++;
			}
		}
		return count;
	}
	
	/*
	 * PRACTICE 5:
	 * 
	 * Counts how many vowels appear in the string.
	 * Reminder that vowels are a, e, i, o, and u.
	 * 
	 * HINT: How can we adjust the algorithm for merely
	 * counting the number of e's?
	 */
	public static int countVowels(String str) {
		int count = 0;
		for (int i = 0; i < str.length(); i++) {
			String subStr = str.substring(i,i + 1);
			if ((subStr.equals("a")) || (subStr.equals("e")) || (subStr.equals("i")) || (subStr.equals("o")) || (subStr.equals("u"))){
				count++;
			}
		}
		return count;
	}
	
	/*
	 * ALMOST BASIC ALGORITHM: Traversing a collection in
	 * reverse (starting from the end of the collection
	 * and moving towards the beginning of it)
	 * 
	 * HINT: How can we adjust the basic algorithm for
	 * printing every letter in order?
	 */
	public static void printReverse(String str) {
		for (int i = str.length() - 1; i > -1; i -= 1) {
			System.out.print(str.substring(i,i + 1));
		}
		System.out.println();
	}
	
	/*
	 * BASIC ALGORITHM: Traversing a collection and 
	 * replacing target values with other values
	 * 
	 * Traverses the string, letter by letter.
	 * It normally prints every letter, except if it were
	 * to print an e, it instead prints a 3.
	 */
	public static void replaceEs(String str) {
		for (int i = 0; i < str.length(); i++)
		{
			if (str.substring(i, i + 1).equals("e"))
				System.out.print("3");
			else
				System.out.print(str.substring(i, i + 1));
		}
		System.out.println();
	}
	
	/*
	 * PRACTICE 6:
	 * 
	 * Traverses the string. It normally prints out every
	 * letter, except if it were to print a letter matching
	 * the target string, it instead prints a space.
	 * 
	 * HINT: How can we adjust the basic algorithm for
	 * replacing the e's?
	 */
	public static void removeLetters(String str, String target) {
		for( int i = 0; i < str.length(); i++) {
			if (str.substring(i, i + 1).equals(target)) {
				System.out.print(" ");
			} else{
				System.out.print(str.substring(i, i + 1));
			}
		}
		System.out.println();
	}
	
	/*
	 * PRACTICE 7:
	 * 
	 * Traverses the string. It normally prints out every
	 * letter, except if it were to print a letter matching
	 * the target string, it instead prints the replacement
	 * string.
	 * 
	 * HINT: How can we adjust the basic algorithm for
	 * removing target letters?
	 */
	public static void replaceLetters(String str, String target, String replacement) {
				for( int i = 0; i < str.length(); i++) {
			if (str.substring(i, i + 1).equals(target)) {
				System.out.print(replacement);
			} else{
				System.out.print(str.substring(i, i + 1));
			}
		}
		System.out.println();
	}

	public static void main(String[] args) {
		printString("hello");
		System.out.println();
		printOtherLetter("hello");
		System.out.println();
		printEs("hello");
		System.out.println();
		printNotEs("hello");
		System.out.println();
		printVowels("hello");
		System.out.println();
		System.out.println(countLetters("hello"));
		System.out.println();
		System.out.println(countEs("hello"));
		System.out.println();
		System.out.println(countVowels("hello"));	
		System.out.println();
		printReverse("hello");
		System.out.println();
		replaceEs("hello");
		System.out.println();
		removeLetters("hello", "l");
		System.out.println();
		replaceLetters("hello", "l", "w");
		System.out.println();
		//you may need to call the methods in main() to test to see if they work
		//some of the method don't print; instead, they return values, so you need to print those
	}

}

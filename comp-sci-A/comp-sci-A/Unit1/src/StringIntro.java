/**
 * Use this String Introduction to practice with string
 * methods and learn more about their uses. Be sure to read
 * the green comments for each method and section within
 * the methods.
 * 
 * When you complete this, "print" your Java file to a PDF
 * and submit to the dropbox.
 */

public class StringIntro {

	/*
	 * In this practice, print the length of the string
	 * by calling the length() method.
	 */
	public static void practice0()
	{
		System.out.println("---practice 0---");
		String a = "hey how are you doing i am fine";
		int response0 = a.length();
		System.out.println("Length of the string: " + response0);
		System.out.println("---");
	}
	
	/*
	 * In this practice, use substring methods to get the
	 * requested substrings.
	 * Store your method calls in the given
	 * response1 variables, and let the concatenation
	 * do its job.
	 */
	public static void practice1()
	{
		System.out.println("---practice 1---");
		String b = "the quick brown fox jumped over the lazy dog";
		
		int charCount = b.length();
		//practice 1a: get a substring consisting of the 
		//first 10 characters of the string
		String response1a = b.substring(0, 10);
		System.out.println("The first ten characters: " +
				response1a);
		
		//practice 1b: get a substring consisting of the 
		//last 10 characters of the string
		String response1b = b.substring((charCount - 10), charCount);
		System.out.println("The last ten characters: " +
				response1b);
		
		//practice 1c: get a substring consisting of the
		//first half of the string.
		//Challenge: don't manually calculate and enter
		//half of the length. Instead, use length().
		String response1c = b.substring(0,(charCount / 2));
		System.out.println("First half of the string: " + 
				response1c);
		
		//practice 1d: get a substring consisting of the
		//last half of the string.
		//Challenge: don't manually calculate and enter
		//half of the length. Instead, use length().
		String response1d = b.substring((charCount / 2), charCount);
		System.out.println("Last half of the string: " + 
				response1d);
		
		//practice 1e: get exactly the 16th character from
		//the string
		String response1e = b.substring(16,17);
		System.out.println("The 16th character: " + response1e);
		
		System.out.println("---");
	}
	
	/*
	 * In this practice, use the indexOf method to find
	 * the index values for the given strings
	 * Do not manually count and identify the positions
	 * of the strings yourself.
	 */
	public static void practice2()
	{
		System.out.println("---practice 2---");
		String c = "the quick brown fox jumped over the lazy dog";
		//practice 2a: locate the start of "dog" in the
		//given string
		int practice2a = c.indexOf("dog");
		System.out.println("dog starts at: " + practice2a);
		
		//practice 2b: locate the start of "doggo" in the
		//given string
		int practice2b = c.indexOf("doggo");
		System.out.println("doggo starts at: " + practice2b);
		
		//practice 2c: locate the first occurrence of "e"
		//in the given string
		int practice2c = c.indexOf("e");
		System.out.println("First e is at: " + practice2c);
		
		//practice 2d: get the substring starting from
		//the first "e" going until the end of the string
		//Hint: use the result from practice2c
		String practice2d = c.substring((practice2c));
		System.out.println("Rest of string starting from e: "
				+ practice2d);
		String c2 = c.substring(practice2c + 1);
		System.out.println("---challenge 2---");
		//challenge 2a: using indexOf, 
		//find the location of the second "e" in the string
		//Hint: use the result from practice2d
		int challenge2a = c2.indexOf("e") + practice2c + 1;
		System.out.println("Location of second e: " 
				+ challenge2a);
		
		//challenge 2b: get the substring from between
		//(not including!) the first and second "e"
		//Hint: use the results from practice2c and challenge2a
		String challenge2b = (c.substring(practice2c + 1, challenge2a));
		System.out.println("Substring between the Es: " 
				+ challenge2b);
		
		System.out.println("---");
	}
	
	/*
	 * In this practice, just run it to see the results from
	 * calls to equals()
	 */
	public static void practice3()
	{
		System.out.println("---practice 3---");
		String first = "hello";
		String second = "halo";
		String third = "hollow";
		
		System.out.println("hello equals halo?: " + first.equals(second));
		System.out.println("halo equals hollow?: " + second.equals(third));
		System.out.println("hello equals hello?: " + first.equals(first));
		
		System.out.println("---");
	}
	/*
	 * In this practice, first run it to see the results from
	 * calls to compareTo() with different strings.
	 * 
	 * Then, write 3 of your own compareTo statements.
	 * If you need to, add more strings.
	 */
	public static void practice4()
	{
		System.out.println("---practice 4---");
		String first = "hello";
		String second = "halo";
		String third = "hollow";
		String fourth = "helloworld";
		
		System.out.println("hello compare to halo?: " + first.compareTo(second));
		System.out.println("halo compare to hello?: " + second.compareTo(first));
		System.out.println("halo compare to hollow?: " + second.compareTo(third));
		System.out.println("hello compare to hello?: " + first.compareTo(first));
		System.out.println("hello compare to helloworld?: " + first.compareTo(fourth));
		System.out.println("helloworld compare to halo?: " + fourth.compareTo(second));
		
		//my compareTo statements:
		System.out.println("hollow compare to hello?: " + third.compareTo(first));
		System.out.println("hollow compare to halo?: " + third.compareTo(second));
		System.out.println("helloworld compare to hollow?: " + fourth.compareTo(third));

		
		System.out.println("---");
	}
	
	/*
	 * As you complete practices, you may want to comment
	 * out the lines that call the methods running them.
	 * 
	 * For example, if I finish practice0(), I can write
	 * //practice0();
	 */
	public static void main(String[] args)
	{
		practice0();
		practice1();
		practice2();
		practice3();
		practice4();
	}

}

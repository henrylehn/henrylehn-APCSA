/**
 * @author Mr Lum
 * 
 * Practice with:
 * - traversing arrays with traditional for loops
 * - traversing arrays with enhanced for loops
 */
public class ArrayTraversalPractice {

	public static void main(String[] args) {
		
		//Pre-practice
		
		/*
		 * Remember how to traverse a string?
		 * Going one letter at a time?
		 */
		String example = "The quick brown fox jumps over the lazy dog";
		for (int i = 0; i < example.length(); i++)
		{
			System.out.println(example.substring(i, i + 1));
		}
		
		/*
		 * Bear with me for a second.
		 * What if the string was an array of single-length
		 * characters?
		 */
		String[] example1 = 
			{"T", "h", "e", " ",
			"q", "u", "i", "c", "k", " ",
			"b", "r", "o", "w", "n", " ",
			"f", "o", "x"};
            /*
             * just kidding, I don't want to do that.
             *
             * Code for traversing the string is below.
             */
            for (String example11 : example1) {
                System.out.println(example11);
            }
		
		//Practice
		
		int[] sample = new int[5];
		/*
		 * Write code that traverses the entire integer
		 * array and prints all of its values
		 */
		
		for (int i = 0; i < sample.length; i++) {
			System.out.print(sample[i]);
		}

		/*
		 * Write code that traverses the entire double
		 * array and prints all of its values
		 */
		double[] sample2 = new double[5];


		for (int i = 0; i < sample2.length; i++) {
			System.out.print(sample2[i]);
		}
		/*
		 * Write code that traverses the entire string
		 * array and prints all of its values
		 */
		
		String[] sample3 = {"a","e","i","o","u"};


            for (String sample31 : sample3) {
                System.out.print(sample31);
                /*
                 * Write code that traverses half of the integer
                 * array and prints those values
                 */
                /*
                 * Write code that traverses the second half of the
                 * double array and prints those values
                 */
                /*
                 * Write code that traverses the entire string
                 * array, printing every other value
                 */
                //Practice for 6.3
                /*
                 * When you've finished practice for 6.2,
                 * and learned about enhanced for loops,
                 * you can practice writing enhanced for loops
                 * for all of the situations above that it would
                 * be appropriate for
                 */
            }
	}
}
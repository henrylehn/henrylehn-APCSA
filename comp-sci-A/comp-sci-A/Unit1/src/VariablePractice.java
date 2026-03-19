/**
 * @author E Lum
 * 
 * In this practice, we create variables and assign values to them.
 *
 */
public class VariablePractice {

	public static void main(String[] args) {
		//to make a variable for use, we have to declare it.
		//below is an example of declaring a variable used for storing numbers. 
		//specifically, an integer, as denoted by the "int"
		int num = 0;

		//there are other kinds of variables, which I'll bring up as they become important. 
		//in total, the AP focuses on 4 kinds of variables.
		//below is an example of a "double-precision floating point" number.
		//that's a technical way of saying "a number with a decimal in it"
		double dub = 0.0;
		
		//another kind of variable is a Boolean. 
		//it represents an evaluation of the truth of a statement.
		boolean bool = true;
		
		//Java is a "strongly-typed" language, which means no soft keyboards are allowed.
		//... it really means that a variable's TYPE is very important. 
		//most importantly for us, it becomes almost incompatible with other data types.
		//look up on the earlier line to see that we declared num as an integer (or int),
		//and 0.0 is actually a double-precision floating point number (or double)
		//that means they're not exactly the same thing.
		System.out.println(num);
		System.out.println(dub);
		System.out.println(bool);
	}
}
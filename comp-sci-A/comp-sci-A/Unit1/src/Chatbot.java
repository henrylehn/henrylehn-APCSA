import java.util.Scanner;

public class Chatbot {
	
	public static Scanner scan = new Scanner(System.in);
	
	public static String readString()
	{
		String value = "";
		try {
			value = scan.nextLine();
		} catch (Exception e) {System.out.println(e);}
		return value;
	}
	
        @SuppressWarnings("IndexOfReplaceableByContains")
	public static void main(String[] args) {
		String phrase = "";
		while ((phrase.indexOf("exit") == -1) && (phrase.indexOf("goodbye") == -1) && (phrase.indexOf("bye") == -1)) {
		System.out.print("Type here: ");
		phrase = readString();
		if (phrase.indexOf("hi") != -1 || phrase.indexOf("hello") != -1) {
			System.out.println("Hello there!"); //greeting
		} else if ((phrase.indexOf("bye") != -1) || (phrase.indexOf("goodbye") != -1)) {
			System.out.println("Goodbye!"); //farewell
		} else if (phrase.indexOf("avocado") != -1) {
			System.out.println("Avocados can be made into many things, inculding Guacamole, Avocado Toast, Salads."); //keyword 1 (avocado)
		} else if (phrase.indexOf("programm") != -1 || phrase.indexOf("code") != -1) {
			System.out.println("Some of the most popular programming languages are Python, Java, C#, and C++."); //keyword 2 (programming/programmer)
		} else if (phrase.indexOf("weather") != -1) {
			System.out.println("Unfortunately, I cannot check the weather. But I hope it's nice where you are!"); //keyword 3 (weather)
		} else if (phrase.indexOf("i'm") != -1){ //user's name
			if (phrase.substring((phrase.indexOf("i'm") + 3),phrase.length()).equals(" hungry")) {
				System.out.println("Hi Hungry, I'm Dad!"); //dad joke
			} else {
			if (phrase.substring(phrase.length() - 1).equals(".") || phrase.substring(phrase.length() - 1).equals("!")) {
				System.out.println("Hello," + phrase.substring((phrase.indexOf("i'm") + 3),phrase.length() - 1) + "!");
			} else {
				System.out.println("Hello," + phrase.substring((phrase.indexOf("i'm") + 3),phrase.length() ) + "!");
			}
			}
		} else if (phrase.indexOf("You're") != -1 || phrase.indexOf("you're") != -1) { //handling criticisms
			if (phrase.substring(phrase.length() - 1).equals(".") || phrase.substring(phrase.length() - 1).equals("!") || phrase.substring(phrase.length() - 1).equals("?")) {
				System.out.println("How am I" + phrase.substring((phrase.indexOf("ou're") + 5),phrase.length() - 1) + "?");
			} else {
				System.out.println("How am I" + phrase.substring((phrase.indexOf("ou're") + 5),phrase.length() ) + "?");
			}
		} else if (phrase.indexOf("I want") != -1) { //handling desires	
			if (phrase.substring(phrase.length() - 1).equals(".") || phrase.substring(phrase.length() - 1).equals("!")) {
				System.out.println("Would" + phrase.substring((phrase.indexOf("I want") + 6),phrase.length() - 1) + " make you happy?");
			} else {
				System.out.println("Would" + phrase.substring((phrase.indexOf("I want") + 6),phrase.length() ) + " make you happy?");
			}
		
		} else if ((phrase.indexOf("What do you know") != -1) || (phrase.indexOf( "what do you know") != -1)) { //questioning my knowledge
			System.out.println("I can talk about: \n Avocados \n Programming \n The Weather \n Which would you like to know about?");
		} else if (((phrase.indexOf("Tell me about") != -1) || (phrase.indexOf("tell me about") != -1)) && ((phrase.indexOf("vocado") == -1) && (phrase.indexOf("rogramm") == -1) && (phrase.indexOf("weather") == -1) && (phrase.indexOf("Weather") == -1))) {
			System.out.println("I actually don't know about " + phrase.substring(phrase.indexOf("about") + 6, phrase.length() -1) + ".");
		} else {
			System.out.println("I don't understand that."); //backup response
		}
		}
	}
}
import java.io.IOException;
import java.util.Scanner;

public class OS_tracker_runner {
        public static void main(String[] args) throws IOException {
            Scanner input = new Scanner(System.in);
            OS_tracker tracker = new OS_tracker();      
            OS_tracker.main(new String[0]);
            System.out.println("This program analyzes the popularity of certain operating systems from 2009 until 2023.");
            System.out.println("The operating systems available are:");
            System.out.println("Windows, MacOS, Unknown, Linux, Chrome OS, iOS, Android, Playstation, and Other.");
            System.out.println("The available data includes: ");
            System.out.println("The OS with the most or least market share in a given year (m/p)");
            System.out.println("A list of all active operating systems in a given year (a)");
            System.out.println("The exact percent market share of a specified OS in a given year (e)");
            System.out.println("The year that a specified OS reached its highest market share (h)");
            System.out.print("What is your selected operation? ");
            String userInput = input.nextLine();
            if (userInput.equals("m")) {
                System.out.print("What year? ");
                String tempInput = input.nextLine();
                int year = Integer.parseInt(tempInput);
                String bestOS = tracker.getMostPopular(year); 
                System.out.println("The OS with the most market share in the year " + year + " is " + bestOS);
            } else if (userInput.equals("p")) {
                System.out.print("What year? ");
                String tempInput = input.nextLine();
                int year = Integer.parseInt(tempInput);
                String worstOS = tracker.getLeastPopular(year);
                System.out.println("The OS with the least market share in the year " + year + " is " + worstOS);
            } else if (userInput.equals("a")) {
                System.out.print("What year? ");
                String tempInput = input.nextLine();
                int year = Integer.parseInt(tempInput);
                String allOS = tracker.getActiveOSs(year);
                System.out.println("The operating systems that were active in the year " + year + "were: ");
                System.out.println(allOS);
            } else if (userInput.equals("e")) {
                System.out.print("What year? ");
                String tempInput = input.nextLine();
                int year = Integer.parseInt(tempInput);
                System.out.print("What Type? ");
                String type = input.nextLine();
                String exactOS = tracker.getPercent(year, type);
                System.out.println("In " + year + ", the operating system " + type + " had a market share of: " + exactOS);
            } else if (userInput.equals("h")) {
                System.out.print("What Type? ");
                String type = input.nextLine();
                int whenOS = tracker.getWhenMostPopular(type);
                System.out.println("The operating system " + type + "was most popular in the year " + whenOS);
            } else {
                System.out.println("I'm sorry, that isn't a recognized command.");
            }
            input.close();
        }
}

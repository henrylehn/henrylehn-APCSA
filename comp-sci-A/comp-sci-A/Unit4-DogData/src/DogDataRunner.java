import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class DogDataRunner {

	private static Dog[] dogsArr;

	public static void main(String[] args) {

		//a method that reads the Dogs.csv file with the info in it
		//and fills the dogsArr with Dog breed data
		readDogCSV();
		
		//Proves the file imported correctly; comment it out after running it once
		for (Dog d: dogsArr)
		{
			System.out.println(d.toString() + "\n");
		}
		
		//Test Example 0:
		System.out.println("-----\nList of all names:");
		allNames();
		
		//Test Practice 0:
		System.out.print("-----\nMean Minimum Height:");
		meanMinHeight();
		
		//Test Practice 1:
		System.out.println("-----\nList of Hound Dogs:");
		System.out.println("you");
		filterHounds();
		
		//Test Practice 2:
		System.out.println("-----\nList of Hound Dogs:");
		System.out.println("you");
		filterGroup("Hound");
		
		System.out.println("-----\nList of Toy Dogs:");
		filterGroup("Toy");
		
		System.out.println("-----\nList of Working Dogs:");
		filterGroup("Working");
		
		//Review the CSV file. Find two more breed groups,
		//and call filterGroup with each selected group,
		//filling in the appropriate blanks below
		System.out.println("-----\nList of Non-Sporting Dogs:");
		filterGroup("Non-Sporting");
		
		System.out.println("-----\nList of Terrier Dogs:");
		filterGroup("Terrier");
		
		//Test Practice 3:
		System.out.println("-----\nMean Max Life Span:");
		meanMaxLifeSpan();
		
		//Test Practice 4:
		System.out.println("-----\nLightest Breed:");
		lightestBreed();
		
		//Test Practice 5:
		System.out.println("-----\nTallest Breed:");
		tallestBreed();
		
		//Test Practice 6:
		System.out.println("-----\nList of American Dogs:");
		filterAmericanDogs();
		
		//Test Example 1:
		System.out.println("-----\nList of Dogs for Guarding:");
		filterGuarding();
		
		//Test Practice 7:
		System.out.println("-----\nList of Dogs for Guarding:");
		filterBredFor("Guarding");
		
		System.out.println("-----\nList of Dogs for Lapdog:");
		filterBredFor("Lapdog");
		
		//Challenge: Better pattern-matching will produce better results
		System.out.println("-----\nList of Dogs for Hunting:");
		filterBredFor("Hunting");
		
		//Review the CSV file. Find two more bred for reasons,
		//and call filterBredFor with each selected reason,
		//filling in the appropriate blanks below
		System.out.println("-----\nList of Dogs for Herding:");
		filterBredFor("Herding");
		
		System.out.println("-----\nList of Dogs for Water:");
		filterBredFor("Water");
		
		//Test Practice 8:
		System.out.println("-----\nList of Hound or Toy Dogs:");
		filterGroups("Hound", "Toy");
		
		//Review the CSV file. Find two more groups and call filterGroups with the selected groups,
		//filling in the appropriate blanks below
		System.out.println("-----\nList of Terrier or Sporting Dogs:");
		filterGroups("Terrier", "Sporting");
		
		//Test Practice 9:
		System.out.println("-----\nList of Dogs under 20 in and 50 lbs:");
		filterMaxHeightAndWeight(20.0, 50.0);
		
		//Test Practice 10:
		System.out.println("-----\nList of Working Dogs that are Intelligent:");
		filterGroupAndTemperament("Working", "Intelligent");
	}
	
	/*
	 * EXAMPLE 0:
	 * Write a method that prints all dogs' names
	 * 
	 * This does it by traversing the dogsArr and printing
	 * a call to getName() from the Dog class
	 */
	public static void allNames()
	{
		for (Dog d: dogsArr)
		{
			System.out.println(d.getName());
		}
	}
	/*
	 * PRACTICE 0:
	 * Write a method that prints the mean average min height of all dogs
	 * 
	 * Hint: Find a sum, divide by the total
	 */

	public static void meanMinHeight() {
		double totalMinHeight = 0; 
		int total=0;
		for (Dog d: dogsArr){
			totalMinHeight = d.getMinHeight() + totalMinHeight; 
			total++;
		}
		System.out.println(totalMinHeight / total);
	}
	
	
	/*
	 * PRACTICE 1:
	 * Write a method that prints the names of dogs in the Hound breed group
	 * 
	 * Hint: Compare the breed group, but print the name
	 */
	public static void filterHounds() {
		for (Dog d: dogsArr){
			if (d.getBreedGroup().equals("Hound")){
				System.out.println(d.getName());
			}
		}
	}
	/*
	 * PRACTICE 2:
	 * Write a method that prints the names of dogs of a specified breed group,
	 * which is specified by the parameter
	 * Hint: Basically the same as before, except using a variable.
	 * Should produce the same result as printFilterHounds() when group = Hound
	 */
	public static void filterGroup(String group) {
		String specGroup = "Hound";
		for (Dog d: dogsArr){
			if (d.getBreedGroup().equals(specGroup)){
				System.out.println(d.getName());
			}
		}	
	}
	
	/*
	 * PRACTICE 3:
	 * Write a method that prints the average max life span of all dogs
	 * 
	 * Hint: The output should be a double
	 */
	public static void meanMaxLifeSpan() {
		double totalMaxLife = 0; 
		int total=0;
		for (Dog d: dogsArr){
			totalMaxLife = d.getMaxLifeSpan() + totalMaxLife; 
			total++;
		}
		System.out.println(totalMaxLife / total);
	}
	
	/*
	 * PRACTICE 4:
	 * Write a method that prints the name and weight of the lightest possible dog breed
	 * 
	 * Hint: Adapt algorithms for minimum values of a collection
	 */
	public static void lightestBreed() {
		String lightestDog = "randomValue";
		double weightNum = dogsArr[1].getMinWeight();
		for (Dog d: dogsArr){
			if(d.getMinWeight() < weightNum) {
				lightestDog = d.getName();
				weightNum = d.getMinWeight();
			}
		}
		System.out.println(lightestDog);
	}
	
	/*
	 * PRACTICE 5:
	 * Write a method that prints the name and height of tallest possible dog breed
	 */
	public static void tallestBreed() {
		String tallestDog = "randomValue";
		double heightNum = dogsArr[1].getMaxHeight();
		for (Dog d: dogsArr){
			if(d.getMaxHeight() > heightNum) {
				tallestDog = d.getName();
				heightNum = d.getMinWeight();
			}
		}
		System.out.println(tallestDog);
	}
	
	/*
	 * PRACTICE 6:
	 * Write a method that prints dogs whose names start with "American"
	 * 
	 * Hint: You shouldn't compare the whole string,
	 * you should compare part of the string
	 */
	public static void filterAmericanDogs()
	{
		for (Dog d: dogsArr) {
			if (d.getName().equals("American")) {
				System.out.println(d.getName());
			}
		}
	}
	
	/*
	 * EXAMPLE 1:
	 * Prints the names of dogs who are bred for Guarding
	 * 
	 * Note that the Bred For information is also contained in an array,
	 * so we have one loop for all Dogs, and another loop for all Bred For elements
	 */
	public static void filterGuarding()
	{
		//outer first loop: for each dog in the array
		for (Dog d: dogsArr)
		{
			//inner second loop: for each reason in the bredFor array
			String[] bredFor = d.getBredFor();
			for (String s: bredFor)
			{
				if (s.equals("Guarding"))
					System.out.println(d.getName());
			}
		}
	}
	
	/*
	 * PRACTICE 7:
	 * Prints the names of dogs who are bred for a specified reason
	 * 
	 * Similar to FilterGuarding() but using a different string.
	 */
	public static void filterBredFor(String reason)
	{
		for (Dog d: dogsArr) {
			for (String b: d.getBredFor()) {
				if (b.equals(reason)) {
					System.out.println(d.getName());
				}
			}
		}
	}
	
	/*
	 * PRACTICE 8:
	 * Write a method that expands a search even further.
	 * Prints the name of any dog that matches either of the 2 specified breed groups, as per the passed parameters.
	 * 
	 * Hint: Another way of phrasing this is the dog matches either the first or the second breed group
	 * Hint 1: Another way of phrasing that is either the dog matches the first or the dog matches the second breed group
	 */
	public static void filterGroups(String group0, String group1)
	{
		String breedGroup0 = group0;
		String breedGroup1 = group1;
		for (Dog d: dogsArr) {
			if (d.getBreedGroup().equals(breedGroup0) || d.getBreedGroup().equals(breedGroup1)) {
				System.out.println(d.getName());
			}
		}
	}
	
	/*
	 * PRACTICE 9:
	 * Write a method that narrows a search even further.
	 * Prints the name of any dog whose maximum height is below the given parameter 
	 * and maximum weight is below the given parameter
	 * 
	 * Hint: The last one was || so this one is &&
	 */
	public static void filterMaxHeightAndWeight(double height, double weight)
	{
		double heightNum = height;
		double weightNum = weight;
		for (Dog d: dogsArr) {
			if ((d.getMaxHeight() == heightNum) && (d.getMaxWeight() == weightNum)) {
				System.out.println(d.getName());
			}
		}
	}
	
	/*
	 * PRACTICE 10:
	 * Narrows results further to require both a breed group and one temperament
	 * 
	 * Hint: remember your training
	 */
	public static void filterGroupAndTemperament(String group, String temperament)
	{
		String wantGroup = group;
		String wantTemperment = temperament;
		for (Dog d: dogsArr) {
			for (String t: d.getTemperament()) {
				if (t.equals(wantTemperment) && d.getBreedGroup().equals(wantGroup)) {
					System.out.println(d.getName());
				}
			}
			}
		}
	

	//PRACTICE 11:
	//A method that prints the mean average minimum lifespan of 
	//all dogs whose name starts with “American”. 
	public static void meanMinLifespanOfAmericans()
	{
		double totalMinLife = 0; 
		int total=0;
		for (Dog d: dogsArr){
			if (d.getName().indexOf("American") > -1) {
				totalMinLife = d.getMinLifeSpan() + totalMinLife; 
				total++;
			}

		System.out.println(totalMinLife / total);
		}
	}
	//PRACTICE 12:
	//A method that prints the mean average minimum lifespan of all dogs that 
	//are in the specified breed group, as per the passed parameter.
	public static void meanMinLifespanOfGroup(String group)
	{
		double totalMinLife = 0; 
		int total=0;
		for (Dog d: dogsArr){
			if ((d.getBreedGroup().indexOf(group)) > -1) {
				totalMinLife = d.getMinLifeSpan() + totalMinLife; 
				total++;
			}

		System.out.println(totalMinLife / total);
		}
	}

	/*
	 * leave this method alone; it reads the provided csv file and imports its
	 * data into the dogsArr dog array
	 * 
	 * buuuut if you're curious about how files are read into programs in Java, read on
	 */
		@SuppressWarnings({"ConvertToTryWithResources", "CollectionsToArray"})
	public static void readDogCSV()
	{
		/*
		 * make a List of Dogs because you don't know how many
		 * dogs there are in the list
		 * 
		 * who let the dogs ou--
		 */
                @SuppressWarnings("Convert2Diamond")
		ArrayList<Dog> temp = new ArrayList<Dog>();
		try {
			//The Scanner class is used to traverse and "scan" text
			//It uses the nextLine() method to go to the next line.
			Scanner s = new Scanner(new File("Dogs.csv"));

			//Skip the first line that just contains the categories
			String line = s.nextLine();
			String[] split;
			while (s.hasNext())
			{
				//read the next line in the file and store it in string variable
				line = s.nextLine();

				//as long as the line isn't empty
				if (!line.trim().equals(""))
				{
					//split the line by commas, store it in a string array
					split = line.split(",");
					String n = split[1];
					String bG = split[2];
					//split the bred for line by semicolons
					String[] bF = split[3].split("; ");
					//turn the digits from the file into ints
					int minLS = Integer.parseInt(split[4]);
					int maxLS = Integer.parseInt(split[5]);
					//turn the digits from the file into doubles
					double minH = Double.parseDouble(split[6]);
					double maxH = Double.parseDouble(split[7]);
					double minW = Double.parseDouble(split[8]);
					double maxW = Double.parseDouble(split[9]);
					//split the bred for line by semicolons
					String[] t = split[10].split("; ");
					
					//construct new dog from the info read from file
					Dog newDog = new Dog(n, bG, bF, minLS, maxLS, minH, maxH, minW, maxW, t);
					
					temp.add(newDog);
				}
				
			}
			s.close();
			
			//set dogsArr to contain the values from the list
			dogsArr = temp.toArray(new Dog[0]);
			
		} catch (Exception e) {
			//if something went wrong, it's your fault
			//you probably messed with the code or the resource file
			System.out.println(e);
		}
	}
}
public class Dog {
	private String name;
	private String breedGroup;
	private String[] bredFor;
	private int minLifeSpan;
	private int maxLifeSpan;
	private double minHeight;
	private double maxHeight;
	private double minWeight;
	private double maxWeight;
	private String[] temperament;
	
	public Dog(String n, String bG, String[] bF, int minLS, int maxLS, double minH, double maxH, double minW, double maxW, String[] t)
	{
		name = n;
		breedGroup = bG;
		bredFor = bF;
		minLifeSpan = minLS;
		maxLifeSpan = maxLS;
		minHeight = minH;
		maxHeight = maxH;
		minWeight = minW;
		maxWeight = maxW;
		temperament = t;
	}

	public String getName() {
		return name;
	}

	public String getBreedGroup() {
		return breedGroup;
	}

	public String[] getBredFor() {
		return bredFor;
	}

	public int getMinLifeSpan() {
		return minLifeSpan;
	}

	public int getMaxLifeSpan() {
		return maxLifeSpan;
	}

	public double getMinWeight() {
		return minWeight;
	}

	public double getMaxWeight() {
		return maxWeight;
	}
	
	public double getMinHeight() {
		return minHeight;
	}

	public double getMaxHeight() {
		return maxHeight;
	}

	public String[] getTemperament() {
		return temperament;
	}
	
	public String toString() {
		String display = "Name: " + name + "\nBreed Group: " + breedGroup + "\nBred For: ";
		for (String s: bredFor)
			display += s + "; ";
		display += "\nLife Span Range: " + minLifeSpan + " - " + maxLifeSpan;
		display += "\nHeight Range: " + minHeight + " - " + maxHeight;
		display += "\nWeight Range: " + minWeight + " - " + maxWeight;
		display += "\nTemperament: ";
		for (String s: temperament)
			display += s + "; ";
		return display;
	}

}

public class Food {

	private final String name;
    private final int energyIncrease;
    private final int happinessIncrease;
    private final int weightGain;

	public Food(String name, int energyIncrease, int happinessIncrease, int weightGain) {
    	this.name = name;
        this.energyIncrease = energyIncrease;
        this.happinessIncrease = happinessIncrease;
        this.weightGain = weightGain;
    }
    
    public String foodName() {return name;}
    public int energyIncrease() {return energyIncrease;}
    public int happinessIncrease() {return happinessIncrease;}
    public int weightGain() {return weightGain;}
    public String getName() {return name;}
}

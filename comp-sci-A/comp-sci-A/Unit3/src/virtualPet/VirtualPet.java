public class VirtualPet {
	
    private final String name;
    private int energy;
    private int happiness;
    private double weight;
    private int yAge;
    private int mAge;
    
    public VirtualPet (String petName) {
    	this.name = petName;
    }
    
    public String getName() {
    	return name;
    }
    
    public String toString() {
    	return "Pet name: " + name + "\n----STATUS----" + "\nEnergy Level: " + energy + "\nHappiness Level: " + happiness + "\nWeight: " + weight + "\nAge: " + yAge + " years, " + mAge + " months.";
    }
    
    public void feed() {
    	if (energy < 10) {energy++;}
        weight++;
    }
    
    public int getEnergyLevel() {return energy;}
    
    public int getHappinessLevel() {return happiness;}
    
    public void play() {
    	if (happiness < 10) {happiness++;}
        if (weight > 5) {weight--;}
    }
    
    public void updateStatus() {
    	if (happiness > 0) {happiness--;}
        if (energy > 0) {energy--;}
        if (weight > 5) {weight--;}
        mAge++;
        if (mAge == 12) {
        yAge++;
        mAge = 0;
        }
    }
    
}
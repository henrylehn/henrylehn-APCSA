public class VirtualPet4 {
	
    private final String name;
    private int energy;
    private int happiness;
    private double weight;
    private int yAge;
    private int mAge;
    
    public VirtualPet4 (String petName) {
    	this.name = petName;
    }
    
    public String getName() {
    	return name;
    }
    
    @Override
    public String toString() {
    	return "Pet name: " + name + "\n----STATUS----" + "\nEnergy Level: " + energy + "\nHappiness Level: " + happiness + "\nWeight: " + weight + "\nAge: " + yAge + " years, " + mAge + " months.";
    }
    
    public void feed() {
    	if (energy < 10) {energy++;}
        weight++;
    }
    public void feed(Food f) {
    	if (energy < 10) {energy=f.energyIncrease();}
        weight=weight + f.weightGain();
        happiness=happiness + f.happinessIncrease();
    }

        public void game() {
    	if (energy < 10) {energy++;}
        weight++;
    }
    public void game(Game g) {
        weight=weight + g.getGameWeightLoss();
        happiness=happiness + g.getGameHappiness();
    }

    public int getEnergyLevel() {return energy;}
    
    public int getHappinessLevel() {return happiness;}
    
    public void play() {
    	if (happiness < 10) {happiness++;}
        if (weight > 5) {weight--;}
    }

    public boolean Play(Game g) {
        if (weight >= 5 + g.gameWeightLoss) {weight = weight - g.gameWeightLoss;}
        if (g.isWinner()==true) {
            if (happiness <= 10 - g.getGameHappiness()) {
                happiness = happiness - g.getGameHappiness();
            }
        }
        return g.isWinner();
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
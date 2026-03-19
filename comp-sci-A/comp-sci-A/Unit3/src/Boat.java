public class Boat {
    private double tankCapacity;
    private double fuelAmount;
    private int speed;
    private int fuelEfficiency; // in miles per gallon
    private int odometer;

    public Boat (double tankCapacity, int fuelEfficiency) {
        this.tankCapacity = tankCapacity;
        this.fuelEfficiency = fuelEfficiency;
        this.fuelAmount = tankCapacity;
        this.speed = 0;
        this.odometer = 0;
    }

    public void setSpeed(int newSpeed) {
        speed = newSpeed;
    }

    public void refillTank(double newFuel) {
        if (fuelAmount + newFuel >= tankCapacity) {
            fuelAmount = tankCapacity;
        } else 
        {fuelAmount = fuelAmount + newFuel;}
    }

    public void driveTime (int minutes) {
        fuelAmount = fuelAmount - ((1/fuelEfficiency) * (speed * speed) * (minutes / 60.0));
        odometer = odometer + (speed *minutes / 60);
    }

    public String getFuel() {
        return "Fuel amount: " + fuelAmount + " gallons";
    }

    public String getOdo(){
        return "Distance Traveled: " + odometer + " miles";
    }

    public String toString() {
        return "Fuel: " + fuelAmount + " gallons, " + ((fuelAmount / tankCapacity) * 100) + "% \n" + "Speed: " + speed + " mph \n" + "Efficiency: " + fuelEfficiency + " miles per gallon \n" + "Odometer: " + odometer + " miles";
    }        
    
}

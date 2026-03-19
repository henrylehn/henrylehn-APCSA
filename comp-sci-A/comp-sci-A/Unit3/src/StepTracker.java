public class StepTracker {
    private int totalSteps;
    private int activeDays;
    private double averageSteps;
    private int dailySteps;
    private int totalDays;
    private int minThreshold;
    
    public StepTracker(int minThreshold) {
        this.totalSteps = 0;
        this.activeDays = 0;
        this.averageSteps = 0.0;
        this.dailySteps = 0;
        this.minThreshold = minThreshold;
    }

    public void activeDays(int activeDays) {
        this.activeDays = activeDays;
    }

    public void averageSteps(double averageSteps) {
        this.averageSteps = averageSteps;
    }

    public void addDailySteps(int dailySteps) {
        this.dailySteps = dailySteps;
        this.totalSteps += dailySteps;
        if (dailySteps >= minThreshold) {
            activeDays++;
        }
        averageSteps = (double) totalSteps / totalDays;
        totalDays++;
    }

}

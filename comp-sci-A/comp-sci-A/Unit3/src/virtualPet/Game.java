public class Game {

    public String gameName;
    public int gameHappiness;
    public int gameWeightLoss;

    public Game(String name, int happinessIncrease, int weightDecrease) {
        this.gameName = name;
        this.gameHappiness = happinessIncrease;
        this.gameWeightLoss = weightDecrease;
    }

    public String getGameName() {
        return gameName;
    }

    public int getGameHappiness() {
        return gameHappiness;
    }

    public int getGameWeightLoss() {
        return gameWeightLoss;
    }

    public boolean isWinner() {
        int tempWin = (int) (Math.random());
        if (tempWin > 1) {
            return true;
        } else {
            return false;
        } 
    }
}

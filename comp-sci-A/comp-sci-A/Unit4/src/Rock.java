public class Rock  {
    private double hardness;
    @SuppressWarnings("unused")
    private boolean isSmooth;
    private String type;

    public Rock () {
        hardness = 10.0;
        type = "Diamond";
    }

    public String toString() {
        return "hardness: " + hardness + "\ntype: " + type;
    }

    public Rock(double h, String t, boolean s) {
        hardness = h;
        type = t;
        isSmooth = s;
    }
}

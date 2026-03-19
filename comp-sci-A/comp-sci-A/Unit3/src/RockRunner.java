public class RockRunner {

    public static void main(String[] args) {
        Rock r = new Rock();
        Rock r1 = new Rock(8, "Granite", true);
        Rock r2 = new Rock();

        System.out.println(r.toString());
        System.out.println(r1.toString());
        System.out.println(r2.toString());
    }
}

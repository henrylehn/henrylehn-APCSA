public class FRQ_Pt_C {
    public static void main(String[] args) {
    String email = "first.last@email.com";
    int dot = email.indexOf(".");
    int atSymbol = email.indexOf("@");
    String firstName = email.substring(0,dot);
    String lastName = email.substring(dot+1,atSymbol);
    String user1 = firstName + "_" + lastName;
    String firstInital = email.substring(0,1);
    String user2 = firstInital + "_" + lastName;
    int firstNameLength = firstName.length();
    int lastNameLength = lastName.length();
    int randomLetterFirst = (int)(Math.random() * firstNameLength);
    int randomLetterLast = (int)(Math.random() * lastNameLength-2);
    String user3 = (firstName.substring(randomLetterFirst,randomLetterFirst+1)) + "_" + (lastName.substring(randomLetterLast,randomLetterLast+3));
    System.out.println(user1);
    System.out.println(user2);
    System.out.println(user3);
    }
}

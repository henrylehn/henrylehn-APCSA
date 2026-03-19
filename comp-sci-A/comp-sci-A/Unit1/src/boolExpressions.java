import java.util.Scanner;
public class boolExpressions {
    public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);


    String dbux = "un"; // database username example
    System.out.print("Enter your username: ");
    String uiun = scan.nextLine(); // user input username

    String dbpx = "pw"; // database password example
    System.out.print("Enter your password: ");
    String uipw = scan.nextLine(); // user input password

    boolean correctUN = uiun.equals(dbux);
    boolean correctPW = uipw.equals(dbpx);
    int code2FAx = 684348; //example code
    String dbue = "secure.email@email.com"; //database user email
    if (!(correctUN == true) || !(correctPW == true)) {
        System.out.println("Access Denied.");
        System.out.print("Forgot Username or password? (Y/n)");
        if (scan.nextLine().equals("y") || scan.nextLine().equals("Y")) {
            System.out.print("Enter email: ");
            String uiee = scan.nextLine(); //user input example email
            if ( uiee.equals(dbue)) {
                System.out.print("Enter verification code sent to '" + uiee + "'': ");
                int userCode2FA = scan.nextInt();
                if (userCode2FA == code2FAx) {
                    System.out.print("username or Password? (U/p)");
                if (scan.nextLine().equals("U") || scan.nextLine().equals("u")) {
                    System.out.print("enter your new username: ");
                    dbux = scan.nextLine();
                } else {
                    System.out.print("Enter your new password: ");
                    dbpx = scan.nextLine();
                    System.out.print("Your password has been updated. Please login again.");
                }
                } else {
                    System.out.println("Incorrect verification code. Access Denied.");
                }
            } else {System.out.println("Email not recognized. Access Denied.");}
        } else {System.out.println("Incorrect Username or Password. Access Denied.");}
    } else {System.out.println("Access Granted.");}
    scan.close();
    }
}
            
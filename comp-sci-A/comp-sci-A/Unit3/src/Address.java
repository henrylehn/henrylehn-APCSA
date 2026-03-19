public class Address {
    private String firstName;
    private String lastName;
    private String email;
    private int phoneNumber;

    public Address(String firstName, String lastName, String email, int phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String newEmail) {
    email = newEmail;
    }

    public void setPhone(int newPhone) {
    phoneNumber = newPhone;
    }

    
    public String toString() {
    return lastName + ", " + firstName + "\n" + "E: " + email + "\n" + "T: "+ phoneNumber;
    }

    public String getEmail(){
    return email;
    }

    public String getFirstName(){
    return firstName;
    }

    public String getLastname(){
    return lastName;
    }

    public int getPhone(){
    return phoneNumber;
    }

}
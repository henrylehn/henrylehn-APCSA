public class AddressRunner {
    public static void main(String[] args) {
        Address p = new Address("John", "Doe", "henry_lehn@bullis.com", 1234567890);
        String email = p.getEmail();
        System.out.println(email);
        p.setEmail("henry_lehn@bullis.org");
        System.out.println(email);
        
    }
}
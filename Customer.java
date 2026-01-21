public class Customer extends Person {

    public Customer(String fullName, String email) {
        super(fullName, email);
    }

    @Override
    public String toString() {
        return "Customer{name='" + fullName + "', email='" + email + "'}";
    }
}


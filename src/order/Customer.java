package order;

public class Customer {
    private final String name;
    private final String phone;

    public Customer(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
    public static boolean isValidName(String name) {
        return name.trim().matches("[a-zA-Z ]{2,50}");
    }

    public static boolean isValidNumber(String phone) {
        return phone.trim().matches("\\+998\\d{9}");
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
}

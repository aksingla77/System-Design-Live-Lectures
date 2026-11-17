package t05_generics;

class Customer {
    private final String name;
    private final String phone;

    Customer(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    String getName() {
        return name;
    }

    String getPhone() {
        return phone;
    }
}

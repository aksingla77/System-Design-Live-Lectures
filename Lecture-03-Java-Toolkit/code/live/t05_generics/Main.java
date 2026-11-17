package t05_generics;

public class Main {
    public static void main(String[] args) {
        Repository<MenuItem> menu = new Repository<>();
        menu.save("D1", new MenuItem("Masala Dosa", 120));
        menu.save("P1", new MenuItem("Paneer Tikka", 250));


        Repository<Customer> customers = new Repository<>();
        customers.save("9876543210", new Customer("Rahul", "9876543210"));

        MenuItem dosa = menu.findById("D1");
        System.out.println(dosa.getName() + " costs Rs " + dosa.getPrice());
        System.out.println("Customer: " + customers.findById("9876543210").getName());
        System.out.println("Dishes stored: " + menu.count());
    }
}

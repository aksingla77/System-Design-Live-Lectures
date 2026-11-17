package t03_collections;

import java.util.Objects;                                          // new

class MenuItem {
    private final String name;
    private final double price;

    MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    String getName() {
        return name;
    }

    double getPrice() {
        return price;
    }

    @Override                                                      // new
    public boolean equals(Object other) {                          // new
        if (!(other instanceof MenuItem)) {                        // new
            return false;                                          // new
        }                                                          // new
        MenuItem item = (MenuItem) other;                          // new
        return name.equals(item.name) && Double.compare(price, item.price) == 0; // new
    }                                                              // new

    @Override                                                      // new
    public int hashCode() {                                        // new
        return Objects.hash(name, price);                          // new
    }                                                              // new
}

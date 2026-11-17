package t08_lambdas;

class MenuItem {
    private final String name;
    private final double price;
    private final boolean isVeg;

    MenuItem(String name, double price, boolean isVeg) {
        this.name = name;
        this.price = price;
        this.isVeg = isVeg;
    }

    String getName() {
        return name;
    }

    double getPrice() {
        return price;
    }

    boolean isVeg() {
        return isVeg;
    }

    @Override
    public String toString() {
        return name + " Rs " + price;
    }
}

package slide06_employee.after;

// Only data. No business rules, so no team needs to change it.
class Employee {
    private final String name;
    private final int hoursWorked;
    private final int rate;

    Employee(String name, int hoursWorked, int rate) {
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.rate = rate;
    }

    String getName() {
        return name;
    }

    int getHoursWorked() {
        return hoursWorked;
    }

    int getRate() {
        return rate;
    }
}

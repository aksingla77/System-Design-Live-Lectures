package slide06_employee.after;

// Accounts owns this class
class PayCalculator {
    int calculatePay(Employee e) {
        int regular = regularHours(e);
        int overtime = e.getHoursWorked() - regular;
        return regular * e.getRate() + overtime * e.getRate() * 2;
    }

    private int regularHours(Employee e) {
        return Math.min(e.getHoursWorked(), 45);    // Accounts' rule
    }
}

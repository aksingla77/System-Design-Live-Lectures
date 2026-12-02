package slide06_employee.after;

public class Main {
    public static void main(String[] args) {
        Employee ravi = new Employee("Ravi", 48, 100);
        System.out.println("Pay: Rs " + new PayCalculator().calculatePay(ravi));
        System.out.println("HR report: " + new HoursReporter().reportHours(ravi));

        // Pay Rs 5100 (Accounts' 45) and "Ravi: 40 regular hours, 8 overtime" (HR's 40).
        // Both teams are right.
    }
}

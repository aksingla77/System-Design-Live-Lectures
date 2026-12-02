package slide06_employee.before;

public class Main {
    public static void main(String[] args) {
        Employee ravi = new Employee("Ravi", 48, 100);
        System.out.println("Pay: Rs " + ravi.calculatePay());
        System.out.println("HR report: " + ravi.reportHours());

        // With 40: Pay Rs 5600, "Ravi: 40 regular hours, 8 overtime"
        // With 45: Pay Rs 5100, "Ravi: 45 regular hours, 3 overtime"
        //          Accounts is right. HR's report is now wrong, and HR asked for nothing.
    }
}

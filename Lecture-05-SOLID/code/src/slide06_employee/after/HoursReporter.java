package slide06_employee.after;

// HR owns this class
class HoursReporter {
    String reportHours(Employee e) {
        int regular = regularHours(e);
        return e.getName() + ": " + regular + " regular hours, "
                + (e.getHoursWorked() - regular) + " overtime";
    }

    private int regularHours(Employee e) {
        return Math.min(e.getHoursWorked(), 40);    // HR's rule
    }
}

package slide06_employee.before;

class Employee {
    private final String name;
    private final int hoursWorked; //48
    private final int rate; //100

    Employee(String name, int hoursWorked, int rate) {
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.rate = rate;
    }

    int calculatePay() {                        // Accounts uses this - (>45)
        int regular = regularHours(); //45
        int overtime = hoursWorked - regular; //3
        return regular * rate + overtime * rate * 2; //45*100 + 3*100*2 = 5100
    }

    String reportHours() {                      // HR uses this
        return name + ": " + regularHours() + " regular hours, "
                + (hoursWorked - regularHours()) + " overtime";
    } //Ravi: 40 regular hours, 8 overtime. 

    // Shared by both teams.
    // Accounts asks: "overtime only after 45 hours". Change 40 to 45 and run again.
    private int regularHours() {
        return Math.min(hoursWorked, 45);
    }
}

// Ravi: 48 hours at Rs 100.
// Accounts: "overtime only after 45 hours".
// Dev changes 40 to 45 in regularHours().
// calculatePay()? reportHours()?

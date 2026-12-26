// Alexander Kwabena Owusu
// 22460433
// Q3 - Polymorphism


public class Payroll {

    // a) Calculate total payroll
    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (int i = 0; i < staff.length; i++) {
            total = total + staff[i].calculatePay();
        }

        return total;
    }

    // b) Calculate bonus (10%)
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    // Calculate bonus using a given percentage
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    // c) Describe employee
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked "
                    + h.getHoursWorked() + " hours.";
        }

        else if (e instanceof CommissionEmployee c) {
            return c.getName() + " sold GHS "
                    + c.getSalesTotal();
        }

        else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}

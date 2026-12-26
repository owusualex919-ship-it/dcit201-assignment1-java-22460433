// Alexander Kwabena Owusu
// 22460433
// Q3 - Polymorphism


public class PayrollTest {

    public static void main(String[] args) {

        // Create the four employee types
        Employee employee = new Employee("Ama Mensah", "ST001", 3000);

        HourlyEmployee hourly = new HourlyEmployee(
                "John Mensah", "ST002", 0, 20, 180);

        CommissionEmployee commission = new CommissionEmployee(
                "Peter Owusu", "ST003", 2000, 10000, 0.05);

        Intern intern = new Intern("Mary Annan", "ST004");

        // Store all four employees in one array
        Employee[] staff = {employee, hourly, commission, intern};

        // Loop through the employees
        for (int i = 0; i < staff.length; i++) {

            System.out.println(staff[i]);

            System.out.println("Description: " + Payroll.describe(staff[i]));

            System.out.println("10% Bonus: GHS "
                    + Payroll.calculateBonus(staff[i]));

            System.out.println("15% Bonus: GHS "
                    + Payroll.calculateBonus(staff[i], 15));

            System.out.println("--------------------------------");
        }

        // Display total payroll
        System.out.println("Total Payroll: GHS "
                + Payroll.totalPayroll(staff));
    }
}
// Alexander Kwabena Owusu
// 22460433
// Q3 - Polymorphism


public class CommissionEmployee extends Employee {

    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double monthlySalary,
                              double salesTotal, double commissionRate) {

        super(name, staffId, monthlySalary);

        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + (salesTotal * commissionRate);
    }

    @Override
    public String getRole() {
        return "Commission";
    }

public double getSalesTotal() {
    return salesTotal;
}
}

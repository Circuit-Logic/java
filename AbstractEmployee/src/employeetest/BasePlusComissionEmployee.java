package employeetest;


public class BasePlusComissionEmployee extends ComissionEmployee {
    private double BaseSalary;

    public BasePlusComissionEmployee(Name name, int Age, String Address, double ComissionRate, double GrossSales, double BaseSalary) {
        super(name, Age, Address, ComissionRate, GrossSales);
        this.BaseSalary = (BaseSalary > 0 ? BaseSalary : 0);
    }

    public double getBaseSalary() {
        return BaseSalary;
    }

    public void setBaseSalary(double BaseSalary) {
        this.BaseSalary = (BaseSalary > 0 ? BaseSalary : 0);
    }


    public double earning() {

        return getBaseSalary() + super.earning();
    }

    @Override
    public String toString() {
        return String.format("%s\nBase Plus Commission Employee:\nBaseSalary=%.2f\nTotal Earning=%.2f",
                super.toString(), getBaseSalary(), earning());
    }
}

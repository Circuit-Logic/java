/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package employeetest;

/**
 *
 * @author musab
 */
public class SalaryEmpolyee extends Employee {
    
    private double Salary;
    
    public SalaryEmpolyee(Name name, int Age, String Address,double Salary)
    {
        super(name,Age,Address);
        if(Salary<=0)
            throw new IllegalArgumentException("Salary should be above 0");
        this.Salary=Salary;  
    }

    public double getSalary() {
        return Salary;
    }

    public void setSalary(double Salary) {
        if(Salary<=0)
            throw new IllegalArgumentException("Salary should be above 0");
        this.Salary = Salary;
        //this.Salary = (Salary>=1000 ? Salary : 1000);
    }
    
    public double earning()
    {
        return getSalary();
    }

    @Override
    public String toString() {
        return "Employee Info:SalaryEmployee\n"
                +"Name="+getName()
                +"\nAge="+getAge()
                +"\nAddress="+getAddress()
                +"\nEID="+getEID()
                +"\nSalary=" + Salary;
    }
    
    
    
    
    
    
}

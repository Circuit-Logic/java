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
public abstract class Employee extends Person {
    
    private static int Counter;
    private final int EID;
        
    public Employee(Name name,int Age,String Address)
    {
      //implicity call for super constructor
      super(name,Age,Address);
      EID=++Counter;
      
    }
    public Employee(Employee E)
    {
        this(E.getName(),E.getAge(),E.getAddress());
    }

    public static int getCounter() {
        return Counter;
    }

    public int getEID() {
        return EID;
    }

    @Override
    public String toString() {
        return "Employee Info:\n"+super.toString()+"\nEID=" + EID;
        //return "Employee Info:\n"+"Name="+getName()+"\nAge="+getAge()+"Address="+getAddress()+"\nEID=" + EID + "\nSalary=" + Salary;
    }
    public abstract double earning();
    
}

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
public class ComissionEmployee extends Employee{
    private double ComissionRate;
    private double GrossSales;
    
    public ComissionEmployee(Name name, int Age, String Address,double ComissionRate,double GrossSales )
    {
       super(name,Age,Address);
       this.ComissionRate=(ComissionRate>0 && ComissionRate<1)?ComissionRate:0.2;
       this.GrossSales=(GrossSales>0?GrossSales:0);
    }

    public double getComissionRate() {
        return ComissionRate;
    }

    public void setComissionRate(double ComissionRate) {
        this.ComissionRate=(ComissionRate>0 && ComissionRate<1)?ComissionRate:0.2;
    }

    public double getGrossSales() {
        return GrossSales;
    }

    public void setGrossSales(double GrossSales) {
        this.GrossSales=(GrossSales>0?GrossSales:0);
    }

    @Override
    public String toString() {
        return String.format("%s\nComission Employee:\nComissionRate=%.2f \nGrossSales=%.2f\nYour Earning=%.2f",super.toString(),ComissionRate,GrossSales,earning());
                //"ComissionEmployee:\n" + "ComissionRate=" + ComissionRate + "\nGrossSales=" + GrossSales;
    }
    
    public double earning()
    {
        return this.getComissionRate()*this.getGrossSales();
    }
    
    
    
    
}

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
public class HourlyEmployee extends Employee {
    private int wage;
    private int WeekHours;
    
    public HourlyEmployee(Name name,int Age,String Address,int wage,int WeekHours)
    {
        super(name,Age,Address);
        this.wage = (wage>100 ? wage:100);
        this.WeekHours = (WeekHours>0 &&WeekHours<=168 ? WeekHours : 40); 
    }  

    public int getWage() {
        return wage;
    }

    public void setWage(int wage) {
        this.wage = (wage>100 ? wage:100);
    }

    public int getWeekHours() {
        return WeekHours;
    }

    public void setWeekHours(int WeekHours) {
        this.WeekHours = (WeekHours>0 &&WeekHours<=168 ? WeekHours : 40); 
    }
    
   public double earning()
   {
       /*if(getWeekHours()<=40)
           return getWage()*getWeekHours();
       else
           return 40*getWage()+(getWeekHours()-40)*1.5*getWage();*/
       return (getWeekHours()<=40) ? getWage()*getWeekHours() : 40*getWage()+(getWeekHours()-40)*1.5*getWage();
   }
   @Override
    public String toString() {
        return String.format("%s\nHoulry Employee:\nWage=%d \nWeekHourly=%d\nYour Earning=%.2f",super.toString(),getWage(),getWeekHours(),earning());
                //"ComissionEmployee:\n" + "ComissionRate=" + ComissionRate + "\nGrossSales=" + GrossSales;
    }
    
    
}

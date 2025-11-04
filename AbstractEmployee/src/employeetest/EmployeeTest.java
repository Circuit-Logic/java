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
public class EmployeeTest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        SalaryEmpolyee SE = new SalaryEmpolyee(new Name("Ali","Rami"),25,"Al Ain",25000);
        ComissionEmployee CE = new ComissionEmployee(new Name("Heba","Ahmad"),28,"Dubai",0.25,75000);        
        HourlyEmployee HE  =new HourlyEmployee(new Name("Rami","Rami"),30,"Abu Dhabi",200,50);
        
        BasePlusComissionEmployee BPCE = new BasePlusComissionEmployee(new Name("Amed","Ali"), 32, "Al Ain", 232, 200, 20000);
        
        
        System.out.println(SE.earning());
        System.out.println(CE.earning());
        System.out.println(HE.earning());
        System.out.println(SE);
        System.out.println(CE);
        System.out.println(HE);
        System.out.println(BPCE);

        
        
        
        
    }
    
}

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
public class Person {
    private static int Counter=0;
    protected Name name; //Compsoition
    private int Age;
    private String Address;
    
   
    public Person(Name name,int Age, String Address) {
        if(name==null)
            throw new IllegalArgumentException("Null Name is not accepted");
        if(Age<0)
            throw new IllegalArgumentException("Age should be Positive");
        if(Address==null || Address.isEmpty())
            throw new IllegalArgumentException("Address should not be null or empty");
        this.name = new Name(name);
        this.Age = Age;
        this.Address = Address;
        Counter++;
        }
    
    public static int getCounter() {
        return Counter;
    }
    public Name getName() {
        return new Name(name);
    }

    public void setName(Name name) {
        if(name==null)
            throw new IllegalArgumentException("Null Name is not accepted");
        this.name = new Name(name);
    }

    public int getAge() {
        return Age;
    }

    public void setAge(int Age) {
        if(Age<0)
            throw new IllegalArgumentException("Age should be Positive");
        this.Age = Age;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String Address) {
        this.Address = Address;
    }

    @Override
    public String toString() {
        return "Name=" + name +"\nAge=" + Age + "\nAddress=" + Address;
    }
    
    
    
    
}

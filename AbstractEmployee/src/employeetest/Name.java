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
public class Name {
    private String FName="Ahmad";//Default value
    private String LName="Ahmad";//Default Value

    public Name()
    {
        
    }
    public Name(String FName, String LName) {
        if(FName== null)
            throw new IllegalArgumentException("Null FName");
        if(LName == null)
            throw new IllegalArgumentException("Null LName");
        this.FName = FName;
        this.LName = LName;
    }
    public Name(Name name)
    {
       this(name.FName,name.LName);
    }
    public void setName(String FName, String LName) {
        if(FName == null)
            throw new IllegalArgumentException("Null FName");
        if(LName == null)
            throw new IllegalArgumentException("Null LName");
        this.FName = FName;
        this.LName = LName;
    }

    
    public String getFName() {
        return FName;
    }

    public void setFName(String FName) {
        if(FName == null)
            throw new IllegalArgumentException("Null FName");
        this.FName = FName;
    }

    public String getLName() {
        return LName;
    }

    public void setLName(String LName) {
        if(LName == null)
            throw new IllegalArgumentException("Null LName");
        this.LName = LName;
    }

    @Override
    public String toString() {
        return String.format("%s %s",FName,LName);
        //return "Name= "+FName+" "+LName;
    }
    
}

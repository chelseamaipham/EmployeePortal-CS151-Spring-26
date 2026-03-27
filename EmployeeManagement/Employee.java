package EmployeeManagement;
public abstract class Employee {
    protected int employeeID;
    protected String firstName;
    protected String lastName;
    protected int departmentID;
    protected int referralCount;
    protected String email;
    protected String phone;

    public String getFullName(){
        return firstName + " " + lastName;
    } 

    public int getDepartmentID(){
        return this.departmentID;
    }

    public int getEmployeeID(){
        return this.employeeID;
    }

    public void addReferral() {
        referralCount++;
    }

    public int getReferralCount() {
        return this.referralCount;
    }

    public String getPhone(){
        return this.phone;
    }

    public String getEmail(){
        return this.email;
    }

    public void updateContactInfo(String e, String p){
        this.email = e;
        this.phone = p;
    }

    public abstract String getPay();
    public abstract String getEmploymentType();
}

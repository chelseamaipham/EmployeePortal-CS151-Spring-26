package EmployeeManagement;
public abstract class Employee {
    protected int employeeID;
    protected String firstName;
    protected String lastName;
    protected int departmentID;
    protected int referralCount;

    public String getFullName(){
        return firstName + " " + lastName;
    } 

    public int getDepartmentID(){
        return departmentID;
    }

    public int getEmployeeID(){
        return employeeID;
    }

    public void addReferral() {
        referralCount++;
    }

    public int getReferralCount() {
        return referralCount;
    }

    public abstract String getPay();
    public abstract String getEmploymentType();
}

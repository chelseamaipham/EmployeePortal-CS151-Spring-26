package EmployeeManagement;
public abstract class Employee {

    /**
    * Abstract base class representing an employee in the system.
    * Contains common employee attributes and methods for managing
    * contact info, referrals, scheduling, and payroll.
    *
    * @param employeeID
    * @param firstName
    * @param lastName
    * @param departmentID
    * @param referralCount
    * @param email
    * @param phone
    * @param schedule
    */

    protected int employeeID;
    protected String firstName;
    protected String lastName;
    protected int departmentID;
    protected int referralCount;
    protected String email;
    protected String phone;
    protected Schedule schedule = new Schedule();
    

    public String getFullName(){
        return firstName + " " + lastName;
    } 

    public int getDepartmentID() throws NullPointerException{
        if(this.departmentID == 0){
            throw new NullPointerException("Employee Not in any Department");
        }
        return this.departmentID;
    }

    public int getEmployeeID(){
        if(this.employeeID == 0){
            throw new NullPointerException("Employee Not with valid ID");
        }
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
    public abstract double calculateBonus();

    public void setEmployeeID(int employeeID) {
        this.employeeID = employeeID;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setDepartmentID(int departmentID) {
        this.departmentID = departmentID;
    }

    public void setReferralCount(int referralCount) {
        this.referralCount = referralCount;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Schedule getSchedule() {
        return this.schedule;
    }
}

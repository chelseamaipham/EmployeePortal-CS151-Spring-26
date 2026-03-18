public abstract class Employee {
    protected int employeeID;
    protected String firstName;
    protected String lastName;
    protected int departmentID;

    public String getFullName(){
        return firstName + " " + lastName;
    } 

    public int getDepartmentID(){
        return departmentID;
    }

    public int getEmployeeID(){
        return employeeID;
    }

    public abstract String getPay();
    public abstract String getEmploymentType();
}

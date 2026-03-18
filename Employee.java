public abstract class Employee {
    protected int employeeId;
    protected String firstName;
    protected String lastName;
    protected int departmentId;

    public String getFullName(){
        return firstName + " " + lastName;
    } 

    public int getDepartmentId(){
        return departmentId;
    }

    public int getEmployeeID(){
        return employeeId;
    }

    public abstract String getPay();
    public abstract String getEmploymentType();
}

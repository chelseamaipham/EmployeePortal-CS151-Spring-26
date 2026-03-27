package EmployeeManagement;
import java.util.ArrayList;

public class Department {
    /**
     * Controls employee Department changes.
     * 
     * @param di The Department ID.
     * @param dn The Department Name.
     * @param hc The head count of how many people within the ArrayList of employees
     * @param b Information about the Department's budget
     * @param e Addressing the employee 
     * 
     */
    private int departmentID;
    private String departmentName;

    public ArrayList<Employee> headCount;
    private double budget;

    public Department(int di, String dn, ArrayList<Employee> hc, int b){
        this.departmentID = di;
        this.departmentName = dn;
        this.headCount = hc;
        this.budget = b;
    }

    public int getDepartmentID(){
        return this.departmentID;
    }

    public String getDepartmentName(){
        return this.departmentName;
    }

    public double getBudget(){
        return this.budget;
    }

    public void setBudget(double b){
        this.budget = b;
    }

    public void addEmployee(Employee e){
        if(this.headCount.contains(e)){
            System.out.println(this.departmentName + "already contains " + e.getFullName());
        }else{
            headCount.add(e);
        }
    }

    //Implementation of removeEmployee with Employee object, could be changed to remove based on id at later point
    public void removeEmployee(Employee e){
        if(!this.headCount.contains(e)){
            System.out.println("No employee " + e.getFullName() + " present in " + this.departmentName);
        }else{
            headCount.remove(e);
        }
    }

    public ArrayList<String> getEmployeeList(){
        ArrayList<String> employeeList = new ArrayList<String>();
        for(Employee e: headCount){
            employeeList.add(e.getFullName());
        }
        return employeeList;
    }
}

package EmployeeManagement;
import java.util.ArrayList;

public class Department {
    private int departmentID;
    private String departmentName;
    static int count;

    public ArrayList<Employee> headCount;
    private double budget;

    public Department(int di, String dn, ArrayList<Employee> hc, int b) throws Exception{
        count++;
        if(count > 100){
            throw new Exception("Exceeded object limit");
        }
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

    public int getNumInDept(){
        return headCount.size();
    }

    public static void resetCount() {
        count = 0;
    }
}

package EmployeeManagement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Department implements Reportable, Approver {
    /**
     * Controls employee Department changes.
     * 
     * @param di The Department ID.
     * @param dn The Department Name.
     * @param hc The head count of how many people within the ArrayList of employees.
     * @param b Information about the Department's budget.
     * @param e Addressing the employee.
     */


    private int departmentID;
    private String departmentName;
    static int count = 0;
    private static int MAX_INSTANCE = 100;

    public HashMap<Integer, Employee> headCount;
    private double budget;

    public Department(int di, String dn, HashMap<Integer, Employee> hc, double b) throws Exception{
        count++;
        if(count > MAX_INSTANCE){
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

    public void setDepartmentID(int departmentID) {
        this.departmentID = departmentID;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void setHeadCount(HashMap<Integer, Employee> headCount) {
        this.headCount = headCount;
    }

    public void addEmployee(Employee e){
        if(this.headCount.containsValue(e)){
            System.out.println(this.departmentName + "already contains " + e.getFullName());
        }else{
            e.setDepartmentID(this.departmentID);
            headCount.put(e.getEmployeeID(), e);
        }
    }

    //Implementation of removeEmployee with Employee object, could be changed to remove based on id at later point
    public void removeEmployee(int ID){
        if(!this.headCount.containsKey(ID)){
            System.out.println("No employee with ID " + ID + " present in " + this.departmentName);
        }else{
            headCount.get(ID).setDepartmentID(0);
            headCount.remove(ID);
        }
    }

    public ArrayList<String> getEmployeeList(){
        ArrayList<String> employeeList = new ArrayList<String>();
        for(Integer ID: headCount.keySet()){
            employeeList.add(headCount.get(ID).getFullName());
        }
        return employeeList;
    }

    public HashMap<Integer, Employee> getEmployees(){
        return this.headCount;
    }

    public int getNumInDept(){
        return headCount.size();
    }

    public static void resetCount() {
        count = 0;
    }

    @Override
    public String toString() {
        return "Department: " + this.departmentID +
         "\nDepartment Name: " + this.departmentName +
          "\nBudget: " + this.budget +
          "\nNumber of Employees in Department: " + this.getNumInDept() +
           "\n Head Count: " + this.getEmployeeList();
    }

    @Override
    public String generateEmployeeReport(Employee e) {
        return "Employee Report for " + e.getFullName() + " in " + departmentName +
               ": Department ID " + e.getDepartmentID();
    }

    @Override
    public String generateDepartmentReport(Department d) {
        StringBuilder sb = new StringBuilder("Department " + d.getDepartmentName() + " Employees:\n");
        for (Employee e : d.getEmployees().values()) {
            sb.append("- ").append(e.getFullName()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public double calculateBudgetImpact(Employee e) {
        // Example: simple fixed budget per employee
        return 1000.0; 
    }

    @Override
    public boolean approveRequest(Employee e, String requestType) {
        // Example logic
        return true;
    }

    @Override
    public boolean rejectRequest(Employee e, String requestType) {
        return false;
    }

    @Override
    public String pendingRequests(Employee e) {
        return "No pending requests for " + e.getFullName();
    }
}

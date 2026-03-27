package EmployeeManagement;
public class HourlyEmployee extends Employee{
    static int count;
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String f, String l, int ei, int di, double hr, double hw, String e, String p) throws Exception{
        count++;
        if(count > 100){
            throw new Exception("Exceeded object limit");
        }
        this.firstName = f;
        this.lastName = l;
        this.employeeID = ei;
        this.departmentID = di;
        this.hourlyRate = hr;
        this.hoursWorked = hw;
        this.email = e;
        this.phone = p;
    }

    @Override
    public String getPay() {
        Double pay = hourlyRate*hoursWorked;
        String pay_string = String.format("%.2f", pay);
        return "$" + pay_string;
    }

    @Override
    public String getEmploymentType(){
        return "Hourly Employee";
    }

    public void setRate(double hr){
        this.hourlyRate = hr;
    }

    public void setHW(double hw){
        this.hoursWorked = hw;
    }

    @Override
    public String toString(){
        String string = """
                Name: {this.getFullName()}
                Employee ID: {this.getEmployeeID()}
                Department ID: {thus.getDepartmentID()}
                """;
        return string;
    }

    public static void resetCount() {
        count = 0;
    }
}

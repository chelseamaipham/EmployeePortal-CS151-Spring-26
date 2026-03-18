public class HourlyEmployee extends Employee{
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String f, String l, int ei, int di, double hr, double hw){
        this.firstName = f;
        this.lastName = l;
        this.employeeId = ei;
        this.departmentId = di;
        this.hourlyRate = hr;
        this.hoursWorked = hw;
    }

    @Override
    public String getPay() {
        return "$" + hourlyRate*hoursWorked;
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
}

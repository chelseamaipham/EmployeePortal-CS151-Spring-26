package EmployeeManagement;
public class HourlyEmployee extends Employee{

    /**
     * Represents an hourly employee in the system, extending the base Employee class.
     * Manages hourly rate, hours worked, pay calculation, and bonus eligibility.
     *
     * @param count
     * @param MAX_INSTANCE
     * @param hourlyRate
     * @param hoursWorked
     * @param f firstName
     * @param l lastName
     * @param ei employeeID
     * @param di departmentID
     * @param hr hourlyRate
     * @param hw hoursWorked
     * @param e email
     * @param p phone
     */
    
    static int count = 0;
    static int MAX_INSTANCE = 100;
    private double hourlyRate;
    private int hoursWorked;

    public HourlyEmployee(String f, String l, int ei, int di, double hr, int hw, String e, String p) throws Exception{
        count++;
        if(count > MAX_INSTANCE){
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

    @Override
    public double calculateBonus(){
        if(hoursWorked > 40){
            return hourlyRate*hoursWorked*0.05;
        }
        System.out.println("No bonus recieved");
        return 0;
    }

    public String estimateAnnualPay() {
        Double annPay = hourlyRate * hoursWorked * 52;
        String payString = String.format("%.2f", annPay);
        return "$" + payString;
    }

    public boolean isFullTime() {
        return hoursWorked >= 40;
    }

    public double getRate(){
        return this.hourlyRate;
    }

    public int getHW(){
        return this.hoursWorked;
    }

    public void setRate(double hr){
        this.hourlyRate = hr;
    }

    public void setHW(int hw){
        this.hoursWorked = hw;
    }

    @Override
    public String toString(){
        return "Name: " + this.getFullName() +
               "\nEmployment Type: " + this.getEmploymentType() +
               "\n Is Full Time?: " + this.isFullTime() +
               "\nEmployee ID: " + this.getEmployeeID() + 
               "\nDepartment ID: " + this.getDepartmentID() +
               "\nEmail: " + this.getEmail() + 
               "\nPhone: " + this.getPhone() + 
               "\nReferrals: " + this.getReferralCount() +
               "\nHourly Rate: " + this.getRate() +
               "\nHours Worked: " + this.getHW() +
               "\nEstimated Annual Pay: " + this.estimateAnnualPay() +
               "\nTotal Bonus: " + this.calculateBonus();
    }

    public static void resetCount() {
        count = 0;
    }
}

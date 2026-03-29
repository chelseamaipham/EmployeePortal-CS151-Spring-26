package EmployeeManagement;

public class Payroll {

    public void wageStatus(Employee e) {
        System.out.println(e.getFullName() + " wage status: " + e.getPay());
    }


    public void payFrequency(Employee e, String frequency) {
        System.out.println(e.getFullName() + " has pay frequency of: " + frequency);
    }


    public void requestPayStub(Employee e) {
        System.out.println("|| Pay Stub generated for: " + e.getFullName() + "              ||");
        System.out.println("||===========================================================||");
        System.out.println("Employee ID: " + e.employeeID);
        System.out.println("Employment type: " + e.getEmploymentType());
        System.out.println("Earnings: " + e.getPay());
    }


    public void requestPayrollReport(Department dept) {
        System.out.println("Payroll report for " + dept.getDepartmentName());
        for (Employee e : dept.headCount.values()) {
            System.out.println(e.getFullName() + " - " + e.getPay());
        }
    }


    public void projectedHours(Employee e, double hours) {
        System.out.println(e.getFullName() + " projected hours: " + hours);
    }


    public void bonusPay(Employee e, double amount, String bonusType) {
    if (bonusType.equals("referral")) {
        System.out.println(e.getFullName() + " has " + e.getReferralCount() + " referral(s)");
        System.out.println(e.getFullName() + " received a referral bonus of $" + amount);
    } else {
        System.out.println(e.getFullName() + " received a " + bonusType + " bonus of $" + amount);
    }
}





}

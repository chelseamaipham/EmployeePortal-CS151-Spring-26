package EmployeeManagement;

public class Payroll {

    public void wageStatus(Employee e) {
        System.out.println(e.getFullName() + " wage status: " + e.getPay());
    }


    public void payFrequency(Employee e, String frequency) {
        System.out.println(e.getFullName() + " has pay frequency of: " + frequency);
    }


    public void requestPayStub(Employee e) {
        System.out.println("||==================================||");
        System.out.println("||         EMPLOYEE PAY STUB        ||");
        System.out.println("||==================================||");
        System.out.println("||  Name:          " + e.getFullName() + "          ||");
        System.out.println("||  Employee ID:   " + e.getEmployeeID() + "          ||");
        System.out.println("||  Dept ID:       " + e.getDepartmentID() + "          ||");
        System.out.println("||  Type:          " + e.getEmploymentType() + "          ||");
        System.out.println("||  Email:         " + e.getEmail() + "          ||");
        System.out.println("||  Phone:         " + e.getPhone() + "          ||");
        System.out.println("||==================================||");
        System.out.println("||           EARNINGS               ||");
        System.out.println("||==================================||");

        if (e instanceof HourlyEmployee) {
            HourlyEmployee he = (HourlyEmployee) e;
            System.out.println("||  Hourly Rate:   " + he.getRate());
            System.out.println("||  Hours Worked:  " + he.getHW());
            System.out.println("||  Current Pay:   " + he.getPay());
            System.out.println("||  Annual Pay:    " + he.estimateAnnualPay());
        } else {
            System.out.println("||  Current Pay:   " + e.getPay());
        }
        System.out.println("||==================================||");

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

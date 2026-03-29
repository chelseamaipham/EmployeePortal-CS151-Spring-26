package EmployeeManagement;

public class Payroll {

    public void wageStatus(Employee e) {
        System.out.println(e.getFullName() + " wage status: " + e.getPay());
    }


    public void payFrequency(Employee e, String frequency) {
        System.out.println(e.getFullName() + " has pay frequency of: " + frequency);
    }


    public void requestPayStub(Employee e) {
            System.out.println("||=======================================================||");
            System.out.println("||               EMPLOYEE PAY STUB                       ||");
            System.out.println("||=======================================================||");
            System.out.println("||  Name:              " + String.format("%-34s", e.getFullName())      + "||");
            System.out.println("||  Employee ID:       " + String.format("%-34s", e.getEmployeeID())    + "||");
            System.out.println("||  Department ID:     " + String.format("%-34s", e.getDepartmentID())  + "||");
            System.out.println("||  Employment Type:   " + String.format("%-34s", e.getEmploymentType())+ "||");
            System.out.println("||  Email:             " + String.format("%-34s", e.getEmail())         + "||");
            System.out.println("||  Phone:             " + String.format("%-34s", e.getPhone())         + "||");
            System.out.println("||=======================================================||");
            System.out.println("||               EARNINGS                                ||");
            System.out.println("||=======================================================||");
            if (e instanceof HourlyEmployee) {
                HourlyEmployee he = (HourlyEmployee) e;
                System.out.println("||  Hourly Rate:       " + String.format("%-34s", "$" + he.getRate())           + "||");
                System.out.println("||  Hours Worked:      " + String.format("%-34s", he.getHW() + " hrs")          + "||");
                System.out.println("||  Full Time:         " + String.format("%-34s", he.isFullTime() ? "Yes" : "No")+ "||");
                System.out.println("||-------------------------------------------------------||");
                System.out.println("||  Current Pay:       " + String.format("%-34s", he.getPay())                  + "||");
                System.out.println("||  Est. Annual Pay:   " + String.format("%-34s", he.estimateAnnualPay())       + "||");
            } else {
                System.out.println("||  Current Pay:       " + String.format("%-34s", e.getPay())                   + "||");
            }
            System.out.println("||=======================================================||");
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


package EmployeeManagement;

public class Payroll implements Reportable, Scheduler {
    /**
     * Creates Pay Stubs and manages Payroll for all employees, including bonuses.
     * 
     * @param e
     * @param frequency
     * @param dept
     * @param hours
     * @param amount
     * @param bonustype
     * @param slot
     */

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



    public void requestPayrollReport(Department d) {
        System.out.println("Payroll report for " + d.getDepartmentName());
        for (Employee e : d.headCount.values()) {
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



@Override
public boolean canAssignShift(Employee e, String slot) {
    Schedule schedule = e.getSchedule();
    return schedule.getTotalHours() < 40;
}

@Override
public void resetSchedule(Employee e) {
    e.getSchedule().resetSchedule(e); 
}

@Override
public String scheduleSummary(Employee e) {
    return e.getSchedule().scheduleSummary(e);
}

@Override
    public String generateEmployeeReport(Employee e) {
        StringBuilder sb = new StringBuilder();
        sb.append("Employee Payroll Report:\n");
        sb.append("Name: ").append(e.getFullName()).append("\n");
        sb.append("Employee ID: ").append(e.getEmployeeID()).append("\n");
        sb.append("Dept ID: ").append(e.getDepartmentID()).append("\n");
        sb.append("Employment Type: ").append(e.getEmploymentType()).append("\n");
        sb.append("Current Pay: ").append(e.getPay()).append("\n");
        if (e instanceof HourlyEmployee he) {
            sb.append("Hourly Rate: ").append(he.getRate()).append("\n");
            sb.append("Hours Worked: ").append(he.getHW()).append("\n");
            sb.append("Estimated Annual Pay: ").append(he.estimateAnnualPay()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public String generateDepartmentReport(Department d) {
        StringBuilder sb = new StringBuilder();
        sb.append("Department Payroll Report: ").append(d.getDepartmentName()).append("\n");
        for (Employee e : d.headCount.values()) {
            sb.append(e.getFullName()).append(" - ").append(e.getPay()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public double calculateBudgetImpact(Employee e) {
        HourlyEmployee he = (HourlyEmployee) e;
        double impact = he.getHW() * he.getRate();
        if (e instanceof HourlyEmployee) {
            impact += (he.getHW()*he.getRate()*52) - (he.getHW()*he.getRate());
        }
        return impact;
    }
}


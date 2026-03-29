package EmployeeManagement;

public class Payroll implements Reportable, Scheduler {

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
            impact += (he.getHW()*he.getRate()*52) - (he.getHW()*he.getRate()); // future impact
        }
        return impact;
    }
}

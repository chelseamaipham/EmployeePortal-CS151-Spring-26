package EmployeeManagement;

public class Recruitment implements Reportable {
    /**
     * Makes sure that proper rewards are given for Recruitment activites across departments and externally hired candidates.
     * 
     * @param e
     * @param fromDept
     * @param toDept
     */

    public void transferEmployee(Employee e, Department fromDept, Department toDept) {
        if (e == null || fromDept == null || toDept == null) {
            throw new IllegalArgumentException("Please ensure that the Employee and Departments are not empty.");
        }
 
        if (!fromDept.headCount.containsValue(e)) {
            System.out.println("Unable to transfer employee: " + e.getFullName() + " is not in " + fromDept.getDepartmentName() + ".");
            return;
        }
 
        fromDept.removeEmployee(e.getEmployeeID());
        toDept.addEmployee(e);
 
        System.out.println(e.getFullName() + " transferred from " + fromDept.getDepartmentName() + " to " + toDept.getDepartmentName() + ".");
    }    

    public void fireEmployee(Employee e, Department dept) {
        if (e == null || dept == null) {
            throw new IllegalArgumentException("Please ensure that the Employee and Departments are not empty.");
        }

        dept.removeEmployee(e.getEmployeeID());
        System.out.println(e.getFullName() + " has been removed from " + dept.getDepartmentName() + ".");
    }

    public void hireEmployee(Employee e, Department dept) {
        if (e == null || dept == null) {
            throw new IllegalArgumentException("Please ensure that the Employee and Departments are not empty.");
        }

        dept.addEmployee(e);
        System.out.println(e.getFullName() + " has been hired and added to " + dept.getDepartmentName() + ".");
    }

    public void internalHire(Employee e, Department fromDept, Department toDept) {
        if (e == null || fromDept == null || toDept == null) {
            throw new IllegalArgumentException("Please ensure that the Employee and Departments are not empty.");
        }

        transferEmployee(e, fromDept, toDept);
        System.out.println(e.getFullName() + " has been internally hired into " + toDept.getDepartmentName() + ".");
    }

    public void referral(Employee referrer, Employee candidate, Department dept) {
        if (referrer == null || candidate == null || dept == null) {
            throw new IllegalArgumentException("Please ensure that the Employee and Departments are not empty.");
        }
        
        dept.addEmployee(candidate);
        referrer.addReferral();
        System.out.println(referrer.getFullName() + " referred " + candidate.getFullName()); 
    }

    @Override
    public String generateEmployeeReport(Employee e) {
        return "Recruitment Report for Employee: " + e.getFullName() +
               "\nEmployee ID: " + e.getEmployeeID() +
               "\nDepartment ID: " + e.getDepartmentID() +
               "\nReferral Count: " + e.getReferralCount();
    }

    @Override
    public String generateDepartmentReport(Department d) {
        StringBuilder sb = new StringBuilder();
        sb.append("Recruitment Report for Department: ").append(d.getDepartmentName()).append("\n");
        for (Employee e : d.headCount.values()) {
            sb.append(e.getFullName())
              .append(" - Referrals: ").append(e.getReferralCount())
              .append("\n");
        }
        return sb.toString();
    }

    @Override
    public double calculateBudgetImpact(Employee e) {
        double costPerReferral = 500;
        return e.getReferralCount() * costPerReferral;
    }
}

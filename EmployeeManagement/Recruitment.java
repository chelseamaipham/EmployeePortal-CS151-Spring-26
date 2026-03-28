package EmployeeManagement;

public class Recruitment {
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
        referrer.addReferral(); // add to referralCount
        System.out.println(referrer.getFullName() + " referred " + candidate.getFullName()); 
    }
}

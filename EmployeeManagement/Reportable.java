package EmployeeManagement;

public interface Reportable {
    String generateEmployeeReport(Employee e);
    String generateDepartmentReport(Department d);
    double calculateBudgetImpact(Employee e);
}

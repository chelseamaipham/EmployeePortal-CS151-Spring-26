package EmployeeManagement;

public interface Scheduler {
    boolean canAssignShift(Employee e, String slot);
    void resetSchedule(Employee e);
    String scheduleSummary(Employee e);
}

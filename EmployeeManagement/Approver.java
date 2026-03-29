package EmployeeManagement;

public interface Approver {
    boolean approveRequest(Employee e, String requestType);
    boolean rejectRequest(Employee e, String requestType);
    String pendingRequests(Employee e);
}

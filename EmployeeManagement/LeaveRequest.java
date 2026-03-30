package EmployeeManagement;

public class LeaveRequest implements Reportable, Approver {

    /**
     * Represents a leave request submitted by an employee.
     * Implements Reportable and Approver interfaces for generating reports
     * and handling leave approval and rejection.
     *
     * @param requestID
     * @param status
     * @param leaveType
     * @param numDaysLeave
     * @param employee
     * @param hoursLeftPTO
     * @param reason
     * @param MAX_INSTANCE
     * @param count
     */

    private int requestID;
    private String status;
    private String leaveType;
    private int numDaysLeave;
    public Employee employee;
    private int hoursLeftPTO;
    private String reason;
    private LeaveRequest leaveRequest;
    static int MAX_INSTANCE = 100;
    static int count;

    public LeaveRequest(Employee employee, String status, int requestID, String leaveType, int numDaysLeave, int hoursLeftPTO, String reason) throws Exception{
        count++;
        if(count > MAX_INSTANCE){
            throw new Exception("Exceeded object limit");
        }

        this.employee = employee;
        this.status = status;
        this.requestID = requestID;
        this.leaveType = leaveType;
        this.numDaysLeave = numDaysLeave;
        this.hoursLeftPTO = hoursLeftPTO;
        this.reason = reason;
    }

    public String requestLeave() {
        this.status = "Pending";
        System.out.println("Leave request submitted for employee: " + employee.getFullName());
        return "Pending";
    }
    public boolean isLeaveApproved(){
        if(status.equals("Approved")){
            return true;
        } else {
            return false;
        }
    }

    public String requestStatus(){
        System.out.println("Leave Request Status: " + status);

        return status;
    }

    public int getHoursLeftPTO(){
        System.out.println("Hours of PTO left: " + hoursLeftPTO);
        return hoursLeftPTO;
    }

    public int getNumDaysLeave(){
        System.out.println("Number of days of leave left: " + numDaysLeave);
        return numDaysLeave;
    }

    public void approveLeave(){
        if(this.status.equals("Pending")){
            this.status = "Approved";
        }
    }

    public void rejectLeave(){
        if(this.status.equals("Pending")){
            this.status = "Rejected";
        }
    }

    public String leaveReason(String reason){
        this.reason = reason;
        return this.reason;
    }

    @Override
    public boolean approveRequest(Employee e, String requestType) {
        if (e.equals(employee) && "leave".equalsIgnoreCase(requestType) && "Pending".equals(status)) {
            approveLeave();
            return true;
        }
        return false;
    }

    @Override
    public boolean rejectRequest(Employee e, String requestType) {
        if (e.equals(employee) && "leave".equalsIgnoreCase(requestType) && "Pending".equals(status)) {
            rejectLeave();
            return true;
        }
        return false;
    }

    @Override
    public String pendingRequests(Employee e) {
        if(e.equals(employee) && "Pending".equals(status)) {
            return "Pending leave request: " + numDaysLeave + " days, type: " + leaveType;
        }
        return "No pending leave requests for " + e.getFullName();
    }   

    @Override
    public String generateEmployeeReport(Employee e) {
        if(e.equals(employee)) {
            return "Leave Report for " + e.getFullName() + ": " + numDaysLeave + " days, status: " + status;
        }
        return "";
    }

    @Override
    public String generateDepartmentReport(Department d) {
        StringBuilder sb = new StringBuilder("Leave Report for Department " + d.getDepartmentName() + ":\n");
        for(Employee e : d.getEmployees().values()) {
            if(e.equals(employee)) {
                sb.append("- ").append(generateEmployeeReport(e)).append("\n");
            }
        }
        return sb.toString();
    }

    @Override
    public double calculateBudgetImpact(Employee e) {
        if(e.equals(employee)) {
            return numDaysLeave * 200.0;
        }
        return 0;
    }
}

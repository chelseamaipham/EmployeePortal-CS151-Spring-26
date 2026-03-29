package EmployeeManagement;
public class LeaveRequest {
    private int requestID;
    private String status;
    private String leaveType;
    private int numDaysLeave;
    private Employee employee;
    private int hoursLeftPTO;
    private String reason;

    public LeaveRequest(Employee employee, String status, int requestID, String leaveType, int numDaysLeave, int hoursLeftPTO, String reason){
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
    public void approveLeave(String status){
        if(this.status.equals("Pending")){
            this.status = "Approved";
        }
    }
    public void rejectLeave(String status){
        if(this.status.equals("Pending")){
            this.status = "Rejected";
        }
    }

    public String leaveReason(String reason){
        this.reason = reason;
        return this.reason;
    }


}

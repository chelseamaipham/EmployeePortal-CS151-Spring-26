package EmployeeManagement;

public class Benefits implements Reportable,Approver {

    /**
     * Manages employee benefits enrollment, plan levels, and benefit status.
     * Implements Reportable and Approver interfaces for generating reports
     * and handling benefit approval requests.
     *
     * @param employee
     * @param planLevel
     * @param status
     * @param benefitID
     * @param enrollmentDate
     * @param expiryDate
     * @param cancelReason
     * @param count
     * @param MAX_INSTANCE
     * @param active
     */

    public Employee employee;
    private String planLevel;
    private String status;
    private int benefitID;
    private String enrollmentDate;
    private String expiryDate;
    private String cancelReason;
    static int count;
    static int MAX_INSTANCE = 100;
    private Benefits benefits;
    private boolean active = true;

    public Benefits(Employee employee, String planLevel, String status, int benefitID, String enrollmentDate, String expiryDate, String cancelReason) throws Exception{
        count++;
        if(count > MAX_INSTANCE){
            throw new Exception("Exceeded object limit");
        }

        this.employee = employee;
        this.planLevel = planLevel;
        this.status = status;
        this.benefitID = benefitID;
        this.enrollmentDate = enrollmentDate;
        this.expiryDate = expiryDate;
        this.cancelReason = cancelReason;
    }
    
    public String getStatus(){
        return status;
    }
    public void setStatus(String s){
        status = s;
    }
    public String getPlanLevel(){
        return planLevel;
    }
    public void changePlanLevel(String s){
        planLevel = s;
    }
    public int getBenefitID(){
        return benefitID;
    }
    public void setBenefitID(int i){
        benefitID = i;
    }
    public String currentBenefits(int benefitID){
        if(benefitID == 1) {
            return "Medical Coverage";
        }
        if(benefitID == 2) {
            return "Medical Coverage and Dental Coverage";
        }
        if(benefitID == 3){
            return "Medical Coverage and Dental Coverage";
        }
        return "No Benefits";
    }
    public String benefitStatus(String status){
        if(status.equals("Active")){
            return currentBenefits(benefitID);
        } else {
            return "You are not actively covered";
        }
    }
    public String cancelEnrollment(String reason){
        if(!status.equals("Active")){
            return "Benefits are inactive";
        }
        status = "Canceled";
        cancelReason = reason;

        return "Benefits canceled: " + reason;
    }

    public String getEnrollmentDate(){
        return enrollmentDate;
    }
    public void setEnrollmentDate(String e){
        enrollmentDate = e;
    }
    public String getExpiryDate(){
        return expiryDate;
    }
    public void setExpiryDate(String s){
        expiryDate = s;
    }

    @Override
    public String generateEmployeeReport(Employee e) {
        String activeString = "";
        if(active){
            activeString = "Active";
        }else{
            activeString = "Inactive";
        }
        return "Benefits Report for " + e.getFullName() + ": Plan " + planLevel +
               ", Status: " + activeString;
    }

    @Override
    public String generateDepartmentReport(Department d) {
        StringBuilder sb = new StringBuilder("Benefits report for Department " + d.getDepartmentName() + ":\n");
        for (Employee e : d.getEmployees().values()) {
            sb.append("- ").append(generateEmployeeReport(e)).append("\n");
        }
        return sb.toString();
    }

    @Override
    public double calculateBudgetImpact(Employee e) {
        switch (planLevel.toLowerCase()) {
            case "gold": return 5000;
            case "silver": return 3000;
            default: return 1000;
        }
    }

    @Override
    public boolean approveRequest(Employee e, String requestType) {
        return active;
    }

    @Override
    public boolean rejectRequest(Employee e, String requestType) {
        return !active;
    }

    @Override
    public String pendingRequests(Employee e) {
        if(active){
            return "No pending benefits requests for " + e.getFullName();
        }else{
            return "Benefits inactive";
        }
    }
}
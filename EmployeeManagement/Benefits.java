package EmployeeManagement;
public class Benefits {
    /**
     * Documents and changes Employee benefits.
     * 
     * @param employee
     * @param planLevel
     * @param status
     * @param benefitID
     * @param s
     * 
     * 
     *  + benefitStatus() : String
        + currentBenefits() : boolean 
        + cancelEnrollment(Benefits cancelReason) : void
        + enrollmentDate() :  java.time.LocalDate 
        + expiryDate() : java.time.LocalDate    
     */

    private Employee employee;
    private String planLevel;
    private String status;
    private int benefitID;

    public Benefits(Employee employee, String planLevel, String status, int benefitID){
        this.employee = employee;
        this.planLevel = "";
        this.status = "";
        this.benefitID = benefitID;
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
}

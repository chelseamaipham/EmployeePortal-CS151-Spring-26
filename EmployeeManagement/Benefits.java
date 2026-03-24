package EmployeeManagement;
public class Benefits {
    private Employee employee;
    private String planLevel;
    private String status;
    private int benefitID;

    public Benefits(Employee employee, String planLevel, String status, int benefitID){
        this.employee = employee;
        this.planLevel = planLevel;
        this.status = status;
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

import java.util.Scanner;
import EmployeeManagement.HourlyEmployee;
import EmployeeManagement.Employee;
import EmployeeManagement.Recruitment;
import EmployeeManagement.Department;
import java.util.HashMap;

public class Main {
    //Where UI/UX will be managed
    //static ArrayList<Employee> empList = new ArrayList<Employee>();
    static HashMap<Integer, Employee> empMap = new HashMap<Integer, Employee>();
    static HashMap<Integer, Department> deptList = new HashMap<Integer, Department>();
    
    static Recruitment recruitment = new Recruitment();
            public static void main(String[] args) throws Exception {
            Scanner scanner = new Scanner(System.in);
            String input;
            while(true) {
                System.out.println();
                System.out.println("Main Menu");
                System.out.println("----------------");
                System.out.println("1. Employee");
                System.out.println("2. Department");
                System.out.println("3. Recruitment");
                System.out.println("4. Payroll");
                System.out.println("5. Benefits");
                System.out.println("6. Leave Request");
                System.out.println("Enter a choice: 1-6 (or EXIT)");
                input = scanner.nextLine();
    
                if(input.equals("EXIT")){
                    System.out.println("Exiting Program...");
                    System.exit(0);
                    return;
                }
    
                switch(input){
                    case "1":
                        employeeMenu(scanner);
                        break;
                    case "2":
                        departmentMenu(scanner);
                        break;
                    case "3": // added recruitmentMenu
                        recruitmentMenu(scanner);
                        break;
                }
            }
        }
    
        public static void employeeMenu(Scanner scanner) throws Exception {
            while(true){
                System.out.println("Employee Menu");
                System.out.println("----------------");
                System.out.println("1. Add Employee");
                System.out.println("2. View Emloyees");
                System.out.println("3. Return to previous Menu");
                System.out.println("Enter Choices 1-(TBD) (or EXIT)");
                String input = scanner.nextLine();
    
                if(input.equals("EXIT")){
                    System.out.println("Exiting Program...");
                    System.exit(0);
                    return;
                }
                switch (input){
                    case "1":
                        System.out.println("Input paramters for Hourly Employee:");
                        System.out.println("Input first name");
                        String fn = scanner.nextLine();
                        System.out.println("Input last name:");
                        String ln = scanner.nextLine();
                        System.out.println("Input employee ID");
                        int ei = scanner.nextInt();
                        HourlyEmployee newEmp = new HourlyEmployee(fn, ln, ei, 0, 0, 0,"email","(111)123-4567");
                        empMap.put(ei, newEmp);
                        break;

                    case "2":
                        System.out.println("What Employee do you want to view in more detail?");
                        for(Integer ID : empMap.keySet()){
                            System.out.println(ID + ": " + empMap.get(ID).getFullName());
                        }
                        input = scanner.nextLine();
                        if(input.equals("EXIT")){
                            System.out.println("Exiting Program...");
                            System.exit(0);
                            return;
                        }
                        Integer intInput = Integer.parseInt(input);
                        if(empMap.containsKey(intInput)){
                            Employee selectedEmployee = empMap.get(intInput);
                            System.out.println(selectedEmployee.toString());
                            break;
                        }
                        break;
                    case "3":
                        System.out.println("Returning to previous menu");
                        return;
                    default:
                        System.out.println("Invalid response");
                }
            }
        }

        public static void departmentMenu(Scanner scanner) throws Exception {
            while(true){
                System.out.println("Department Menu");
                System.out.println("1. ");
            }
        }

        public static void recruitmentMenu(Scanner scanner) throws Exception {
            while(true) {
                // RecruitmentMenu Options 
                
                // Print employee menu options (1-3 + EXIT)
                // Read user input
                // Work in progress

                System.out.println();
                System.out.println("Recruitment Menu");
                System.out.println("----------------");
                System.out.println("1. Hire Employee");
                System.out.println("2. Fire Employee");
                System.out.println("3. Transfer Employee");
                System.out.println("4. Internal Hire");
                System.out.println("5. Referral");
                System.out.println("6. Return to previous menu");
                System.out.println("Enter Choices 1-6 (or EXIT)");
                String input = scanner.nextLine();

            if(input.equals("EXIT")){
                System.out.println("Exiting Program...");
                System.exit(0);
                return;
            }

            switch(input){
                case "1": // HIRES
                    System.out.println("Enter first name of new employee:");
                    String fn = scanner.nextLine();

                    System.out.println("Enter last name of new employee:");
                    String ln = scanner.nextLine();

                    System.out.println("Enter employee ID:");
                    int ei = Integer.parseInt(scanner.nextLine());

                    System.out.println("Enter hourly rate:");
                    double hr = Double.parseDouble(scanner.nextLine());

                    System.out.println("Enter hours worked:");
                    int hw = Integer.parseInt(scanner.nextLine());

                    System.out.println("Enter email:");
                    String email = scanner.nextLine();

                    System.out.println("Enter phone:");
                    String phone = scanner.nextLine();

                    System.out.println("Enter department ID to hire into:");
                    int deptID = Integer.parseInt(scanner.nextLine());
                    if(!deptList.containsKey(deptID)){
                        System.out.println("Department not found.");
                        break;
                    }

                    HourlyEmployee newEmp = new HourlyEmployee(fn, ln, ei, deptID, hr, hw, email, phone);
                    empMap.put(ei, newEmp);
                    recruitment.hireEmployee(newEmp, deptList.get(deptID));

                    break;


                case "2": // FIRES
                    System.out.println("Select employee to fire:");
                    // Scanner
                    System.out.println("Select department to remove from:");
                    // Scanner

                    // Employee firedEmp = empList.get(fireEmpIndex);                    

                    if(deptList.isEmpty()){
                        System.out.println("That department has not been found.");
                        break;
                    }
                    break;


                case "3": // TRANSFERS
                    System.out.println("Select employee to transfer:");
                    // Scanner

                    if(empList.isEmpty()){
                        System.out.println("The employee has not been found.");
                        break;
                    }

                    System.out.println("Select department to transfer FROM:");
                    // Scanner
                    System.out.println("Select department to transfer TO:");
                    // Scanner
                    break;

                
                case "4": // INTERNAL HIRES
                    if(empList.isEmpty()){
                        System.out.println("The employee has not been found.");
                        break;
                    }
                
                    System.out.println("Select employee for internal hire:");
                    // Scanner
                    break;

                
                case "5": // REFERRALS
                    if(empList.isEmpty()){
                        System.out.println("The employee has not been found.");
                        break;
                    }
                    System.out.println("Select referring employee:");
                    // Scanner
                    System.out.println("Enter first name of candidate for position:");
                    // Scanner
                    System.out.println("Enter last name of candidate:");
                    // Scanner 
                    
                    if(deptList.isEmpty()){
                        System.out.println("No departments found.");
                        break;
                    }
                    break;


                case "6": // RETURNING
                    System.out.println("That department has not been found.");
                    return;

            }
        }

        //public static void recruitmentMenu(Scanner scanner) throws Exception {

        }
    }
}

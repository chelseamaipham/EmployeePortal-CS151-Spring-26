import java.util.Scanner;
import EmployeeManagement.HourlyEmployee;
import EmployeeManagement.Employee;
import EmployeeManagement.Recruitment;
import EmployeeManagement.Department;
import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    //Where UI/UX will be managed
    //static ArrayList<Employee> empList = new ArrayList<Employee>();
    static HashMap<Integer, Employee> empMap = new HashMap<Integer, Employee>();
    static ArrayList<Department> deptList = new ArrayList<Department>();
    static Recruitment recruitment = new Recruitment();
            public static void main(String[] args) throws Exception {
            Scanner scanner = new Scanner(System.in);
            String input;
            while(true) {
                System.out.println();
                System.out.println("Main Menu");
                System.out.println("---------");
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
                        System.out.println("Input first Name");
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
                System.out.println("6. Return to previous Menu");
                System.out.println("Enter Choices 1-6 (or EXIT)");
                String input = scanner.nextLine();

            if(input.equals("EXIT")){
                System.out.println("Exiting Program...");
                System.exit(0);
                return;
            }
        }
    }
}

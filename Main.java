import java.util.Scanner;
import EmployeeManagement.HourlyEmployee;
import EmployeeManagement.Employee;
import EmployeeManagement.Recruitment;
import EmployeeManagement.Department;
import EmployeeManagement.Benefits;
import java.util.HashMap;

public class Main {
    //Where UI/UX will be managed
    //static ArrayList<Employee> empList = new ArrayList<Employee>();
    static HashMap<Integer, Employee> empMap = new HashMap<Integer, Employee>();
    static HashMap<Integer, Department> deptList = new HashMap<Integer, Department>();
    static HashMap<Integer, Benefits> benefitsMap = new HashMap<Integer, Benefits>();
    
    static Recruitment recruitment = new Recruitment();
            public static void main(String[] args) throws Exception {
                HourlyEmployee initialEmp = new HourlyEmployee("John", "Doe", 1234, 5678, 30, 20, "example@email.com", "(123) 246-1357");   
                empMap.put(initialEmp.getEmployeeID(), initialEmp);
                HashMap<Integer,Employee> initialHeadCount = new HashMap<Integer,Employee>();
                initialHeadCount.put(initialEmp.getEmployeeID(), initialEmp);
                Department initialDept = new Department(5678, "Accounting", initialHeadCount, 80000); 
                deptList.put(initialDept.getDepartmentID(), initialDept);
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
                    case "3":
                        recruitmentMenu(scanner);
                        break;
                    //Someone needs to add case 4
                    case "5":
                        benefitsMenu(scanner);
                        break;
                }
            }
        }
    
        public static void employeeMenu(Scanner scanner) throws Exception {
            while(true){
                System.out.println("Employee Menu");
                System.out.println("----------------");
                System.out.println("1. Add Employee");
                System.out.println("2. List Emloyees");
                System.out.println("3. View Employee Detials");
                System.out.println("4. Update Contact Info");
                System.out.println("5. Update Work Info (Rate/Hours)");
                System.out.println("6. Return to previous Menu");
                System.out.println("Enter Choices 1-6 (or EXIT)");
                String input = scanner.nextLine();
    
                if(input.equals("EXIT")){
                    System.out.println("Exiting Program...");
                    System.exit(0);
                    return;
                }
                switch (input){
                    case "1":
                        System.out.println("Input paramters for Hourly Employee:");
                        System.out.println("Input first name: ");
                        String fn = scanner.nextLine();
                        System.out.println("Input last name: ");
                        String ln = scanner.nextLine();
                        System.out.println("Input employee ID: ");
                        int ei = scanner.nextInt();
                        System.out.println("Department ID: ");
                        int di = scanner.nextInt();
                        System.out.println("Hourly rate: ");
                        double hr = scanner.nextDouble();
                        System.out.println("Hours worked: ");
                        int hw = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Email: ");
                        String email = scanner.nextLine();
                        System.out.println("Phone: ");
                        String phone = scanner.nextLine();
                        HourlyEmployee emp = new HourlyEmployee(fn, ln, ei, di, hr, hw, email, phone);
                        empMap.put(ei, emp);
                        if(deptList.containsKey(emp.getDepartmentID())){
                            deptList.get(emp.getDepartmentID()).addEmployee(emp);
                        }
                        System.out.println("Employee added.");
                        break;

                    case "2":
                        if(empMap.isEmpty()){
                            System.out.println("No employees found.");
                            break;
                        }
                        for(Integer ID : empMap.keySet()){
                            System.out.println(ID + ": " + empMap.get(ID).getFullName());
                        }
                        break;
                    case "3":
                        System.out.println("Enter Employee ID: ");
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
                        } else {
                            System.out.println("Employee not found.");
                        }
                        break;
                    case "4":
                        System.out.println("Enter Employee ID: ");
                        input = scanner.nextLine();
                        if(input.equals("EXIT")){
                            System.out.println("Exiting Program...");
                            System.exit(0);
                            return;
                        }
                        intInput = Integer.parseInt(input);
                        if(empMap.containsKey(intInput)){
                            Employee selectedEmployee = empMap.get(intInput);
                            System.out.println("New Email: ");
                            String newEmail = scanner.nextLine();
                            System.out.println("New Phone: ");
                            String newPhone = scanner.nextLine();
                            selectedEmployee.updateContactInfo(newEmail, newPhone);
                            System.out.println("Contact info updated.");
                        }else{
                            System.out.println("Employee not found.");
                        }
                        break;

                    case "5":
                        System.out.println("Enter Employee ID: ");
                        input = scanner.nextLine();
                        if(input.equals("EXIT")){
                            System.out.println("Exiting Program...");
                            System.exit(0);
                            return;
                        }
                        intInput = Integer.parseInt(input);
                        if(empMap.containsKey(intInput)){
                            HourlyEmployee e = (HourlyEmployee) empMap.get(intInput);
                            System.out.println("New hourly rate: ");
                            e.setRate(Double.parseDouble(scanner.nextLine()));
                            System.out.println("New hours worked: ");
                            e.setHW(Integer.parseInt(scanner.nextLine()));
                            System.out.println("Work info updated.");
                        }else{
                            System.out.println("Employee not found.");
                        }
                        break;

                    case "6":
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
                System.out.println("----------------");
                System.out.println("1. Add Department");
                System.out.println("2. View Deparments");
                System.out.println("3. View Department Details");
                System.out.println("4. Set Budget");
                System.out.println("5. Return to previous menu");
                System.out.println("Enter choices 1-5 (or EXIT)");

                String input = scanner.nextLine();
    
                if(input.equals("EXIT")){
                    System.out.println("Exiting Program...");
                    System.exit(0);
                    return;
                }
                switch (input){
                    case "1":
                        System.out.println("Input parameters for department: ");
                        System.out.println("Input department name: ");
                        String dn = scanner.nextLine();
                        System.out.println("Input department ID: ");
                        int dID = scanner.nextInt();
                        System.out.println("Input starting budget: ");
                        double b = scanner.nextDouble();
                        HashMap<Integer, Employee> initialEmp = new HashMap<Integer,Employee>();
                        Department newDept = new Department(dID, dn, initialEmp, b);
                        deptList.put(dID, newDept);
                        System.out.println("Department added.");
                        break;
                    case "2":
                        if(deptList.isEmpty()){
                            System.out.println("No Departments");
                            break;
                        }
                        for(Integer ID: deptList.keySet()){
                            System.out.println(ID + ": " + deptList.get(ID).getDepartmentName());
                        }
                        break;
                    case "3":
                        System.out.println("Enter Department ID: ");
                        input = scanner.nextLine();
                        if(input.equals("EXIT")){
                            System.out.println("Exiting Program...");
                            System.exit(0);
                            return;
                        }
                        Integer intInput = Integer.parseInt(input);
                        if(deptList.containsKey(intInput)){
                            Department selectedDepartment = deptList.get(intInput);
                            System.out.println(selectedDepartment.toString());
                            break;
                        } else {
                            System.out.println("Department not found.");
                        }
                        break;
                    case "4":
                        System.out.println("Enter Department ID: ");
                        input = scanner.nextLine();
                        if(input.equals("EXIT")){
                            System.out.println("Exiting Program...");
                            System.exit(0);
                            return;
                        }
                        intInput = Integer.parseInt(input);
                        if(deptList.containsKey(intInput)){
                            Department d = deptList.get(intInput);
                            System.out.println("New budget: ");
                            d.setBudget(Double.parseDouble(scanner.nextLine()));
                            System.out.println("Department budget updated.");
                        }else{
                            System.out.println("Department not found.");
                        }
                        break;    
                    case "5":
                        System.out.println("Returning to previous menu");
                        return;
                    default:
                        System.out.println("Invalid response");
                }
            }
        }

        public static void recruitmentMenu(Scanner scanner) throws Exception {
            while (true) {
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

                if (input.equals("EXIT")) {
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
                            System.out.println("Employee: " + newEmp.getFullName() + ", has been hired.");

                        break;


                    case "2": // FIRES

                        if (deptList.isEmpty()) {
                            System.out.println("That department has not been found.");
                            break;
                        }

                        if (empMap.isEmpty()) {
                            System.out.println("No employees found.");
                            break;
                        }

                        for (Integer ID : empMap.keySet()) {
                            System.out.println(ID + ": " + empMap.get(ID).getFullName());
                        }

                        System.out.println("Select employee to fire:");
                        int fireEmpID = Integer.parseInt(scanner.nextLine());
                        if (!empMap.containsKey(fireEmpID)) {
                            System.out.println("Employee not found.");
                            break;
                        }
                        
                        Employee firedEmp = empMap.get(fireEmpID);

                        for (Integer ID : deptList.keySet()) {
                            System.out.println(ID + ": " + deptList.get(ID).getDepartmentName());
                        }

                        System.out.println("Select department to remove from:");
                        int fireDeptID = Integer.parseInt(scanner.nextLine());
                        if (!deptList.containsKey(fireDeptID)) {
                            System.out.println("Department not found.");
                            break;
                        }

                        recruitment.fireEmployee(firedEmp, deptList.get(fireDeptID));
                        empMap.remove(fireEmpID);
                        System.out.println(firedEmp.getFullName() + " has been removed.");
                        break;


                    case "3": // TRANSFERS
                    
                        if (empMap.isEmpty()) {
                            System.out.println("The employee has not been found.");
                            break;
                        }
                        
                        for (Integer ID : empMap.keySet()) {
                            System.out.println(ID + ": " + empMap.get(ID).getFullName());
                        }

                        System.out.println("Select employee to transfer:");
                        int transferEmpID = Integer.parseInt(scanner.nextLine());
                        if (!empMap.containsKey(transferEmpID)) {
                            System.out.println("Employee not found.");
                            break;
                        }

                        Employee transferEmp = empMap.get(transferEmpID);

                        if (deptList.isEmpty()) {
                            System.out.println("No departments found.");
                            break;
                        }

                        for (Integer ID : deptList.keySet()) {
                            System.out.println(ID + ": " + deptList.get(ID).getDepartmentName());
                        }

                        System.out.println("Select department to transfer FROM:");
                        int fromDeptID = Integer.parseInt(scanner.nextLine());
                        if (!deptList.containsKey(fromDeptID)) {
                            System.out.println("Department not found.");
                            break;
                        }

                        for (Integer ID : deptList.keySet()) {
                            System.out.println(ID + ": " + deptList.get(ID).getDepartmentName());
                        }


                        System.out.println("Select department to transfer TO:");
                        int toDeptID = Integer.parseInt(scanner.nextLine());
                        if (!deptList.containsKey(toDeptID)) {
                            System.out.println("Department not found.");
                            break;
                        }
                        recruitment.transferEmployee(transferEmp, deptList.get(fromDeptID), deptList.get(toDeptID));
                        break;


                    case "4": // INTERNAL HIRES
                        if (empMap.isEmpty()) {
                            System.out.println("The employee has not been found.");
                            break;
                        }

                        for (Integer ID : empMap.keySet()) {
                            System.out.println(ID + ": " + empMap.get(ID).getFullName());
                        }
                        
                        System.out.println("Select employee for internal hire:");
                        int internalEmpID = Integer.parseInt(scanner.nextLine());
                        if (!empMap.containsKey(internalEmpID)) {
                            System.out.println("Employee not found.");
                            break;
                        }

                        Employee internalEmp = empMap.get(internalEmpID);                
                        if (deptList.isEmpty()) {
                            System.out.println("No departments found.");
                            break;
                        }

                        for (Integer ID : deptList.keySet()) {
                            System.out.println(ID + ": " + deptList.get(ID).getDepartmentName());
                        }

                        System.out.println("Enter department ID to move FROM:");
                        int internalFromID = Integer.parseInt(scanner.nextLine());
                        if (!deptList.containsKey(internalFromID)) {
                            System.out.println("Department not found.");
                            break;
                        }

                        for (Integer ID : deptList.keySet()) {
                            System.out.println(ID + ": " + deptList.get(ID).getDepartmentName());
                        }

                        System.out.println("Enter department ID to move TO:");
                        int internalToID = Integer.parseInt(scanner.nextLine());
                        if (!deptList.containsKey(internalToID)) {
                            System.out.println("Department not found.");
                            break;
                        }

                        recruitment.internalHire(internalEmp, deptList.get(internalFromID), deptList.get(internalToID));
                        System.out.println(internalEmp.getFullName() + " internally hired successfully.");
                        break;


                    case "5": // REFERRALS
                        if (empMap.isEmpty()) {
                            System.out.println("The employee has not been found.");
                            break;
                        }
                        
                        for (Integer ID : empMap.keySet()) {
                            System.out.println(ID + ": " + empMap.get(ID).getFullName());
                        }

                        System.out.println("Select referring employee:");
                        int referrerID = Integer.parseInt(scanner.nextLine());
                        if (!empMap.containsKey(referrerID)) {
                            System.out.println("Employee not found.");
                            break;
                        }
                        Employee referrer = empMap.get(referrerID);

                        System.out.println("Enter first name of candidate for position:");
                        String cfn = scanner.nextLine();
                        System.out.println("Enter last name of candidate:");
                        String cln = scanner.nextLine();
                        System.out.println("Enter candidate employee ID:");
                        int cID = Integer.parseInt(scanner.nextLine());
                        System.out.println("Enter candidate hourly rate:");
                        double chr = Double.parseDouble(scanner.nextLine());
                        System.out.println("Enter candidate email:");
                        String cemail = scanner.nextLine();
                        System.out.println("Enter candidate phone:");
                        String cphone = scanner.nextLine();

                        if (deptList.isEmpty()) {
                            System.out.println("No departments found.");
                            break;
                        }

                        for (Integer ID : deptList.keySet()) {
                            System.out.println(ID + ": " + deptList.get(ID).getDepartmentName());
                        }

                        System.out.println("Enter department ID for candidate:");
                        int refDeptID = Integer.parseInt(scanner.nextLine());
                        if (!deptList.containsKey(refDeptID)) {
                            System.out.println("Department not found.");
                            break;
                        }

                        HourlyEmployee candidate = new HourlyEmployee(cfn, cln, cID, refDeptID, chr, 0, cemail, cphone);
                        recruitment.referral(referrer, candidate, deptList.get(refDeptID));
                        empMap.put(cID, candidate);
                        System.out.println(referrer.getFullName() + " successfully referred " + candidate.getFullName() + ".");
                        
                        break;


                    case "6": // RETURNING
                        System.out.println("Returning to previous menu.");
                        return;
                                
                    default:
                        System.out.println("Invalid response.");

                }
            }
        }
            public static void benefitsMenu(Scanner scanner) throws Exception {
                while(true) {
                    System.out.println("Benefits Menu");
                    System.out.println("----------------");
                    System.out.println("1. View Current Benefits");
                    System.out.println("2. View Benefit Status");
                    System.out.println("3. Cancel Enrollment");
                    System.out.println("4. Return to previous menu");
                    System.out.println("Enter choices 1-4 (or EXIT)");

                    String input = scanner.nextLine();

                    if (input.equals("EXIT")) {
                        System.out.println("Exiting Program...");
                        System.exit(0);
                        return;
                    }

                    switch (input) {
                        case "1":
                            System.out.println("Enter Employee ID: ");
                            int employeeID1 = Integer.parseInt(scanner.nextLine());

                            if (benefitsMap.containsKey(employeeID1)) {
                                Benefits b = benefitsMap.get(employeeID1);
                                System.out.println("Current Benefits: " + b.currentBenefits(b.getBenefitID()));
                            } else {
                                System.out.println("No benefits at this time.");
                            }
                            break;
                        case "2":
                            System.out.println("Enter Employee ID: ");
                            int empID1 = Integer.parseInt(scanner.nextLine());

                            if (benefitsMap.containsKey(empID1)) {
                                Benefits b = benefitsMap.get(empID1);
                                System.out.println("Benefit Status: " + b.benefitStatus(b.getStatus()));
                            } else {
                                System.out.println("No benefits at this time.");
                            }
                            break;
                        case "3":
                            System.out.println("Enter Employee ID: ");
                            int employeeID3 = Integer.parseInt(scanner.nextLine());
                            if (benefitsMap.containsKey(employeeID3)) {
                                Benefits b = benefitsMap.get(employeeID3);
                                System.out.println("Reason for Cancellation? ");
                                String reason = scanner.nextLine();
                                System.out.println(b.cancelEnrollment(reason));
                            } else {
                                System.out.println("No benefits at this time.");
                            }
                            break;
                        case "4":
                            System.out.println("Returning to previous menu");
                            return;
                    }
                }



        //public static void recruitmentMenu(Scanner scanner) throws Exception {

        }
    }


import java.util.Scanner;
import EmployeeManagement.HourlyEmployee;
import EmployeeManagement.Employee;
import EmployeeManagement.Recruitment;
import EmployeeManagement.Department;
import EmployeeManagement.Benefits;
import EmployeeManagement.LeaveRequest;
import EmployeeManagement.Schedule;
import EmployeeManagement.Payroll;
import java.util.HashMap;

public class Main {
    static HashMap<Integer, Employee> empMap = new HashMap<Integer, Employee>();
    static HashMap<Integer, Department> deptList = new HashMap<Integer, Department>();
    static HashMap<Integer, Benefits> benefitsMap = new HashMap<Integer, Benefits>();
    static HashMap<Integer, LeaveRequest> leaveRequestMap = new HashMap<Integer, LeaveRequest>();
    static HashMap<Integer, Schedule> scheduleMap = new HashMap<Integer, Schedule>();

    static Recruitment recruitment = new Recruitment();
    static Payroll payroll = new Payroll();

    public static void main(String[] args) throws Exception {

        // Create Departments
        HashMap<Integer, Employee> executiveHC = new HashMap<Integer, Employee>();
        HashMap<Integer, Employee> accountingHC = new HashMap<Integer, Employee>();
        HashMap<Integer, Employee> engineeringHC = new HashMap<Integer, Employee>();
        HashMap<Integer, Employee> hrHC = new HashMap<Integer, Employee>();
        HashMap<Integer, Employee> marketingHC = new HashMap<Integer, Employee>();

        Department executive = new Department(2000, "Executive", executiveHC,80000);
        Department accounting = new Department(1001, "Accounting", accountingHC,80000);
        Department engineering = new Department(1002, "Engineering", engineeringHC,120000);
        Department humanResources = new Department(1003, "Human Resources", hrHC, 60000);
        Department marketing = new Department(1004, "Marketing", marketingHC,75000);

        
        deptList.put(2000, executive);
        deptList.put(1001, accounting);
        deptList.put(1002, engineering);
        deptList.put(1003, humanResources);
        deptList.put(1004, marketing);


        // Create Existing Employees
        HourlyEmployee emp1  = new HourlyEmployee("John",     "Doe",              2001, 5678, 30.00, 20, "university@email.com", "(123) 246-1357");
        HourlyEmployee emp2  = new HourlyEmployee("Jane",     "Doe",              2002, 5678, 25.00, 40, "jane.doe@sjsu.com",               "(123) 345-0101");
        HourlyEmployee emp3  = new HourlyEmployee("Shannon",  "Lo",               2003, 5678, 18.50, 35, "shannon.lo@company.com",             "(456) 555-0102");
        HourlyEmployee emp4  = new HourlyEmployee("Yu Hsin",  "Lo",               2004, 5678, 22.00, 40, "yuhsin.lo@sjsu.com",              "(789) 242-0103");
        HourlyEmployee emp5  = new HourlyEmployee("Addison",  "Schleigh",         2005, 5678, 30.00, 32, "addison.schleigh@university.edu",       "(019) 529-0104");
        HourlyEmployee emp6  = new HourlyEmployee("Ysbrandt", "Seghers",          2006, 5678, 27.50, 40, "ysbrandt.seghers@csu.edu",       "(123) 510-0105");
        HourlyEmployee emp7  = new HourlyEmployee("Telvin",   "Zhong",            2007, 5678, 90.00, 20, "telvin.zhong@tiktok.com",           "(234) 434-0106");
        HourlyEmployee emp8  = new HourlyEmployee("Shruthi",  "Katta",            2008, 5678, 35.00, 40, "shruthi.katta@sjsu.com",          "(345) 555-0107");
        HourlyEmployee emp9  = new HourlyEmployee("Cynthia",  "Teniente-Matson",  2009, 5678, 24.00, 36, "cynthia.teniente-matson@sjsu.edu","(456) 398-0108");
        HourlyEmployee emp10 = new HourlyEmployee("Anh",      "Phoong",           2010, 5678, 99.00, 40, "anh.phoong@phoonglaw.org",             "(567) 676-0109");

        empMap.put(2001, emp1);
        empMap.put(2002, emp2);
        empMap.put(2003, emp3);
        empMap.put(2004, emp4);
        empMap.put(2005, emp5);
        empMap.put(2006, emp6);
        empMap.put(2007, emp7);
        empMap.put(2008, emp8);
        empMap.put(2009, emp9);
        empMap.put(2010, emp10);

        // also add them to the correct departments so they show in payroll reports
        executive.addEmployee(emp1);
        
        accounting.addEmployee(emp2);

        engineering.addEmployee(emp3);
        engineering.addEmployee(emp4);
        engineering.addEmployee(emp5);

        humanResources.addEmployee(emp6);
        humanResources.addEmployee(emp7);

        marketing.addEmployee(emp8);
        marketing.addEmployee(emp9);
        marketing.addEmployee(emp10);


        // add shifts for existing employees
        emp1.getSchedule().addShift("2026-03-02", 8);
        emp1.getSchedule().addShift("2026-03-04", 6);
        emp1.getSchedule().addShift("2026-03-06", 6);

        emp2.getSchedule().addShift("2026-03-02", 8);
        emp2.getSchedule().addShift("2026-03-03", 8);
        emp2.getSchedule().addShift("2026-03-04", 8);
        emp2.getSchedule().addShift("2026-03-05", 8);
        emp2.getSchedule().addShift("2026-03-06", 8);

        emp3.getSchedule().addShift("2026-03-02", 7);
        emp3.getSchedule().addShift("2026-03-03", 7);
        emp3.getSchedule().addShift("2026-03-04", 7);
        emp3.getSchedule().addShift("2026-03-05", 7);
        emp3.getSchedule().addShift("2026-03-06", 7);

        emp4.getSchedule().addShift("2026-03-02", 8);
        emp4.getSchedule().addShift("2026-03-03", 8);
        emp4.getSchedule().addShift("2026-03-04", 8);
        emp4.getSchedule().addShift("2026-03-05", 8);
        emp4.getSchedule().addShift("2026-03-06", 8);

        emp5.getSchedule().addShift("2026-03-09", 8);
        emp5.getSchedule().addShift("2026-03-10", 8);
        emp5.getSchedule().addShift("2026-03-11", 8);
        emp5.getSchedule().addShift("2026-03-12", 8);

        emp6.getSchedule().addShift("2026-03-09", 8);
        emp6.getSchedule().addShift("2026-03-10", 8);
        emp6.getSchedule().addShift("2026-03-11", 8);
        emp6.getSchedule().addShift("2026-03-12", 8);
        emp6.getSchedule().addShift("2026-03-13", 8);

        emp7.getSchedule().addShift("2026-03-09", 5);
        emp7.getSchedule().addShift("2026-03-11", 5);
        emp7.getSchedule().addShift("2026-03-13", 5);
        emp7.getSchedule().addShift("2026-03-16", 5);

        emp8.getSchedule().addShift("2026-03-16", 8);
        emp8.getSchedule().addShift("2026-03-17", 8);
        emp8.getSchedule().addShift("2026-03-18", 8);
        emp8.getSchedule().addShift("2026-03-19", 8);
        emp8.getSchedule().addShift("2026-03-20", 8);

        emp9.getSchedule().addShift("2026-03-16", 6);
        emp9.getSchedule().addShift("2026-03-17", 6);
        emp9.getSchedule().addShift("2026-03-18", 6);
        emp9.getSchedule().addShift("2026-03-19", 6);
        emp9.getSchedule().addShift("2026-03-20", 6);
        emp9.getSchedule().addShift("2026-03-23", 6);

        emp10.getSchedule().addShift("2026-03-23", 8);
        emp10.getSchedule().addShift("2026-03-24", 8);
        emp10.getSchedule().addShift("2026-03-25", 8);
        emp10.getSchedule().addShift("2026-03-26", 8);
        emp10.getSchedule().addShift("2026-03-27", 8);

        LeaveRequest lr1 = new LeaveRequest(emp1, "Pending", 1, "PTO", 5, 40, "Vacation");
        LeaveRequest lr2 = new LeaveRequest(emp2, "Pending", 2, "PTO", 3, 32, "Medical");
        leaveRequestMap.put(2001, lr1);
        leaveRequestMap.put(2002, lr2);

        Benefits b1 = new Benefits(emp1, "Gold", "Active", 1, "2025-01-01", "2026-01-01", "");
        Benefits b2 = new Benefits(emp2, "Silver", "Active", 2, "2025-01-01", "2026-01-01", "");
        benefitsMap.put(2001, b1);
        benefitsMap.put(2002, b2);


        Scanner scanner = new Scanner(System.in);
        String input;

        while (true) {
            System.out.println();
            System.out.println("||==============================||");
            System.out.println("||         MAIN  MENU           ||");
            System.out.println("||==============================||");
            System.out.println("||  1.  Employee                ||");
            System.out.println("||  2.  Department              ||");
            System.out.println("||  3.  Recruitment             ||");
            System.out.println("||  4.  Payroll                 ||");
            System.out.println("||  5.  Benefits                ||");
            System.out.println("||  6.  Leave Request           ||");
            System.out.println("||  7.  Schedule                ||");
            System.out.println("||==============================||");
            System.out.println("||  Enter 1-7   or   EXIT       ||");
            System.out.println("||==============================||");
            input = scanner.nextLine();

            if (input.equals("EXIT")) {
                System.out.println("Exiting Program...");
                System.exit(0);
                return;
            }

            switch (input) {
                case "1":
                    employeeMenu(scanner);
                    break;
                case "2":
                    departmentMenu(scanner);
                    break;
                case "3":
                    recruitmentMenu(scanner);
                    break;
                case "4":
                    payrollMenu(scanner);
                    break;
                case "5":
                    benefitsMenu(scanner);
                    break;
                case "6":
                    leaveRequestMenu(scanner);
                    break;
                case "7":
                    schedulingMenu(scanner);
                    break;    
            }
        }
    }

    public static void employeeMenu(Scanner scanner) throws Exception {
        while (true) {
            System.out.println();
            System.out.println("||======================================||");
            System.out.println("||           EMPLOYEE  MENU             ||");
            System.out.println("||======================================||");
            System.out.println("||  1.  Add Employee                    ||");
            System.out.println("||  2.  List Employees                  ||");
            System.out.println("||  3.  View Employee Details           ||");
            System.out.println("||  4.  Update Contact Info             ||");
            System.out.println("||  5.  Update Work Info (Rate/Hours)   ||");
            System.out.println("||  6.  Return to Previous Menu         ||");
            System.out.println("||======================================||");
            System.out.println("||  Enter 1-6   or   EXIT               ||");
            System.out.println("||======================================||");
            String input = scanner.nextLine();

            if (input.equals("EXIT")) {
                System.out.println("Exiting Program...");
                System.exit(0);
                return;
            }
            switch (input) {
                case "1":
                    System.out.println("Input parameters for Hourly Employee:");
                    System.out.println("Input first name: ");
                    String fn = scanner.nextLine();
                    System.out.println("Input last name: ");
                    String ln = scanner.nextLine();
                    System.out.println("Input employee ID: ");
                    int ei = Integer.parseInt(scanner.nextLine());
                    System.out.print("Department ID: ");
                    int di = Integer.parseInt(scanner.nextLine());
                    System.out.print("Hourly rate: ");
                    double hr = Double.parseDouble(scanner.nextLine());
                    System.out.print("Hours worked: ");
                    int hw = Integer.parseInt(scanner.nextLine());
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Phone: ");
                    String phone = scanner.nextLine();
                    HourlyEmployee emp = new HourlyEmployee(fn, ln, ei, di, hr, hw, email, phone);
                    empMap.put(ei, emp);
                    if (deptList.containsKey(emp.getDepartmentID())) {
                        deptList.get(emp.getDepartmentID()).addEmployee(emp);
                    }
                    System.out.println("Employee added.");
                    break;

                case "2":
                    if (empMap.isEmpty()) {
                        System.out.println("No employees found.");
                        break;
                    }
                    for (Integer ID : empMap.keySet()) {
                        System.out.println(ID + ": " + empMap.get(ID).getFullName());
                    }
                    break;

                case "3":
                    System.out.println("Enter Employee ID: ");
                    input = scanner.nextLine();
                    if (input.equals("EXIT")) {
                        System.out.println("Exiting Program...");
                        System.exit(0);
                        return;
                    }
                    Integer intInput = Integer.parseInt(input);
                    if (empMap.containsKey(intInput)) {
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
                    if (input.equals("EXIT")) {
                        System.out.println("Exiting Program...");
                        System.exit(0);
                        return;
                    }
                    intInput = Integer.parseInt(input);
                    if (empMap.containsKey(intInput)) {
                        Employee selectedEmployee = empMap.get(intInput);
                        System.out.println("New Email: ");
                        String newEmail = scanner.nextLine();
                        System.out.println("New Phone: ");
                        String newPhone = scanner.nextLine();
                        selectedEmployee.updateContactInfo(newEmail, newPhone);
                        System.out.println("Contact info updated.");
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case "5":
                    System.out.println("Enter Employee ID: ");
                    input = scanner.nextLine();
                    if (input.equals("EXIT")) {
                        System.out.println("Exiting Program...");
                        System.exit(0);
                        return;
                    }
                    intInput = Integer.parseInt(input);
                    if (empMap.containsKey(intInput)) {
                        HourlyEmployee e = (HourlyEmployee) empMap.get(intInput);
                        System.out.println("New hourly rate: ");
                        e.setRate(Double.parseDouble(scanner.nextLine()));
                        System.out.println("New hours worked: ");
                        e.setHW(Integer.parseInt(scanner.nextLine()));
                        System.out.println("Work info updated.");
                    } else {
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
        while (true) {
            System.out.println();
            System.out.println("||==================================||");
            System.out.println("||         DEPARTMENT  MENU         ||");
            System.out.println("||==================================||");
            System.out.println("||  1.  Add Department              ||");
            System.out.println("||  2.  View Departments            ||");
            System.out.println("||  3.  View Department Details     ||");
            System.out.println("||  4.  Set Budget                  ||");
            System.out.println("||  5.  Generate Employee Report    ||");
            System.out.println("||  6.  Generate Department Report  ||");
            System.out.println("||  7.  Approve Employee Request    ||");
            System.out.println("||  8.  Reject Employee Request     ||");
            System.out.println("||  9.  Return to Previous Menu     ||");
            System.out.println("||==================================||");
            System.out.println("||  Enter 1-9   or   EXIT           ||");
            System.out.println("||==================================||");
            String input = scanner.nextLine();

            if (input.equals("EXIT")) {
                System.out.println("Exiting Program...");
                System.exit(0);
                return;
            }
            switch (input) {
                case "1":
                    System.out.println("Input parameters for department: ");
                    System.out.println("Input department name: ");
                    String dn = scanner.nextLine();
                    System.out.println("Input department ID: ");
                    int dID = Integer.parseInt(scanner.nextLine());
                    System.out.println("Input starting budget: ");
                    double b = scanner.nextDouble();
                    HashMap<Integer, Employee> initialEmp = new HashMap<Integer, Employee>();
                    Department newDept = new Department(dID, dn, initialEmp, b);
                    deptList.put(dID, newDept);
                    System.out.println("Department added.");
                    break;
                case "2":
                    if (deptList.isEmpty()) {
                        System.out.println("No Departments");
                        break;
                    }
                    for (Integer ID : deptList.keySet()) {
                        System.out.println(ID + ": " + deptList.get(ID).getDepartmentName());
                    }
                    break;
                case "3":
                    System.out.println("Enter Department ID: ");
                    input = scanner.nextLine();
                    if (input.equals("EXIT")) {
                        System.out.println("Exiting Program...");
                        System.exit(0);
                        return;
                    }
                    Integer intInput = Integer.parseInt(input);
                    if (deptList.containsKey(intInput)) {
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
                    if (input.equals("EXIT")) {
                        System.out.println("Exiting Program...");
                        System.exit(0);
                        return;
                    }
                    intInput = Integer.parseInt(input);
                    if (deptList.containsKey(intInput)) {
                        Department d = deptList.get(intInput);
                        System.out.println("New budget: ");
                        d.setBudget(Double.parseDouble(scanner.nextLine()));
                        System.out.println("Department budget updated.");
                    } else {
                        System.out.println("Department not found.");
                    }
                    break;
                    case "5":
                    System.out.println("Enter Department ID: ");
                    intInput = Integer.parseInt(scanner.nextLine());
                    if (deptList.containsKey(intInput)) {
                        Department d = deptList.get(intInput);
                        System.out.println("Enter Employee ID: ");
                        int empID = Integer.parseInt(scanner.nextLine());
                        if (d.getEmployees().containsKey(empID)) {
                            Employee e = d.getEmployees().get(empID);
                            System.out.println(d.generateEmployeeReport(e));
                        } else {
                            System.out.println("Employee not found in this department.");
                        }
                    } else {
                        System.out.println("Department not found.");
                    }
                    break;
    
                case "6": 
                    System.out.println("Enter Department ID: ");
                    intInput = Integer.parseInt(scanner.nextLine());
                    if (deptList.containsKey(intInput)) {
                        Department d = deptList.get(intInput);
                        System.out.println(d.generateDepartmentReport(d));
                    } else {
                        System.out.println("Department not found.");
                    }
                    break;
    
                case "7":
                    System.out.println("Enter Department ID: ");
                    intInput = Integer.parseInt(scanner.nextLine());
                    if (deptList.containsKey(intInput)) {
                        Department d = deptList.get(intInput);
                        System.out.println("Enter Employee ID: ");
                        int empID = Integer.parseInt(scanner.nextLine());
                        System.out.println("Enter request type: ");
                        String reqType = scanner.nextLine();
                        if (d.getEmployees().containsKey(empID)) {
                            Employee e = d.getEmployees().get(empID);
                            boolean approved = d.approveRequest(e, reqType);
                            System.out.println("Request approved: " + approved);
                        } else {
                            System.out.println("Employee not found in this department.");
                        }
                    } else {
                        System.out.println("Department not found.");
                    }
                    break;
    
                case "8": // Reject Request
                    System.out.println("Enter Department ID: ");
                    intInput = Integer.parseInt(scanner.nextLine());
                    if (deptList.containsKey(intInput)) {
                        Department d = deptList.get(intInput);
                        System.out.println("Enter Employee ID: ");
                        int empID = Integer.parseInt(scanner.nextLine());
                        System.out.println("Enter request type: ");
                        String reqType = scanner.nextLine();
                        if (d.getEmployees().containsKey(empID)) {
                            Employee e = d.getEmployees().get(empID);
                            boolean rejected = d.rejectRequest(e, reqType);
                            System.out.println("Request rejected: " + rejected);
                        } else {
                            System.out.println("Employee not found in this department.");
                        }
                    } else {
                        System.out.println("Department not found.");
                    }
                    break;    
                case "9":
                    System.out.println("Returning to previous menu.");
                    return;
                default:
                    System.out.println("Invalid response");
            }
        }
    }

    public static void recruitmentMenu(Scanner scanner) throws Exception {
        while (true) {
            System.out.println();
            System.out.println("||==================================||");
            System.out.println("||        RECRUITMENT  MENU         ||");
            System.out.println("||==================================||");
            System.out.println("||  1.  Hire Employee               ||");
            System.out.println("||  2.  Fire Employee               ||");
            System.out.println("||  3.  Transfer Employee           ||");
            System.out.println("||  4.  Internal Hire               ||");
            System.out.println("||  5.  Referral                    ||");
            System.out.println("||  6.  Generate Employee Report    ||");
            System.out.println("||  7.  Generate Department Report  ||");
            System.out.println("||  8.  Calculate Employee Budget   ||");
            System.out.println("||  9.  Return to Previous Menu     ||");
            System.out.println("||==================================||");
            System.out.println("||  Enter 1-9   or   EXIT           ||");
            System.out.println("||==================================||");
            String input = scanner.nextLine();

            if (input.equals("EXIT")) {
                System.out.println("Exiting Program...");
                System.exit(0);
                return;
            }

            switch (input) {
                case "1": 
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
                    if (!deptList.containsKey(deptID)) {
                        System.out.println("Department not found.");
                        break;
                    }

                    HourlyEmployee newEmp = new HourlyEmployee(fn, ln, ei, deptID, hr, hw, email, phone);
                    empMap.put(ei, newEmp);
                    recruitment.hireEmployee(newEmp, deptList.get(deptID));
                    System.out.println("Employee: " + newEmp.getFullName() + ", has been hired.");

                    break;


                case "2": 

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


                case "3":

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


                case "4":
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


                case "5": 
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

                    case "6": 
                    if (empMap.isEmpty()) {
                        System.out.println("No employees found.");
                        break;
                    }
                    System.out.println("Select employee ID for report:");
                    for (Integer ID : empMap.keySet()) {
                        System.out.println(ID + ": " + empMap.get(ID).getFullName());
                    }
                    int empID = Integer.parseInt(scanner.nextLine());
                    if (!empMap.containsKey(empID)) {
                        System.out.println("Employee not found.");
                        break;
                    }
                    Employee e = empMap.get(empID);
                    System.out.println(recruitment.generateEmployeeReport(e));
                    break;
    
                case "7":
                    if (deptList.isEmpty()) {
                        System.out.println("No departments found.");
                        break;
                    }
                    System.out.println("Select department ID for report:");
                    for (Integer ID : deptList.keySet()) {
                        System.out.println(ID + ": " + deptList.get(ID).getDepartmentName());
                    }
                    deptID = Integer.parseInt(scanner.nextLine());
                    if (!deptList.containsKey(deptID)) {
                        System.out.println("Department not found.");
                        break;
                    }
                    Department d = deptList.get(deptID);
                    System.out.println(recruitment.generateDepartmentReport(d));
                    break;
    
                case "8": 
                    if (empMap.isEmpty()) {
                        System.out.println("No employees found.");
                        break;
                    }
                    System.out.println("Select employee ID for budget impact:");
                    for (Integer ID : empMap.keySet()) {
                        System.out.println(ID + ": " + empMap.get(ID).getFullName());
                    }
                    int budgetEmpID = Integer.parseInt(scanner.nextLine());
                    if (!empMap.containsKey(budgetEmpID)) {
                        System.out.println("Employee not found.");
                        break;
                    }
                    Employee budgetEmp = empMap.get(budgetEmpID);
                    double impact = recruitment.calculateBudgetImpact(budgetEmp);
                    System.out.println("Budget Impact for " + budgetEmp.getFullName() + ": $" + impact);
                    break;    

                case "9": 
                    System.out.println("Returning to previous menu.");
                    return;

                default:
                    System.out.println("Invalid response.");

            }
        }
    }

    public static void payrollMenu(Scanner scanner) throws Exception {
        while(true) {
            System.out.println();
            System.out.println("||==================================||");
            System.out.println("||          PAYROLL  MENU           ||");
            System.out.println("||==================================||");
            System.out.println("||  1.  View Wage Status            ||");
            System.out.println("||  2.  View Pay Frequency          ||");
            System.out.println("||  3.  Request Pay Stub            ||");
            System.out.println("||  4.  Request Payroll Report      ||");
            System.out.println("||  5.  View Projected Hours        ||");
            System.out.println("||  6.  Apply Bonus Pay             ||");
            System.out.println("||  7.  Generate Employee Report    ||");
            System.out.println("||  8.  Generate Department Report  ||");
            System.out.println("||  9.  Calculate Employee Budget   ||");
            System.out.println("||  10. Can Assign Shift?           ||");
            System.out.println("||  11. Reset Employee Schedule     ||");
            System.out.println("||  12. Schedule Summary            ||");
            System.out.println("||  13. Return to Previous Menu     ||");
            System.out.println("||==================================||");
            System.out.println("||  Enter 1-13   or   EXIT          ||");
            System.out.println("||==================================||");
            String input = scanner.nextLine();
 
            if(input.equals("EXIT")){
                System.out.println("Exiting Program...");
                System.exit(0);
                return;
            }

            Integer intInput;
            Employee e;
            Department d;
 
            switch(input){

                case "1": 
                    System.out.print("Enter Employee ID: ");
                    input = scanner.nextLine();
                    if(input.equals("EXIT")){
                        System.out.println("Exiting Program...");
                        System.exit(0);
                        return;
                    }

                    intInput = Integer.parseInt(input);
                    if(empMap.containsKey(intInput)){
                        payroll.wageStatus(empMap.get(intInput));
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
 
                case "2": 
                    System.out.print("Enter Employee ID: ");
                    input = scanner.nextLine();
                    if(input.equals("EXIT")){
                        System.out.println("Exiting Program...");
                        System.exit(0);
                        return;
                    }

                    intInput = Integer.parseInt(input);
                    if(empMap.containsKey(intInput)){
                        System.out.print("Enter pay frequency (e.g. Weekly, Bi-Weekly, Monthly): ");
                        String frequency = scanner.nextLine();
                        payroll.payFrequency(empMap.get(intInput), frequency);
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
 
                case "3": 
                    System.out.print("Enter Employee ID: ");
                    input = scanner.nextLine();
                    if(input.equals("EXIT")){
                        System.out.println("Exiting Program...");
                        System.exit(0);
                        return;
                    }

                    intInput = Integer.parseInt(input);
                    if(empMap.containsKey(intInput)){
                        payroll.requestPayStub(empMap.get(intInput));
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
 
                case "4": 
                    System.out.print("Enter Department ID: ");
                    input = scanner.nextLine();
                    if(input.equals("EXIT")){
                        System.out.println("Exiting Program...");
                        System.exit(0);
                        return;
                    }

                    intInput = Integer.parseInt(input);

                    if(deptList.containsKey(intInput)){
                        payroll.requestPayrollReport(deptList.get(intInput));
                    } else {
                        System.out.println("Department not found.");
                    }
                    break;
 
                case "5": 
                    System.out.print("Enter Employee ID: ");
                    input = scanner.nextLine();
                    if(input.equals("EXIT")){
                        System.out.println("Exiting Program...");
                        System.exit(0);
                        return;
                    }

                    intInput = Integer.parseInt(input);
                    if(empMap.containsKey(intInput)){
                        System.out.print("Enter projected hours: ");
                        double projectedHours = Double.parseDouble(scanner.nextLine());
                        payroll.projectedHours(empMap.get(intInput), projectedHours);
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
 
                case "6":
                    System.out.print("Enter Employee ID: ");
                    input = scanner.nextLine();
                    if(input.equals("EXIT")){
                        System.out.println("Exiting Program...");
                        System.exit(0);
                        return;
                    }

                    intInput = Integer.parseInt(input);

                    if(empMap.containsKey(intInput)){
                        System.out.print("Enter bonus amount: $");
                        double bonusAmount = Double.parseDouble(scanner.nextLine());
                        System.out.print("Enter bonus type (e.g. referral, performance, holiday): ");
                        String bonusType = scanner.nextLine();
                        payroll.bonusPay(empMap.get(intInput), bonusAmount, bonusType);
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                    case "7":
                    System.out.print("Enter Employee ID: ");
                    intInput = Integer.parseInt(scanner.nextLine());
                    if(empMap.containsKey(intInput)){
                        e = empMap.get(intInput);
                        System.out.println(payroll.generateEmployeeReport(e));
                    } else System.out.println("Employee not found.");
                    break;
    
                case "8":
                    System.out.print("Enter Department ID: ");
                    intInput = Integer.parseInt(scanner.nextLine());
                    if(deptList.containsKey(intInput)){
                        d = deptList.get(intInput);
                        System.out.println(payroll.generateDepartmentReport(d));
                    } else System.out.println("Department not found.");
                    break;
    
                case "9": 
                    System.out.print("Enter Employee ID: ");
                    intInput = Integer.parseInt(scanner.nextLine());
                    if(empMap.containsKey(intInput)){
                        e = empMap.get(intInput);
                        double impact = payroll.calculateBudgetImpact(e);
                        System.out.println("Budget Impact for " + e.getFullName() + ": $" + impact);
                    } else System.out.println("Employee not found.");
                    break;
    
                case "10": 
                    System.out.print("Enter Employee ID: ");
                    intInput = Integer.parseInt(scanner.nextLine());
                    if(empMap.containsKey(intInput)){
                        e = empMap.get(intInput);
                        System.out.print("Enter shift slot (e.g. Mon 9-5): ");
                        String slot = scanner.nextLine();
                        boolean canAssign = payroll.canAssignShift(e, slot);
                        System.out.println("Can assign shift: " + canAssign);
                    } else System.out.println("Employee not found.");
                    break;
    
                case "11":
                    System.out.print("Enter Employee ID: ");
                    intInput = Integer.parseInt(scanner.nextLine());
                    if(empMap.containsKey(intInput)){
                        e = empMap.get(intInput);
                        payroll.resetSchedule(e);
                        System.out.println("Schedule reset for " + e.getFullName());
                    } else System.out.println("Employee not found.");
                    break;
    
                case "12": 
                    System.out.print("Enter Employee ID: ");
                    intInput = Integer.parseInt(scanner.nextLine());
                    if(empMap.containsKey(intInput)){
                        e = empMap.get(intInput);
                        System.out.println(payroll.scheduleSummary(e));
                    } else System.out.println("Employee not found.");
                    break;    

                case "13": 
                    System.out.println("Returning to previous menu...");
                    return;
 
                default:
                    System.out.println("Invalid response. Please enter 1-7 or EXIT.");
            }
        }
    }

    public static void benefitsMenu(Scanner scanner) throws Exception {
        while (true) {
            System.out.println();
            System.out.println("||==================================||");
            System.out.println("||           BENEFITS MENU          ||");
            System.out.println("||==================================||");
            System.out.println("||  1. View Current Benefits        ||");
            System.out.println("||  2. View Benefit Status          ||");
            System.out.println("||  3. Cancel Enrollment            ||");
            System.out.println("||  4. Generate Employee Report     ||");
            System.out.println("||  5. Generate Department Report   ||");
            System.out.println("||  6. Calculate Budget Impact      ||");
            System.out.println("||  7. Approve Request              ||");
            System.out.println("||  8. Reject Request               ||");
            System.out.println("||  9. View Pending Requests        ||");
            System.out.println("|| 10. Return to previous menu      ||");
            System.out.println("||==================================||");
            System.out.println("||  Enter 1-10   or   EXIT          ||");
            System.out.println("||==================================||");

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
                    System.out.println("Enter Employee ID: ");
                    int empIDReport = Integer.parseInt(scanner.nextLine());
                    if (benefitsMap.containsKey(empIDReport)) {
                        Benefits b = benefitsMap.get(empIDReport);
                        System.out.println(b.generateEmployeeReport(b.employee));
                    } else {
                        System.out.println("No benefits at this time.");
                    }
                    break;
    
                case "5": 
                    System.out.println("Enter Department ID: ");
                    int deptID = Integer.parseInt(scanner.nextLine());
                    if (deptList.containsKey(deptID)) {
                        Department d = deptList.get(deptID);
                        Benefits anyBenefit = benefitsMap.values().stream().findFirst().orElse(null);
                        if (anyBenefit != null) {
                            System.out.println(anyBenefit.generateDepartmentReport(d));
                        } else {
                            System.out.println("No benefits data available.");
                        }
                    } else {
                        System.out.println("Department not found.");
                    }
                    break;
    
                case "6": 
                    System.out.println("Enter Employee ID: ");
                    int empIDBudget = Integer.parseInt(scanner.nextLine());
                    if (benefitsMap.containsKey(empIDBudget)) {
                        Benefits b = benefitsMap.get(empIDBudget);
                        System.out.println("Estimated Budget Impact: $" + b.calculateBudgetImpact(b.employee));
                    } else {
                        System.out.println("No benefits at this time.");
                    }
                    break;
    
                case "7": 
                    System.out.println("Enter Employee ID: ");
                    int empIDApprove = Integer.parseInt(scanner.nextLine());
                    if (benefitsMap.containsKey(empIDApprove)) {
                        Benefits b = benefitsMap.get(empIDApprove);
                        System.out.println("Enter Request Type: ");
                        String reqType = scanner.nextLine();
                        System.out.println("Request Approved? " + b.approveRequest(b.employee, reqType));
                    } else {
                        System.out.println("No benefits at this time.");
                    }
                    break;
    
                case "8": 
                    System.out.println("Enter Employee ID: ");
                    int empIDReject = Integer.parseInt(scanner.nextLine());
                    if (benefitsMap.containsKey(empIDReject)) {
                        Benefits b = benefitsMap.get(empIDReject);
                        System.out.println("Enter Request Type: ");
                        String reqType = scanner.nextLine();
                        System.out.println("Request Rejected? " + b.rejectRequest(b.employee, reqType));
                    } else {
                        System.out.println("No benefits at this time.");
                    }
                    break;
    
                case "9":
                    System.out.println("Enter Employee ID: ");
                    int empIDPending = Integer.parseInt(scanner.nextLine());
                    if (benefitsMap.containsKey(empIDPending)) {
                        Benefits b = benefitsMap.get(empIDPending);
                        System.out.println(b.pendingRequests(b.employee));
                    } else {
                        System.out.println("No benefits at this time.");
                    }
                    break;

                case "10":
                    System.out.println("Returning to previous menu");
                    return;
            }
        }
    }

    public static void leaveRequestMenu(Scanner scanner) throws Exception {
        while (true) {
            
            System.out.println();
            System.out.println("||==================================||");
            System.out.println("||        LEAVE REQUEST MENU        ||");
            System.out.println("||==================================||");
            System.out.println("||  1. Submit Leave Request         ||");
            System.out.println("||  2. Check Approval Status        ||");
            System.out.println("||  3. View Request Status          ||");
            System.out.println("||  4. Approve Leave                ||");
            System.out.println("||  5. Reject Leave                 ||");
            System.out.println("||  6. View Reason for Leave        ||");
            System.out.println("||  7. View Hours Left of PTO       ||");
            System.out.println("||  8. View Number of Days of Leave ||");
            System.out.println("||  9. Generate Employee Report     ||");
            System.out.println("|| 10. Generate Department Report   ||");
            System.out.println("|| 11. Calculate Budget Impact      ||");
            System.out.println("|| 12. Approve Request (Interface)  ||");
            System.out.println("|| 13. Reject Request (Interface)   ||");
            System.out.println("|| 14. View Pending Requests        ||");
            System.out.println("|| 15. Return to Previous Menu      ||");
            System.out.println("||==================================||");
            System.out.println("||  Enter 1-15   or   EXIT          ||");
            System.out.println("||==================================||");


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

                    if (leaveRequestMap.containsKey(employeeID1)) {
                        LeaveRequest leaveR = leaveRequestMap.get(employeeID1);
                        System.out.println("Leave Request: " + leaveR.requestLeave());
                    } else {
                        System.out.println("Leave request not found.");
                    }
                    break;

                case "2":
                    System.out.println("Enter Employee ID: ");
                    int employeeID2 = Integer.parseInt(scanner.nextLine());

                    if (leaveRequestMap.containsKey(employeeID2)) {
                        LeaveRequest leaveR = leaveRequestMap.get(employeeID2);
                        System.out.println("Approval status: " + leaveR.isLeaveApproved());
                    } else {
                        System.out.println("Leave request not found.");
                    }
                    break;

                case "3":
                    System.out.println("Enter Employee ID: ");
                    int employeeID3 = Integer.parseInt(scanner.nextLine());

                    if (leaveRequestMap.containsKey(employeeID3)) {
                        LeaveRequest leaveR = leaveRequestMap.get(employeeID3);
                        System.out.println("Request Status: " + leaveR.requestStatus());
                    } else {
                        System.out.println("Leave request not found.");
                    }
                    break;

                case "4":
                    System.out.println("Enter Employee ID: ");
                    int employeeID4 = Integer.parseInt(scanner.nextLine());

                    if (leaveRequestMap.containsKey(employeeID4)) {
                        LeaveRequest leaveR = leaveRequestMap.get(employeeID4);
                        leaveR.approveLeave();
                        System.out.println("Leave Approved.");
                    } else {
                        System.out.println("Leave request not found.");
                    }
                    break;

                case "5":
                    System.out.println("Enter Employee ID: ");
                    int employeeID5 = Integer.parseInt(scanner.nextLine());

                    if (leaveRequestMap.containsKey(employeeID5)) {
                        LeaveRequest leaveR = leaveRequestMap.get(employeeID5);
                        leaveR.rejectLeave();
                        System.out.println("Leave Rejected.");
                    } else {
                        System.out.println("Leave request not found.");
                    }
                    break;

                case "6":
                    System.out.println("Enter Employee ID: ");
                    int employeeID6 = Integer.parseInt(scanner.nextLine());

                    if (leaveRequestMap.containsKey(employeeID6)) {
                        LeaveRequest leaveR = leaveRequestMap.get(employeeID6);
                        System.out.println("Enter Reason: ");
                        String reason = scanner.nextLine();
                        System.out.println("Reason: " + leaveR.leaveReason(reason));
                    } else {
                        System.out.println("Leave request not found.");
                    }
                    break;

                case "7":
                    System.out.println("Enter Employee ID: ");
                    int employeeID7 = Integer.parseInt(scanner.nextLine());

                    if (leaveRequestMap.containsKey(employeeID7)) {
                        LeaveRequest leaveR = leaveRequestMap.get(employeeID7);
                        System.out.println("Hours Left PTO: " + leaveR.getHoursLeftPTO());
                    } else {
                        System.out.println("Leave request not found.");
                    }
                    break;

                case "8":
                    System.out.println("Enter Employee ID: ");
                    int employeeID8 = Integer.parseInt(scanner.nextLine());

                    if (leaveRequestMap.containsKey(employeeID8)) {
                        LeaveRequest leaveR = leaveRequestMap.get(employeeID8);
                        System.out.println("Number of Leave Days: " + leaveR.getNumDaysLeave());
                    } else {
                        System.out.println("Leave request not found.");
                    }
                    break;
                    case "9": 
                    System.out.println("Enter Employee ID: ");
                    int empIDReport = Integer.parseInt(scanner.nextLine());
                    if (leaveRequestMap.containsKey(empIDReport)) {
                        LeaveRequest leaveR = leaveRequestMap.get(empIDReport);
                        System.out.println(leaveR.generateEmployeeReport(leaveR.employee));
                    } else {
                        System.out.println("Leave request not found.");
                    }
                    break;
    
                case "10": 
                    System.out.println("Enter Department ID: ");
                    int deptID = Integer.parseInt(scanner.nextLine());
                    if (deptList.containsKey(deptID)) {
                        Department d = deptList.get(deptID);
                        LeaveRequest anyLeave = leaveRequestMap.values().stream().findFirst().orElse(null);
                        if (anyLeave != null) {
                            System.out.println(anyLeave.generateDepartmentReport(d));
                        } else {
                            System.out.println("No leave data available.");
                        }
                    } else {
                        System.out.println("Department not found.");
                    }
                    break;
    
                case "11": 
                    System.out.println("Enter Employee ID: ");
                    int empIDBudget = Integer.parseInt(scanner.nextLine());
                    if (leaveRequestMap.containsKey(empIDBudget)) {
                        LeaveRequest leaveR = leaveRequestMap.get(empIDBudget);
                        System.out.println("Estimated Budget Impact: $" + leaveR.calculateBudgetImpact(leaveR.employee));
                    } else {
                        System.out.println("Leave request not found.");
                    }
                    break;
    
                case "12": 
                    System.out.println("Enter Employee ID: ");
                    int empIDApprove = Integer.parseInt(scanner.nextLine());
                    if (leaveRequestMap.containsKey(empIDApprove)) {
                        LeaveRequest leaveR = leaveRequestMap.get(empIDApprove);
                        System.out.println("Enter Request Type: ");
                        String reqType = scanner.nextLine();
                        System.out.println("Request Approved? " + leaveR.approveRequest(leaveR.employee, reqType));
                    } else {
                        System.out.println("Leave request not found.");
                    }
                    break;
    
                case "13": 
                    System.out.println("Enter Employee ID: ");
                    int empIDReject = Integer.parseInt(scanner.nextLine());
                    if (leaveRequestMap.containsKey(empIDReject)) {
                        LeaveRequest leaveR = leaveRequestMap.get(empIDReject);
                        System.out.println("Enter Request Type: ");
                        String reqType = scanner.nextLine();
                        System.out.println("Request Rejected? " + leaveR.rejectRequest(leaveR.employee, reqType));
                    } else {
                        System.out.println("Leave request not found.");
                    }
                    break;
    
                case "14": 
                    System.out.println("Enter Employee ID: ");
                    int empIDPending = Integer.parseInt(scanner.nextLine());
                    if (leaveRequestMap.containsKey(empIDPending)) {
                        LeaveRequest leaveR = leaveRequestMap.get(empIDPending);
                        System.out.println(leaveR.pendingRequests(leaveR.employee));
                    } else {
                        System.out.println("Leave request not found.");
                    }
                    break;
                case "15":
                    System.out.println("Returning to previous menu.");
                    return;

            }
        }
    }

    public static void schedulingMenu(Scanner scanner) throws Exception {
        while(true) {
            System.out.println();
            System.out.println("||==================================||");
            System.out.println("||          SCHEDULE  MENU          ||");
            System.out.println("||==================================||");
            System.out.println("||  1. View Employee Schedule       ||");
            System.out.println("||  2. View Total Hours             ||");
            System.out.println("||  3. Swap Schedules               ||");
            System.out.println("||  4. Check if Can Assign Shift    ||");
            System.out.println("||  5. Reset Schedule               ||");
            System.out.println("||  6. Schedule Summary             ||");
            System.out.println("||  7. Set Employee Schedule        ||");
            System.out.println("||  8. Return to Previous Menu      ||");
            System.out.println("||==================================||");
            System.out.println("||  Enter 1-8   or   EXIT           ||");
            System.out.println("||==================================||");
            String input = scanner.nextLine();


            if(input.equals("EXIT")){
                System.out.println("Exiting Program...");
                System.exit(0);
                return;
            }
 
            switch(input){
                case "1": 
                    System.out.print("Enter Employee ID: ");
                    input = scanner.nextLine();

                    Integer intInput = Integer.parseInt(input);
                    if(empMap.containsKey(intInput)){
                        Employee e = empMap.get(intInput);
                        System.out.println("======== Schedule for " + e.getFullName() + " ========");
                        System.out.println(e.getSchedule().currentSchedule());
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
 
                case "2": 
                    System.out.print("Enter Employee ID: ");
                    input = scanner.nextLine();

                    intInput = Integer.parseInt(input);
                    if(empMap.containsKey(intInput)){
                        Employee e = empMap.get(intInput);
                        System.out.println("======== Total Hours for " + e.getFullName() + " ========");
                        System.out.println("Total scheduled hours: " + e.getSchedule().getTotalHours());
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
 
                case "3":
                    System.out.print("Enter Employee ID to swap FROM: ");
                    input = scanner.nextLine();

                    intInput = Integer.parseInt(input);
                    if(!empMap.containsKey(intInput)){
                        System.out.println("Employee not found.");
                        break;
                    }
                    Employee swapFrom = empMap.get(intInput);
 
                    System.out.print("Enter Employee ID to swap WITH: ");
                    input = scanner.nextLine();

                    Integer intInput2 = Integer.parseInt(input);
                    if(!empMap.containsKey(intInput2)){
                        System.out.println("Employee not found.");
                        break;
                    }
                    Employee swapWith = empMap.get(intInput2);
 
                    System.out.println(swapFrom.getSchedule().swapSchedule(swapFrom, swapWith));
                    break;
 
                    case "4": 
                    System.out.print("Enter Employee ID: ");
                    input = scanner.nextLine();
                    intInput = Integer.parseInt(input);
                    if(empMap.containsKey(intInput)){
                        Employee e = empMap.get(intInput);
                        System.out.print("Enter shift slot (e.g., YYYY-MM-DD): ");
                        String slot = scanner.nextLine();
                        System.out.println("Can assign shift? " + e.getSchedule().canAssignShift(e, slot));
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
    
                case "5":
                    System.out.print("Enter Employee ID: ");
                    input = scanner.nextLine();
                    intInput = Integer.parseInt(input);
                    if(empMap.containsKey(intInput)){
                        Employee e = empMap.get(intInput);
                        e.getSchedule().resetSchedule(e);
                        System.out.println("Schedule reset for " + e.getFullName());
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
    
                case "6":
                    System.out.print("Enter Employee ID: ");
                    input = scanner.nextLine();
                    intInput = Integer.parseInt(input);
                    if(empMap.containsKey(intInput)){
                        Employee e = empMap.get(intInput);
                        System.out.println(e.getSchedule().scheduleSummary(e));
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;    

                    case "7":
                        System.out.print("Enter Employee ID: ");
                        input = scanner.nextLine();

                        intInput = Integer.parseInt(input);
                        if (empMap.containsKey(intInput)) {
                            Employee e = empMap.get(intInput);

                            System.out.print("Enter shift date (YYYY-MM-DD): ");
                            String shiftDate = scanner.nextLine();

                            System.out.print("Enter hours for this shift: ");
                            String hoursInput = scanner.nextLine();

                            int shiftHours = Integer.parseInt(hoursInput);
                            e.getSchedule().addShift(shiftDate, shiftHours);
                            System.out.println("Shift added for " + e.getFullName() + ": " + shiftDate + " (" + shiftHours + " hrs)");
                        } else {
                            System.out.println("Employee not found.");
                        }
                        break;

                case "8":
                    System.out.println("Returning to previous menu...");
                    return;
 
                default:
                    System.out.println("Invalid response. Please enter 1-8 or EXIT.");
            }
        }
    }
}
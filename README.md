# EmployeePortal-CS151-Spring-26
An Employee Portal used by HR and workers in business enterprises.


## Overview

The EmployeePortal program is a console Employee Management System designed for human resources staff and employees to access and manage employment related information. It provides a centralized interface where users can perform tasks such as adding and managing employee records, organizing departments, handling recruitment processes, and viewing payroll details. In addition, it allows users to manage benefits, submit and track leave requests, and review work schedules. The menu and sub-menu structure makes it easy to navigate, enabling all users to maintain thier own data and statuses efficiently while giving also a simple way to view and manage their own work-related information and resources.


**Classes included:**
- `Main`: Main method that runs and navigates the menu and scanners for user input
- `Employee`: Stores employee information like name, ID, job details, and more
- `Department`: Groups employee information by department
- `Schedule`: Handles employee schedules
- `Payroll`: Tracks and processes employee pay
- `LeaveRequest`: Manages time-off requests
- `Benefits`: Stores and displays employee benefits
- `Recruitment`: Keeps track of new hires and open positions


---
## Design

### Navigation

- Every menu runs inside a `while(true)` loop and takes you to a sub-menu through different switch cases. It will keep you in the current menu until you select return at the bottom or type `EXIT`.
- Typing `EXIT` during menus will terminate the program.
- Each sub-menu is its own static method that takes the shared scanner.

### Lookup Pattern

All menus follow the same pattern for finding employees and departments:

1. Print all entries in the relevant map (ID + name)
2. Prompt the user to enter an ID
3. Use `containsKey()` to validate the input
4. Retrieve the object with `map.get(id)`
5. Call the appropriate method on the retrieved object


## Installation Instructions
### Prerequisites:
- Java JDK
- VS Code

### 1. Cloning the Repository
Open a terminal and run:
```
git clone https://github.com/your-org/EmployeePortal-CS151-Spring-26.git
cd EmployeePortal-CS151-Spring-26
```

### 2. Running the Program

From the root of the project, compile and run using the command line:

1. Compile all Java files.
2. Run the program, specifically run Main.java.
3. The main menu will appear in the terminal.




## Usage

This program is an Employee Portal used through your terminal. You interact with it by typing the numbers that select options from the different menus and sub-menus.

### Starting the Program
- Run the `Main` class.
- The main menu will appear with options numbered 1 through 7.
- Type a number and press Enter to choose an option.



#### Main Menu

1. Employee  
2. Department  
3. Recruitment  
4. Payroll  
5. Benefits  
6. Leave Request  
7. Schedule  


#### Employee Menu
1. Add a new employee  
2. List all employees  
3. View employee details by ID  
4. Update contact information  
5. Update work information (rate and hours)  
6. Return to previous menu
   

#### Department Menu
1. Add a department  
2. View all departments  
3. View department details  
4. Set department budget
5. Generate Employee Report
6. Generate Department Report
7. Approve Employee Request
8. Reject Employee Request  
9. Return to previous menu  


#### Recruitment Menu
1. Hire an employee  
2. Fire an employee  
3. Transfer an employee  
4. Internal hire  
5. Refer a candidate
6. Generate Employee Report
7. Generate Department Report
8. Calculate Employee Budget
9. Return to previous menu  


#### Payroll Menu
1. View wage status  
2. Set or view pay frequency  
3. Request pay stub  
4. Generate payroll report  
5. View projected hours  
6. Apply bonus pay
7. Generate Employee Report
8. Generate Department Report
9. Calculate Employee Budget
10. Can Assign Shift?
11. Reset Employee Schedule
12. Schedule Summary 
13. Return to previous menu  


#### Benefits Menu
1. View current benefits  
2. View benefit status  
3. Cancel enrollment
4. Generate Employee Report
5. Genereate Department Report
6. Calculate Budget Impact
7. Approve Request
8. Reject Request
9. View Pending Requests
10. Return to previous menu


#### Leave Request Menu
1. Submit leave request  
2. Check approval status  
3. View request status  
4. Approve leave  
5. Reject leave  
6. View leave reason  
7. View PTO hours  
8. View number of leave days
9. Generate Employee Report
10. Generate Department Report
11. Calculate Budget Impact
12. Approve Request (Interface)
13. Reject Request (Interface)
14. View Pending Requests
15. Return to previous menu  

#### Schedule Menu
1. View employee schedule  
2. View total hours  
3. Swap schedules
4. Check if can Assign Shift
5. Reset Schedule
6. Schedule Summary
7. Return to previous menu 



## Contributions
- Addison Schleigh: Employee, Department and HourlyEmployee
  - Interface design and @Overrides
- Shannon Lo: Recruitment, Schedule, and Payroll
  - UML Diagram
  - Creating existing employee information
- Ysbrandt Seghers: LeaveRequest and Benefits
  - Managing Presentation Recording

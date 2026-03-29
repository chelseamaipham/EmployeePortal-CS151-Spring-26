package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import EmployeeManagement.Employee;
import EmployeeManagement.HourlyEmployee;
import EmployeeManagement.Department;
import EmployeeManagement.Recruitment;

import java.util.HashMap;

public class test_Recruitment {

    Recruitment recruitment;
    HourlyEmployee emp1;
    HourlyEmployee emp2;
    Department deptA;
    Department deptB;

    @BeforeEach
    public void setUp() throws Exception {
        Department.resetCount();

        recruitment = new Recruitment();

        emp1 = new HourlyEmployee("John", "Doe", 1001, 1, 20.0, 40, "john@email.com", "(111)111-1111");
        emp2 = new HourlyEmployee("Jane", "Smith", 1002, 2, 25.0, 40, "jane@email.com", "(222)222-2222");

        HashMap<Integer, Employee> headCountA = new HashMap<>();
        headCountA.put(emp1.getEmployeeID(), emp1);
        deptA = new Department(1, "Engineering", headCountA, 50000);

        HashMap<Integer, Employee> headCountB = new HashMap<>();
        deptB = new Department(2, "Marketing", headCountB, 60000);
    }


    // hireEmployee tests

    @Test
    public void testHire_employeeShowsUpInDepartment() {
        recruitment.hireEmployee(emp2, deptB);
        assertTrue(deptB.headCount.containsValue(emp2));
    }

    @Test
    public void testHire_departmentSizeIncreasesBy1() {
        int before = deptB.getNumInDept();
        recruitment.hireEmployee(emp2, deptB);
        assertEquals(before + 1, deptB.getNumInDept());
    }

    @Test
    public void testHire_nullEmployee_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            recruitment.hireEmployee(null, deptA);
        });
    }
    

    // fireEmployee tests

    @Test
    public void testFire_employeeNoLongerInDepartment() {
        recruitment.fireEmployee(emp1, deptA);
        assertFalse(deptA.headCount.containsValue(emp1));
    }

    @Test
    public void testFire_departmentSizeDecreasesBy1() {
        int before = deptA.getNumInDept();
        recruitment.fireEmployee(emp1, deptA);
        assertEquals(before - 1, deptA.getNumInDept());
    }

    @Test
    public void testFire_nullEmployee_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            recruitment.fireEmployee(null, deptA);
        });
    }

    @Test
    public void testFire_nullDepartment_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            recruitment.fireEmployee(emp1, null);
        });
    }


    // transferEmployee tests

    @Test
    public void testTransfer_employeeLeavesOldDepartment() {
        recruitment.transferEmployee(emp1, deptA, deptB);
        assertFalse(deptA.headCount.containsValue(emp1));
    }

    @Test
    public void testTransfer_employeeArrivesInNewDepartment() {
        recruitment.transferEmployee(emp1, deptA, deptB);
        assertTrue(deptB.headCount.containsValue(emp1));
    }

    @Test
    public void testTransfer_oldDepartmentSizeDecreasesBy1() {
        int before = deptA.getNumInDept();
        recruitment.transferEmployee(emp1, deptA, deptB);
        assertEquals(before - 1, deptA.getNumInDept());
    }

    @Test
    public void testTransfer_newDepartmentSizeIncreasesBy1() {
        int before = deptB.getNumInDept();
        recruitment.transferEmployee(emp1, deptA, deptB);
        assertEquals(before + 1, deptB.getNumInDept());
    }

    @Test
    public void testTransfer_employeeDepartmentIDUpdatesToNewDept() {
        recruitment.transferEmployee(emp1, deptA, deptB);
        assertEquals(deptB.getDepartmentID(), emp1.getDepartmentID());
    }

    @Test
    public void testTransfer_nullEmployee_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            recruitment.transferEmployee(null, deptA, deptB);
        });
    }

    @Test
    public void testTransfer_nullFromDept_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            recruitment.transferEmployee(emp1, null, deptB);
        });
    }

    @Test
    public void testTransfer_nullToDept_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            recruitment.transferEmployee(emp1, deptA, null);
        });
    }

    
    // internalHire tests

    @Test
    public void testInternalHire_employeeLeavesOldDepartment() {
        recruitment.internalHire(emp1, deptA, deptB);
        assertFalse(deptA.headCount.containsValue(emp1));
    }

    @Test
    public void testInternalHire_employeeArrivesInNewDepartment() {
        recruitment.internalHire(emp1, deptA, deptB);
        assertTrue(deptB.headCount.containsValue(emp1));
    }

    @Test
    public void testInternalHire_employeeDepartmentIDUpdates() {
        recruitment.internalHire(emp1, deptA, deptB);
        assertEquals(deptB.getDepartmentID(), emp1.getDepartmentID());
    }

    @Test
    public void testInternalHire_nullEmployee_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            recruitment.internalHire(null, deptA, deptB);
        });
    }

    @Test
    public void testInternalHire_nullFromDept_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            recruitment.internalHire(emp1, null, deptB);
        });
    }

    @Test
    public void testInternalHire_nullToDept_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            recruitment.internalHire(emp1, deptA, null);
        });
    }
}

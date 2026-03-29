package tests;

import org.junit.Test;

import EmployeeManagement.Department;
import EmployeeManagement.Employee;
import EmployeeManagement.HourlyEmployee;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;


public class test_Department {
    @Test
    public void test_name() throws Exception{
        Department.resetCount();
        HourlyEmployee he = new HourlyEmployee(null, null, 1234, 5678, 0, 0,null,null);
        HashMap<Integer, Employee> empList = new HashMap<Integer, Employee>();
        empList.put(he.getEmployeeID(), he);
        Department dept = new Department(1234,"Accounting", empList, 80000);
        String name = dept.getDepartmentName();
        assertEquals("Accounting", name);
    }

    @Test
    public void test_addEmployee() throws Exception{
        HourlyEmployee he = new HourlyEmployee("John", "Doe", 1234, 5678, 0, 0, null, null);
        HashMap<Integer, Employee> empList = new HashMap<Integer, Employee>();
        Department dept = new Department(123, null, empList, 0);
        dept.addEmployee(he);
        assertTrue(dept.headCount.containsValue(he));
    }

    @Test
    public void test_removeEmployee() throws Exception{
        Department.resetCount();
        HourlyEmployee he = new HourlyEmployee(null, null, 1234, 5678, 0, 0,null,null);
        HashMap<Integer, Employee> empList = new HashMap<Integer, Employee>();
        empList.put(he.getEmployeeID(),he);
        Department dept = new Department(123, null, empList, 0);
        dept.removeEmployee(he.getEmployeeID());
        assertFalse(dept.headCount.containsValue(he));
    }

    @Test
    public void test_getEmpList() throws Exception {
        Department.resetCount();
        HourlyEmployee he1 = new HourlyEmployee("John", "Adams", 1234, 5678, 0, 0,null,null);
        HourlyEmployee he2 = new HourlyEmployee("George", "Washington", 2468, 1357, 0, 0,null,null);
        HashMap<Integer, Employee> empList = new HashMap<Integer, Employee>();
        empList.put(he1.getEmployeeID(),he1);
        empList.put(he2.getEmployeeID(),he2);
        Department dept = new Department(123, null, empList, 0);
        ArrayList<String> empNames = dept.getEmployeeList();
        List<String> expected = Arrays.asList("John Adams", "George Washington");
        assertEquals(expected, empNames);
    }

    @Test
    public void testObjectLimit() throws Exception{
        Department.resetCount();
        for(int i = 0; i < 100; i++){
            new Department(i, null, null, i);
        }

        assertThrows(Exception.class, () -> {
            new Department(0, null, null, 0);
        });
    }
}

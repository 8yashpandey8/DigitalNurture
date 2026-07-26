package com.example.entityrelations;
import com.example.entityrelations.entity.Department;
import com.example.entityrelations.entity.Employee;
import com.example.entityrelations.repository.DepartmentRepository;
import com.example.entityrelations.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class EntityRelationsApplicationTests {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Test
    void testEntityRelationships() {
        Department dept = new Department();
        dept.setName("IT");
        departmentRepository.save(dept);

        Employee emp1 = new Employee();
        emp1.setName("Alice");
        emp1.setDepartment(dept);
        employeeRepository.save(emp1);

        Employee emp2 = new Employee();
        emp2.setName("Bob");
        emp2.setDepartment(dept);
        employeeRepository.save(emp2);

        Department savedDept = departmentRepository.findById(dept.getId()).orElse(null);
        assertNotNull(savedDept);
        
        List<Employee> employees = employeeRepository.findAll();
        assertEquals(2, employees.size());
        assertEquals("IT", employees.get(0).getDepartment().getName());
    }
}


package com.abc.crud.EmployeesProject;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;


public class MainEmployee {
    public static void main(String[] args) {
        
        EmployeeService emservice = new EmployeeService();
        //1. addEmployee
//        Employee em = new Employee("Simu", 27, LocalDate.of(1997, 10, 10), new BigDecimal(30000), "Cumilla");
//        emservice.addEmployee(em);


        //2. getALLEmployee
//        List<Employee> employees = emservice.getAllEmployees();
//        for(Employee e : employees){
//            System.out.println(e);
//        }
        
        //3. getID
//        System.out.println(emservice.getById(2));
        
        
        
        
        // 4. update employee
//      Employee emp1 = new Employee(1L, "Meghla", 27, LocalDate.of(1997, 7, 29), BigDecimal.valueOf(24000.00), "Munshigonj");
//      emservice.updateEmployee(emp1);
      
        // 5. delete employee
    
         emservice.deleteEmployee(2);
        
        
    }
    
}

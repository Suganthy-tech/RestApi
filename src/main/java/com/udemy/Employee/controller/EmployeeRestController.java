package com.udemy.Employee.controller;

import com.udemy.Employee.entity.EmployeeEntity;
import com.udemy.Employee.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/employees")
public class EmployeeRestController {

    private final EmployeeService employeeService;

    public EmployeeRestController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/")
    public EmployeeEntity saveEmployee(@RequestBody EmployeeEntity emp){
  return  this.employeeService.saveEmployee(emp);

} @GetMapping("/")
    public List<EmployeeEntity> getAllEmployee(){
  return  this.employeeService.getAllEmployee();

}
@GetMapping("/{employeeId}")
    public EmployeeEntity findEmployee(@PathVariable UUID employeeId){
        return this.employeeService.findEmployee(employeeId);
}

@DeleteMapping("/{employeeId}")
        public ResponseEntity<EmployeeEntity> delete(@PathVariable UUID employeeId){
    EmployeeEntity e=this.employeeService.deleteEmployee(employeeId);
  return ResponseEntity.ok(e);

        }

        @PutMapping("/")
        public EmployeeEntity updateEmployee(@RequestBody EmployeeEntity emp){
            return  this.employeeService.updateEmployee(emp);

        }
}

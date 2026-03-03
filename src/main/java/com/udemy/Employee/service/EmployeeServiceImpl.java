package com.udemy.Employee.service;

import com.udemy.Employee.DAO.EmployeeDAO;
import com.udemy.Employee.entity.EmployeeEntity;
import com.udemy.Employee.exception.EmployeeNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
@Service
public class EmployeeServiceImpl implements EmployeeService{
 private EmployeeDAO employeeDAO;
@Autowired
    public EmployeeServiceImpl(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }
@Transactional
    @Override
    public EmployeeEntity saveEmployee(EmployeeEntity emp) {
       return this.employeeDAO.saveEmployee(emp);

    }

    @Override
    public EmployeeEntity findEmployee(UUID empid) {
        return this.employeeDAO.findEmployee(empid);
    }
@Transactional
    @Override
    public  EmployeeEntity deleteEmployee(UUID empID) {
    EmployeeEntity emp=this.employeeDAO.deleteEmployee(empID);
    if(emp==null){
throw new EmployeeNotFoundException("Employee Not found "+emp.getEmployeeId());
    }
        return this.employeeDAO.deleteEmployee(empID);
    }

    @Transactional
    @Override
    public EmployeeEntity  updateEmployee(EmployeeEntity emp) {
        return this.employeeDAO.updateEmployee(emp);
    }

    @Override
    public List<EmployeeEntity> getAllEmployee() {
        return this.employeeDAO.getAllEmployee();
    }
}

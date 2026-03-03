package com.udemy.Employee.DAO;

import com.udemy.Employee.entity.EmployeeEntity;

import java.util.List;
import java.util.UUID;

public interface EmployeeDAO {
public EmployeeEntity saveEmployee(EmployeeEntity emp);
public EmployeeEntity findEmployee(UUID empid);
public EmployeeEntity deleteEmployee(UUID empID);
public EmployeeEntity  updateEmployee(EmployeeEntity emp);
public List<EmployeeEntity> getAllEmployee();
}

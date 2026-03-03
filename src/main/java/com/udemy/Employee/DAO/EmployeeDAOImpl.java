package com.udemy.Employee.DAO;

import com.udemy.Employee.entity.EmployeeEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class EmployeeDAOImpl implements EmployeeDAO{
    @Autowired
    public EmployeeDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    private EntityManager entityManager;


    @Override
    public EmployeeEntity saveEmployee(EmployeeEntity emp) {
     return    this.entityManager.merge(emp);
    }

    @Override
    public EmployeeEntity findEmployee(UUID empid) {
       return this.entityManager.find(EmployeeEntity.class,empid);
    }

    @Override
    public  EmployeeEntity deleteEmployee(UUID empID) {
      EmployeeEntity emp=   this.entityManager.find(EmployeeEntity.class,empID);
      if(emp!=null) {
          this.entityManager.remove(emp);
      }
          return emp;

    }


    @Override
    public EmployeeEntity updateEmployee(EmployeeEntity emp) {
        EmployeeEntity emp1=   this.entityManager.find(EmployeeEntity.class,emp.getEmployeeId());
        emp1.setAge(emp.getAge());
        emp1.setLevel(emp.getLevel());
        emp1.setFirstName(emp.getFirstName());
        emp1.setLastName(emp.getLastName());
        return    this.entityManager.merge(emp1);
    }

    @Override
    public List<EmployeeEntity> getAllEmployee() {
        TypedQuery<EmployeeEntity> myquery =this.entityManager.createQuery("from EmployeeEntity", EmployeeEntity.class);
        return myquery.getResultList();
    }
}

package com.luv2code.rest_crud.service;

import com.luv2code.rest_crud.dao.EmployeeRepository;
import com.luv2code.rest_crud.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeServiceImpl implements EmployeeService{
    private EmployeeRepository employeeRepository;
    @Autowired
    public EmployeeServiceImpl(EmployeeRepository theEmployeeRepository){
        employeeRepository = theEmployeeRepository;
    }
    @Override
    public List<Employee> findAll() {
       return employeeRepository.findAll();
    }

    @Override
    public Employee findById(int id) {
       Optional<Employee> result = employeeRepository.findById(id);
       Employee theEmployee = null;
       if(result.isPresent()){
          theEmployee = result.get();
       }else{
           throw new RuntimeException("Did not find the id : " + id);
       }
        return theEmployee;
    }

    @Override
    public Employee save(Employee theEmployee) {
        return employeeRepository.save(theEmployee);
    }

    @Override
    public void deleteById(int theId) {
        employeeRepository.deleteById(theId);
    }
}

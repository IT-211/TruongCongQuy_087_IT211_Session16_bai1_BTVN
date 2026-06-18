package com.re.ss16.service.impl;

import com.re.ss16.entity.Employee;
import com.re.ss16.repository.EmployeeRepository;
import com.re.ss16.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepository repository;


    @Override
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }
}

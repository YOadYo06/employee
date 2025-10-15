package com.codeWithProject.employee.service;

import com.codeWithProject.employee.DT.Employee;
import java.util.List;
import java.util.Optional;

import com.codeWithProject.employee.EmployeeApplication;
import com.codeWithProject.employee.repository.EmployeeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeService {


    private final EmployeeRepository employeeRepository;

    public Employee postEmployee(Employee employee){
        return employeeRepository.save(employee);
    };

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    };

    public Employee getEmployeeById(Long id){
        return employeeRepository.findById(id).orElse(null);
    };


    public Employee updateEmployee(Long id, Employee employee){
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);
        if(!optionalEmployee.isPresent()){
            return null;
        }
        Employee old = optionalEmployee.get();
        old.setEmail(employee.getEmail());
        old.setName(employee.getName());
        old.setPhone(employee.getPhone());
        old.setDepartment(employee.getDepartment());
        return employeeRepository.save(old);
    };

    public void deleteEmployee(Long id){

        if(!employeeRepository.existsById(id)){
            throw new EntityNotFoundException("Employee with ID "+ id +" not found");
        }

        employeeRepository.deleteById(id);
    };
}

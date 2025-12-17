package com.example.demoApi.service;

import com.example.demoApi.dto.EmployeeDto;
import com.example.demoApi.entity.Employee;
import com.example.demoApi.exception.ResourceNotFoundException;
import com.example.demoApi.repository.EmployeeRepository;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository ;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public EmployeeDto saveEmployee(EmployeeDto employeeDto){

        Employee emp =new Employee();
        BeanUtils.copyProperties(employeeDto,emp);
        employeeRepository.save(emp);
        BeanUtils.copyProperties(emp,employeeDto);
        return employeeDto;

    }

    public void deleteRegistration(long id) {
        Optional<Employee> opEmp = employeeRepository.findById(id);
        if(opEmp.isPresent()) {
            employeeRepository.deleteById(id);
        }else{
            throw new ResourceNotFoundException("no record found with id :"+id);
        }
    }

    public void updateRecord(long id, EmployeeDto employeeDto) {
        Employee employee = employeeRepository.findById(id).get();
        employee.setName(employeeDto.getName());
        employee.setEmail(employeeDto.getEmail());
        employee.setMobile(employeeDto.getMobile());
        employeeRepository.save(employee);

    }


    public List<Employee> getRegistrations(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = null;
        sort = sortDir.equalsIgnoreCase("asc")?Sort.by(Sort.Direction.ASC,sortBy):Sort.by(Sort.Direction.DESC,sortBy);
       Pageable page = PageRequest.of(pageNo, pageSize, sort);
        Page<Employee> p = employeeRepository.findAll(page);
        List<Employee> employees = p.getContent();
        return employees;
    }


}

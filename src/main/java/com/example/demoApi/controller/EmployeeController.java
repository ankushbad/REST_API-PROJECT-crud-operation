package com.example.demoApi.controller;

import com.example.demoApi.dto.APIResponse;
import com.example.demoApi.dto.EmployeeDto;
import com.example.demoApi.entity.Employee;
import com.example.demoApi.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/save")
    public ResponseEntity<APIResponse <?>> saveEmployee(@Valid @RequestBody EmployeeDto employeeDto, BindingResult result){
        if(result.hasErrors()){
            APIResponse <String> response=new APIResponse<>();
            response.setMessage("Invalid input");
            response.setStatusCode(500);
            response.setData(result.getFieldError().toString());
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        EmployeeDto employeeDto1 = employeeService.saveEmployee(employeeDto);
        APIResponse <EmployeeDto> response=new APIResponse<>();
        response.setMessage("Record is saved");
        response.setStatusCode(201);
        response.setData(employeeDto1);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    //http://localhost:8080/api/v1/employee/delete?id=1
    @DeleteMapping("/delete")
    public ResponseEntity <APIResponse <String>> deleteRegistration(@RequestParam long id){

        employeeService.deleteRegistration( id);
        APIResponse <String> response=new APIResponse<>();
        response.setMessage("Record deleted");
        response.setStatusCode(200);
        response.setData("ok");

        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    //http://localhost:8080/api/v1/employee/update?id=2
    @PutMapping("/update")
    public ResponseEntity<APIResponse <String>> updateRegistration(@RequestParam long id,@RequestBody EmployeeDto employeeDto){

        APIResponse <String> response=new APIResponse<>();
        response.setMessage("Record updated");
        response.setStatusCode(200);
        response.setData("ok");
        employeeService.updateRecord(id,employeeDto);
        return new ResponseEntity<>(response,HttpStatus.OK) ;
    }


    //http://localhost:8080/api/v1/employee/all?pageNo=0&pageSize=3&sortBy=name&sortDir=desc
    @GetMapping("/all")
    public ResponseEntity <APIResponse < List<Employee>>> getRegistration(
            @RequestParam(name="pageNo",defaultValue = "0",required = false) int pageNo,
            @RequestParam(name="pageSize",defaultValue = "4",required = false) int pageSize,
            @RequestParam(name="sortBy",defaultValue = "mobile",required = false) String sortBy,
            @RequestParam(name="sortDir",defaultValue = "asc",required = false) String sortDir

    ){

        List<Employee> employees = employeeService.getRegistrations(pageNo,pageSize,sortBy,sortDir);
        APIResponse < List<Employee>> response=new APIResponse<>();
        response.setMessage("registered record is follows");
        response.setStatusCode(200);
        response.setData(employees);
        return new ResponseEntity<>(response,HttpStatus.OK) ;
    }


}

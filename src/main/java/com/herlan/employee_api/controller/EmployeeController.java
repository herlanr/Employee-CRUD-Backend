package com.herlan.employee_api.controller;

import com.herlan.employee_api.dto.CreateEmployeeDTO;
import com.herlan.employee_api.dto.ResponseEmployeeDTO;
import com.herlan.employee_api.dto.UpdateEmployeeDTO;
import com.herlan.employee_api.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public ResponseEntity<ResponseEmployeeDTO> saveEmployee(@RequestBody CreateEmployeeDTO dto){
        ResponseEmployeeDTO responseDTO = employeeService.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @GetMapping
    public ResponseEntity<List<ResponseEmployeeDTO>> findAll(){
        List<ResponseEmployeeDTO> dto = employeeService.findAll();
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseEmployeeDTO> findById(@PathVariable Long id){
        ResponseEmployeeDTO dto = employeeService.findById(id);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id){
        employeeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseEmployeeDTO> updateEmployee(@PathVariable Long id, @RequestBody UpdateEmployeeDTO dto){
        ResponseEmployeeDTO updatedEmployee = employeeService.update(id, dto);
        return ResponseEntity.ok(updatedEmployee);
    }
}

package com.herlan.employee_api.mapper;

import com.herlan.employee_api.dto.CreateEmployeeDTO;
import com.herlan.employee_api.dto.ResponseEmployeeDTO;
import com.herlan.employee_api.model.Employee;

public class EmployeeMapper {

    public static ResponseEmployeeDTO toDTO(Employee employee){
        ResponseEmployeeDTO dto = new ResponseEmployeeDTO();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setLastName(employee.getLastName());
        dto.setEmail(employee.getEmail());
        dto.setSalary(employee.getSalary());
        dto.setDepartment(employee.getDepartment());
        dto.setPosition(employee.getPosition());
        return dto;
    }

    public static Employee toEntity(CreateEmployeeDTO dto){
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setPosition(dto.getPosition());
        return employee;
    }

}

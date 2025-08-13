package com.herlan.employee_api.dto;

import com.herlan.employee_api.model.Department;
import com.herlan.employee_api.model.Position;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ResponseEmployeeDTO {
    private Long id;
    private String name;
    String lastName;
    String email;
    Double salary;
    Department department;
    Position position;
}




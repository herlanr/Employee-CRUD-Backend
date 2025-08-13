package com.herlan.employee_api.dto;

import com.herlan.employee_api.model.Department;
import com.herlan.employee_api.model.Position;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateEmployeeDTO {
    private String name;
    private String lastName;
    private String email;
    private Department department;
    private Position position;
}

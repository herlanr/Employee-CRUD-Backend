package com.herlan.employee_api.dto;

import com.herlan.employee_api.model.Department;
import com.herlan.employee_api.model.Position;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateEmployeeDTO {

    Long id;
    Double salary;
    Department department;
    Position position;

}

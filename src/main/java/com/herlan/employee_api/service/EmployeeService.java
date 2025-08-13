package com.herlan.employee_api.service;

import com.herlan.employee_api.dto.CreateEmployeeDTO;
import com.herlan.employee_api.dto.ResponseEmployeeDTO;
import com.herlan.employee_api.dto.UpdateEmployeeDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface EmployeeService {

    List<ResponseEmployeeDTO> findAll();
    ResponseEmployeeDTO findById(Long id);
    ResponseEmployeeDTO save(CreateEmployeeDTO dto);
    void delete(Long id);
    ResponseEmployeeDTO update(Long id, UpdateEmployeeDTO dto);
}

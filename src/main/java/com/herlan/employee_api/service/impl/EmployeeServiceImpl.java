package com.herlan.employee_api.service.impl;

import com.herlan.employee_api.dto.CreateEmployeeDTO;
import com.herlan.employee_api.dto.ResponseEmployeeDTO;
import com.herlan.employee_api.dto.UpdateEmployeeDTO;
import com.herlan.employee_api.mapper.EmployeeMapper;
import com.herlan.employee_api.model.Employee;
import com.herlan.employee_api.repository.EmployeeRepository;
import com.herlan.employee_api.service.EmployeeService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    @Autowired
    public EmployeeServiceImpl(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<ResponseEmployeeDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(EmployeeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ResponseEmployeeDTO findById(Long id) {
        Optional<Employee> employee = repository.findById(id);
        if(employee.isPresent()){
            return EmployeeMapper.toDTO(employee.get());
        } else {
            throw new EntityNotFoundException("Employee not found");
        }
    }

    @Override
    public ResponseEmployeeDTO save(CreateEmployeeDTO dto) {
        Employee entity = EmployeeMapper.toEntity(dto);
        entity.setSalary(generateRandomSalary());
        Employee employeeSaved = repository.save(entity);
        return EmployeeMapper.toDTO(employeeSaved);
    }

    @Override
    public void delete(Long id) {
        Optional<Employee> employee = repository.findById(id);
        if(employee.isPresent()){
            repository.delete(employee.get());
        } else {
            throw new EntityNotFoundException("Employee not found");
        }
    }

    @Override
    public ResponseEmployeeDTO update(Long id, UpdateEmployeeDTO dto) {
        Optional<Employee> employeeOptional = repository.findById(id);
        if(employeeOptional.isPresent()){
            Employee employee = employeeOptional.get();
            employee.setSalary(dto.getSalary());
            employee.setDepartment(dto.getDepartment());
            employee.setPosition(dto.getPosition());
            Employee employeeUpdated = repository.save(employee);
            return EmployeeMapper.toDTO(employeeUpdated);
        } else {
            throw new EntityNotFoundException("Employee not found");
        }
    }

    private double generateRandomSalary() {
        double min = 3000.0;
        double max = 10000.0;
        return min + (Math.random() * (max - min));
    }
}

package com.sakthi.EmployeeAPI;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;
	
	// Convert Employee to EmployeeDTO
	private EmployeeDTO convertToDTO(Employee employee ) {
		return new EmployeeDTO(
				employee.getId(),
				employee.getName(),
				employee.getDepartment(),
				employee.getSalary());
	}
	
	// Convert EmployeeDTO to Employee
	private Employee convertToEntity(EmployeeDTO dto) {
		Employee employee=new Employee();
		employee.setId(dto.getId());
		employee.setName(dto.getName());
		employee.setDepartment(dto.getDepartment());
		employee.setSalary(dto.getSalary());
		return employee;
		}
	// GET all employees
	public List<EmployeeDTO>getAllEmployees(){
		return employeeRepository.findAll().stream().map(emp->convertToDTO(emp)).collect(Collectors.toList());
	}
	 // GET employee by id	
	public EmployeeDTO getEmployeeById(Integer id) {
		Employee employee= employeeRepository.findById(id).orElse(null);
		if(employee !=null) {
			return convertToDTO(employee);
		}
		return null;
	}
	
	// ADD employee
	 public EmployeeDTO addEmployee(EmployeeDTO dto) {
		 Employee employee=convertToEntity(dto);
		 Employee saved=employeeRepository.save(employee);
		 return convertToDTO(saved);
	 }
	 // update employee
	 public EmployeeDTO UpdateEmployee(Integer id,EmployeeDTO dto) {
		 dto.setId(id);
		 Employee employee=convertToEntity(dto);
		 Employee updated =employeeRepository.save(employee);
		 return convertToDTO(updated);
	 }
	 // DELETE employee
    public String deleteEmployee(Integer id) {
        employeeRepository.deleteById(id);
        return " Employee deleted with ID: " + id;
    }
}

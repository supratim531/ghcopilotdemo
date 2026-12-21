package in.youngarchitects.ghcopilotdemo.service;

import java.util.List;

import in.youngarchitects.ghcopilotdemo.dto.EmployeePatchRequest;
import in.youngarchitects.ghcopilotdemo.dto.EmployeeUpdateRequest;
import in.youngarchitects.ghcopilotdemo.entity.Employee;

public interface EmployeeService {

	Employee saveEmployee(Employee employee);

	List<Employee> saveEmployees(List<Employee> employees);

	List<Employee> findAllEmployees();

	Employee findEmployeeById(Integer empId);

	List<Employee> findEmployeesByEmpName(String empName);

	Employee findEmployeeByCorpKey(String corpKey);

	Employee patchEmployee(Integer empId, EmployeePatchRequest employeePatchRequest);

	Employee updateEmployee(Integer empId, EmployeeUpdateRequest employeeUpdateRequest);

	Employee findEmployeeByEmail(String email);

	Employee findEmployeeByPhone(String phone);

}

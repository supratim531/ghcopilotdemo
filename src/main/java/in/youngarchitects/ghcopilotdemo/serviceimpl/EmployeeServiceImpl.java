package in.youngarchitects.ghcopilotdemo.serviceimpl;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import in.youngarchitects.ghcopilotdemo.dto.EmployeePatchRequest;
import in.youngarchitects.ghcopilotdemo.dto.EmployeeUpdateRequest;
import in.youngarchitects.ghcopilotdemo.entity.Employee;
import in.youngarchitects.ghcopilotdemo.repository.EmployeeRepository;
import in.youngarchitects.ghcopilotdemo.service.EmployeeService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository employeeRepository;

	@Override
	public Employee saveEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}

	@Override
	public List<Employee> saveEmployees(List<Employee> employees) {
		return employeeRepository.saveAll(employees);
	}

	@Override
	public List<Employee> findAllEmployees() {
		return employeeRepository.findAll();
	}

	@Override
	public Employee findEmployeeById(Integer empId) {
		return employeeRepository.findById(empId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
	}

	@Override
	public List<Employee> findEmployeesByEmpName(String empName) {
		return employeeRepository.findByEmpName(empName);
	}

	@Override
	public Employee findEmployeeByCorpKey(String corpKey) {
		return employeeRepository.findByCorpKey(corpKey)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
	}

	@Override
	public Employee patchEmployee(Integer empId, EmployeePatchRequest employeePatchRequest) {
		if (employeePatchRequest == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Patch request must not be null");
		}

		Employee employee = findEmployeeById(empId);
		if (employeePatchRequest.getEmpName() != null) {
			employee.setEmpName(employeePatchRequest.getEmpName());
		}
		if (employeePatchRequest.getCorpKey() != null) {
			employee.setCorpKey(employeePatchRequest.getCorpKey());
		}
		if (employeePatchRequest.getPassword() != null) {
			employee.setPassword(employeePatchRequest.getPassword());
		}
		if (employeePatchRequest.getEmail() != null) {
			employee.setEmail(employeePatchRequest.getEmail());
		}
		if (employeePatchRequest.getPhone() != null) {
			employee.setPhone(employeePatchRequest.getPhone());
		}
		return employeeRepository.save(employee);
	}

	@Override
	public Employee updateEmployee(Integer empId, EmployeeUpdateRequest employeeUpdateRequest) {
		if (employeeUpdateRequest == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Update request must not be null");
		}
		if (!employeeUpdateRequest.isCorpKeyProvided() || employeeUpdateRequest.getCorpKey() == null
				|| !employeeUpdateRequest.isEmailProvided() || employeeUpdateRequest.getEmail() == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "corpKey and email are required");
		}

		Employee employee = findEmployeeById(empId);
		if (employeeUpdateRequest.isEmpNameProvided()) {
			employee.setEmpName(employeeUpdateRequest.getEmpName());
		}
		employee.setCorpKey(employeeUpdateRequest.getCorpKey());
		if (employeeUpdateRequest.isPasswordProvided()) {
			employee.setPassword(employeeUpdateRequest.getPassword());
		}
		employee.setEmail(employeeUpdateRequest.getEmail());
		if (employeeUpdateRequest.isPhoneProvided()) {
			employee.setPhone(employeeUpdateRequest.getPhone());
		}
		return employeeRepository.save(employee);
	}

	@Override
	public Employee findEmployeeByEmail(String email) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Employee findEmployeeByPhone(String phone) {
		// TODO Auto-generated method stub
		return null;
	}

}

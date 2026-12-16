package in.youngarchitects.ghcopilotdemo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.youngarchitects.ghcopilotdemo.entity.Employee;
import in.youngarchitects.ghcopilotdemo.repository.EmployeeRepository;
import in.youngarchitects.ghcopilotdemo.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public Employee saveEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}

	@Override
	public List<Employee> findAllEmployees() {
		return employeeRepository.findAll();
	}

	@Override
	public Employee findEmployeeById(Integer empId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Employee> findEmployeesByEmpName(String empName) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Employee findEmployeeByCorpKey(String corpKey) {
		// TODO Auto-generated method stub
		return null;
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

package in.youngarchitects.ghcopilotdemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.youngarchitects.ghcopilotdemo.entity.Employee;
import in.youngarchitects.ghcopilotdemo.service.EmployeeService;

@RestController
@RequestMapping(path = "/api/v1/emp")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	@GetMapping("")
	public ResponseEntity<List<Employee>> findAllEmployees() {
		return ResponseEntity.ok(employeeService.findAllEmployees());
	}

	@GetMapping("/{empId}")
	public ResponseEntity<Employee> findEmployeeById(@PathVariable Integer empId) {
		return ResponseEntity.ok(employeeService.findEmployeeById(empId));
	}

	@GetMapping("/name")
	public ResponseEntity<List<Employee>> findEmployeesByEmpName(@RequestParam("empName") String empName) {
		return ResponseEntity.ok(employeeService.findEmployeesByEmpName(empName));
	}

	@GetMapping("/corp-key/{corpKey}")
	public ResponseEntity<Employee> findEmployeeByCorpKey(@PathVariable String corpKey) {
		return ResponseEntity.ok(employeeService.findEmployeeByCorpKey(corpKey));
	}

	@PostMapping("")
	public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee) {
		return ResponseEntity.ok(employeeService.saveEmployee(employee));
	}

	@PostMapping("/bulk")
	public ResponseEntity<List<Employee>> saveEmployees(@RequestBody List<Employee> employees) {
		return ResponseEntity.ok(employeeService.saveEmployees(employees));
	}

}

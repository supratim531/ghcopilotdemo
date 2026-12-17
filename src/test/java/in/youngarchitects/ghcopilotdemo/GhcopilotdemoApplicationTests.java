package in.youngarchitects.ghcopilotdemo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import in.youngarchitects.ghcopilotdemo.entity.Employee;
import in.youngarchitects.ghcopilotdemo.repository.EmployeeRepository;

@SpringBootTest
@AutoConfigureMockMvc
class GhcopilotdemoApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private EmployeeRepository employeeRepository;

	@BeforeEach
	void clearEmployees() {
		employeeRepository.deleteAll();
	}

	@Test
	void contextLoads() {
	}

	@Test
	void findsEmployeeById() throws Exception {
		Employee employee = employeeRepository.save(Employee.builder().empName("Ada Lovelace").build());

		mockMvc.perform(get("/api/v1/emp/{empId}", employee.getEmpId()))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.empId").value(employee.getEmpId()))
				.andExpect(jsonPath("$.empName").value("Ada Lovelace"));
	}

	@Test
	void returnsNotFoundWhenEmployeeIdDoesNotExist() throws Exception {
		mockMvc.perform(get("/api/v1/emp/{empId}", 9999))
				.andExpect(status().isNotFound());
	}

}

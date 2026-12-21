package in.youngarchitects.ghcopilotdemo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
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

	@Test
	void findsAllEmployees() throws Exception {
		Employee employee = employeeRepository.save(Employee.builder()
				.empName("Ada Lovelace")
				.corpKey("ada-001")
				.email("ada@example.com")
				.build());

		mockMvc.perform(get("/api/v1/emp"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].empId").value(employee.getEmpId()))
				.andExpect(jsonPath("$[0].empName").value("Ada Lovelace"));
	}

	@Test
	void findsEmployeesByName() throws Exception {
		Employee employee = employeeRepository.save(Employee.builder().empName("Ada Lovelace").build());

		mockMvc.perform(get("/api/v1/emp/name").queryParam("empName", "Ada Lovelace"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].empId").value(employee.getEmpId()))
				.andExpect(jsonPath("$[0].empName").value("Ada Lovelace"));
	}

	@Test
	void returnsEmptyListWhenNoEmployeesMatchName() throws Exception {
		mockMvc.perform(get("/api/v1/emp/name").queryParam("empName", "Unknown Employee"))
				.andExpect(status().isOk())
				.andExpect(content().json("[]"));
	}

	@Test
	void findsEmployeeByCorpKey() throws Exception {
		Employee employee = employeeRepository.save(Employee.builder()
				.empName("Ada Lovelace")
				.corpKey("ada-001")
				.build());

		mockMvc.perform(get("/api/v1/emp/corp-key/{corpKey}", "ada-001"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.empId").value(employee.getEmpId()))
				.andExpect(jsonPath("$.corpKey").value("ada-001"));
	}

	@Test
	void returnsNotFoundWhenCorpKeyDoesNotExist() throws Exception {
		mockMvc.perform(get("/api/v1/emp/corp-key/{corpKey}", "unknown-key"))
				.andExpect(status().isNotFound());
	}

	@Test
	void patchesOnlyProvidedEmployeeFieldsAndIgnoresNulls() throws Exception {
		Employee employee = employeeRepository.save(Employee.builder()
				.empName("Ada Lovelace")
				.corpKey("ada-001")
				.email("ada@example.com")
				.phone("555-0100")
				.build());

		mockMvc.perform(patch("/api/v1/emp/{empId}", employee.getEmpId())
					.contentType(MediaType.APPLICATION_JSON)
					.content("""
							{"empName":"Grace Hopper","email":null,"corpKey":null,"phone":null}
							"""))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.empName").value("Grace Hopper"))
				.andExpect(jsonPath("$.corpKey").value("ada-001"))
				.andExpect(jsonPath("$.email").value("ada@example.com"))
				.andExpect(jsonPath("$.phone").value("555-0100"));
	}

	@Test
	void returnsNotFoundWhenPatchingMissingEmployee() throws Exception {
		mockMvc.perform(patch("/api/v1/emp/{empId}", 9999)
					.contentType(MediaType.APPLICATION_JSON)
					.content("{\"empName\":\"Grace Hopper\"}"))
				.andExpect(status().isNotFound());
	}

	@Test
	void updatesEmployeeAndPreservesOmittedNullableFields() throws Exception {
		Employee employee = employeeRepository.save(Employee.builder()
				.empName("Ada Lovelace")
				.corpKey("ada-001")
				.password("old-password")
				.email("ada@example.com")
				.phone("555-0100")
				.build());

		mockMvc.perform(put("/api/v1/emp/{empId}", employee.getEmpId())
					.contentType(MediaType.APPLICATION_JSON)
					.content("""
							{"empName":"Grace Hopper","corpKey":"grace-002","email":"grace@example.com"}
							"""))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.empId").value(employee.getEmpId()))
				.andExpect(jsonPath("$.empName").value("Grace Hopper"))
				.andExpect(jsonPath("$.corpKey").value("grace-002"))
				.andExpect(jsonPath("$.email").value("grace@example.com"))
				.andExpect(jsonPath("$.password").value("old-password"))
				.andExpect(jsonPath("$.phone").value("555-0100"));
	}

	@Test
	void returnsNotFoundWhenUpdatingMissingEmployee() throws Exception {
		mockMvc.perform(put("/api/v1/emp/{empId}", 9999)
					.contentType(MediaType.APPLICATION_JSON)
					.content("""
							{"corpKey":"grace-002","email":"grace@example.com"}
							"""))
				.andExpect(status().isNotFound());
	}

	@Test
	void savesMultipleEmployees() throws Exception {
		String employeesJson = """
				[
				  {"empName":"Ada Lovelace","corpKey":"ada-001"},
				  {"empName":"Grace Hopper","corpKey":"grace-002"}
				]
				""";

		mockMvc.perform(post("/api/v1/emp/bulk")
					.contentType(MediaType.APPLICATION_JSON)
					.content(employeesJson))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(2))
				.andExpect(jsonPath("$[0].empId").isNumber())
				.andExpect(jsonPath("$[0].empName").value("Ada Lovelace"))
				.andExpect(jsonPath("$[1].empName").value("Grace Hopper"));

		org.junit.jupiter.api.Assertions.assertEquals(2, employeeRepository.count());
	}

}

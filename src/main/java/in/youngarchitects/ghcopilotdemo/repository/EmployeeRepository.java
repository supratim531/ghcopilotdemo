package in.youngarchitects.ghcopilotdemo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.youngarchitects.ghcopilotdemo.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

	List<Employee> findAll();

	Optional<Employee> findByEmpId(Integer empId);

	List<Employee> findByEmpName(String empName);

	List<Employee> findByCorpKey(String corpKey);

	List<Employee> findByEmail(String email);

	List<Employee> findByPhone(String phone);

}

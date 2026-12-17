package in.youngarchitects.ghcopilotdemo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.youngarchitects.ghcopilotdemo.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

	List<Employee> findAll();

	Optional<Employee> findById(Integer empId);

	List<Employee> findByEmpName(String empName);

	Optional<Employee> findByCorpKey(String corpKey);

	Optional<Employee> findByEmail(String email);

	Optional<Employee> findByPhone(String phone);

}

package in.youngarchitects.ghcopilotdemo.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class EmployeeUpdateRequest {

	private String empName;
	private String corpKey;
	private String password;
	private String email;
	private String phone;
	private boolean empNameProvided;
	private boolean corpKeyProvided;
	private boolean passwordProvided;
	private boolean emailProvided;
	private boolean phoneProvided;

	public void setEmpName(String empName) {
		this.empName = empName;
		this.empNameProvided = true;
	}

	public void setCorpKey(String corpKey) {
		this.corpKey = corpKey;
		this.corpKeyProvided = true;
	}

	public void setPassword(String password) {
		this.password = password;
		this.passwordProvided = true;
	}

	public void setEmail(String email) {
		this.email = email;
		this.emailProvided = true;
	}

	public void setPhone(String phone) {
		this.phone = phone;
		this.phoneProvided = true;
	}
}

package in.youngarchitects.ghcopilotdemo.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class EmployeePatchRequest {

	private String empName;
	private String corpKey;
	private String password;
	private String email;
	private String phone;

}

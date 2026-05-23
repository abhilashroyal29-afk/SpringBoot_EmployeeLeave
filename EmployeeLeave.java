package com.example.demo.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeLeave {
	
	private int employeeId;
	
	@NotBlank(message = "Employe name is Required")
	private String empName;
	
	@NotBlank(message ="Leave type is Required")
	private String leaveType;
	
	@Min(value =1,message = "Leave Days minimum 1")
	private int numberOfDays;
	
	private String reason;
	

}

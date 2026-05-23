package com.example.demo.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.EmployeeLeave;

import jakarta.validation.Valid;

@Service
public class EmployeeLeaveService {
	
	private List<EmployeeLeave> elist = new ArrayList(Arrays.asList(
			new EmployeeLeave(1,"Abhilash","Sick Leave",3,"Fever"),
			new EmployeeLeave(2,"Narendra","Casual Leave",1,"Personal Work"),
			new EmployeeLeave(3,"Ganesh","Medical Leave",5,"Accident")
			));

	public List<EmployeeLeave> getAllLeaves() {
	
		return elist;
	}

	public String addLeave(@Valid EmployeeLeave leave) {
		elist.add(leave);
		return "Leave Applied Sucessfully";
	}

	public EmployeeLeave getLeaveById(int id) {
		for(EmployeeLeave l:elist) {
			if(l.getEmployeeId()==id) {
				return l;
				
			}
		}
		return null;
	}

	public EmployeeLeave updateLeave(int id, @Valid EmployeeLeave leave) {
		for(EmployeeLeave l:elist) {
			if(l.getEmployeeId()==id) {
				l.setEmpName( leave.getEmpName());
				l.setLeaveType( leave.getLeaveType());
				l.setNumberOfDays( leave.getNumberOfDays());
				l.setReason(leave.getReason());
				return l;
				
			}
		}
		return null;
	}

	public String deleteLeave(int id) {
		for(EmployeeLeave l:elist) {
			if(l.getEmployeeId()==id) {
				elist.remove(l);
				return "Leave Deleted Sucessfully";
			}
		}
		return null;
	}

	public EmployeeLeave PatchLeave(int id, @Valid EmployeeLeave leave) {
		   
		for(EmployeeLeave l:elist) {
			if(l.getEmployeeId()==id) {
				if(leave.getEmpName()!=null) {
					l.setEmpName(leave.getEmpName());
				}
				if(leave.getLeaveType()!=null) {
					l.setLeaveType(leave.getLeaveType());
				}
				if(leave.getNumberOfDays()!=0) {
					l.setNumberOfDays(leave.getNumberOfDays());
				}
				if(leave.getReason()!=null) {
					l.setReason(leave.getReason());
				}
			}return l;
		}
		return null;
	}

}

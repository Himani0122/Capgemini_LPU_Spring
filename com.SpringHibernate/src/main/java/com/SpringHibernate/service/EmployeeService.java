package com.SpringHibernate.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.SpringHibernate.dao.Employeedao;
import com.SpringHibernate.dto.Employee;

@Service
public class EmployeeService {

	@Autowired
	Employeedao dao;
	
	public void insertEmployee(Employee e) {
		if(dao.findById(e.getId())==null) {
			dao.insert(e);
		}else{
			System.out.println("Data Exist");
		}
	}
}

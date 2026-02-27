package com.SpringHibernate.dao;

import javax.annotation.PostConstruct;
import javax.persistence.EntityManager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.SpringHibernate.dto.Employee;
import com.SpringHibernate.main.JPAUtil;

@Repository
public class Employeedao {
//	@Autowired
//	EntityManager enity;
	
	@Autowired
	JPAUtil jpa; //we have created the connection in jpautil using postconstruct so here we will only use the getter method
	
	private EntityManager emt;
	@PostConstruct
	public void init() {
		emt=jpa.getEm();
	}
	
	public void insert(Employee e) {
		emt.getTransaction().begin();
		Employee em = findById(e.getId());
		if(em==null) {
			emt.persist(e);
		}else {
			System.out.println("Data Exist");
		}
		emt.getTransaction().commit();
	}
	public Employee findById(int id) {
		return emt.find(Employee.class, id);
	}
	public void update(Employee e) {
        emt.getTransaction().begin();

        Employee emp = findById(e.getId());
        if (emp != null) {
            emp.setName(e.getName());
            emp.setSalary(e.getSalary());
            emt.merge(emp);
            System.out.println("Employee Updated");
        } else {
            System.out.println("Employee Not Found");
        }

        emt.getTransaction().commit();
    }
    
    public void delete(int id) {
        emt.getTransaction().begin();

        Employee emp = findById(id);
        if (emp != null) {
            emt.remove(emp);
            System.out.println("Employee Deleted");
        } else {
            System.out.println("Employee Not Found");
        }

        emt.getTransaction().commit();
    }
	
}

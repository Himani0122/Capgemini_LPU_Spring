package com.SpringHibernate.main;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.springframework.stereotype.Component;

@Component
public class JPAUtil {
	
	private EntityManagerFactory emf;
	private EntityManager em;
	
	public EntityManagerFactory getEmf() {
		return emf;
	}

	public EntityManager getEm() {
		return em;
	}

	@PostConstruct //At the time of connection it will run (@Component when bean is created)
	public void createConnection() {
		System.out.println("Connection");
		emf=Persistence.createEntityManagerFactory("postgres");
		em=emf.createEntityManager();
	}
	
	@PreDestroy //when we have closed the ioc container than it will run
	public void destroyConnection() {
		System.out.println("closed");
		em.close();
		emf.close();
	}
	
//	@PostConstruct
//	public void display() {
//		System.out.println("Display");
//	}
//	
//	@PreDestroy
//	public void print() {
//		System.out.println("Print");
//	}
}

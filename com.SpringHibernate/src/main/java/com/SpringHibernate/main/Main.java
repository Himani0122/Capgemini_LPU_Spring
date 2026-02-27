package com.SpringHibernate.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.SpringHibernate.config.DemoConfiguration;

public class Main {
	public static void main(String[] args) {
		ApplicationContext ioc = new AnnotationConfigApplicationContext(DemoConfiguration.class);
//		Employee e1 = ioc.getBean(Employee.class);
//		Employee e2 = ioc.getBean(Employee.class);
//		System.out.println(e1==e2);
		
		AnnotationConfigApplicationContext ac=(AnnotationConfigApplicationContext)ioc;
		ac.close();
		
	}
}

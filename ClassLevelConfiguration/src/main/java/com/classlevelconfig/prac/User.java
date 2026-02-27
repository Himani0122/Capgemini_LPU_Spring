package com.classlevelconfig.prac;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

import com.classlevelconfig.DemoConfiguration;

@Component
public class User {
	
	@Autowired
	@Qualifier("creditCard") //priority will be given to this and credit Card object will be created in payment
	private Payment p;
	
	public void display() {
		p.send();
	}
	
	public static void main(String[] args) {
		ApplicationContext ioc = new AnnotationConfigApplicationContext(DemoConfiguration.class);
		User u=ioc.getBean(User.class);
		u.display();
		
	}
}

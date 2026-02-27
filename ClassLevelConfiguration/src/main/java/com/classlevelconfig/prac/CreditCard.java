package com.classlevelconfig.prac;

import org.springframework.stereotype.Component;

@Component
public class CreditCard implements Payment{
	
	
	public void send() {
		System.out.println("Money added in the creditCard");
	}
}

package com.classlevelconfig.prac;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary //using this in payment UPI object will be created 
public class UPI implements Payment {
	public void send() {
		System.out.println("Money Sent");
	}
}

package com.classlevelconfig;

import java.util.HashMap;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext ioc = new AnnotationConfigApplicationContext(DemoConfiguration.class);
		
//		Employee e = ioc.getBean(Employee.class);
//		System.out.println(e);
//		System.out.println(e.getId());
//		System.out.println(e.getName());
//		System.out.println(e.getSalary());
		
		Person p = ioc.getBean(Person.class);
		System.out.println(p);
		p.message();
		System.out.println(p.getMo());
		System.out.println(p.getScan());
		System.out.println(p.getItem());
		
		//Adding elements inside a list
		List<String> list = ioc.getBean(List.class);
		list.add("20");
		list.add("30");
		System.out.println(list);
		
		//Calling HashMap object
		//System.out.println(ioc.getBean(HashMap.class));
		//HashMap<String,Integer> map =ioc.getBean(HashMap.class);
		//adding elements in hashmap
//		map.put("Himani", 101);
//		map.put("Ayush", 102);
//		map.put("Adii", 103);
		//System.out.println(map);
		System.out.println(p.getMap());
		
		
	}
}


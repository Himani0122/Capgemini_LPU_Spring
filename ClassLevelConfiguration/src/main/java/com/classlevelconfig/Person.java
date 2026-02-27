package com.classlevelconfig;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Person {
	
	//Dependency Injection
	//@Autowired  // -> Field Injection
	private Mobile mo;
	
	public Mobile getMo() {
		return mo;
	}
	//@Autowired //->Setter Injection
	public void setMo(Mobile mo) {
		this.mo = mo;
	}
	
	// -> Constructor Injection
	public Person(Mobile mo) {
		this.mo=mo;
	}
	
	@Autowired
	private ArrayList<String> item;
	
	@Autowired
	private HashMap<String,Integer> map; 
	
	@Autowired
	private Scanner scan;
	
	
	
	public ArrayList<String> getItem() {
		return item;
	}

	public HashMap<String, Integer> getMap() {
		return map;
	}
	public void setMap(HashMap<String, Integer> map) {
		this.map = map;
	}
	public void setItem(ArrayList<String> item) {
		this.item = item;
	}

	public Scanner getScan() {
		return scan;
	}

	public void setScan(Scanner scan) {
		this.scan = scan;
	}

	public void message() {
		System.out.println("Hi");
	}
}

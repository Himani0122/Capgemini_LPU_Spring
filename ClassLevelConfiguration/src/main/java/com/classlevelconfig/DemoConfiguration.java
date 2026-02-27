package com.classlevelconfig;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com")
public class DemoConfiguration {
	@Bean
	public Scanner getScanner() {
		return new Scanner(System.in);
	}
	
	@Bean
	public ArrayList<String> getArrayList(){
		return new ArrayList<String>();
	}
	
	@Bean
	public HashMap<String,Integer> getHashMap(){
		HashMap<String,Integer> map =new HashMap<String,Integer>();
		//adding elements in hashmap
		map.put("Himani", 101);
		map.put("Ayush", 102);
		map.put("Adii", 103);
		return map;
	}
}

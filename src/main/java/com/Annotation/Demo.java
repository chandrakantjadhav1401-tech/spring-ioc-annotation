package com.Annotation;

import org.springframework.stereotype.Component;

// Annotation Base Configuration 
//=> it represent extra information
//@Componont=>class level
//=>it will tell to the IOC create the Spring Bean for Below class 
//
 
@Component
public class Demo {
	
	public Demo() {
		System.out.println("constuctor");
	}

}

package com.neotech.review09;

import java.util.*;

class Student {  // public accesser yok burada

	
	String name;
	
	public Student(String name) {
		this.name = name;
	}
	
	public void studentInfo() {
		System.out.println("The student name is -> " + name);
	}
	
	
}
 // eger bir sinifta yalnizca bir tane public accesser varsa sorun yok
 // yukarida yazmiyorsa asagida olabilir
 


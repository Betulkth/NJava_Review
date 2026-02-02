package com.neotech.review11;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesDemo {

	public static void main(String[] args) throws IOException {

		
		// String staticPath = "C:/Users/betul/eclipse-workspace_b3/JavaReview/extra/demo.properties";
		
		// the path of this project ( in my computer )
		String projectPath = System.getProperty("user.dir");
		System.out.println(projectPath);
		
		
		// I have created the full path to the file --> dynamicPath
		String filePath = projectPath + "/extra/demo.properties";
		System.out.println(filePath);
		
		
		// fileInp will help me read the file
		FileInputStream fileInp = new FileInputStream(filePath);
		
		
		// proper is a Map (key-value pairs) 
		Properties proper = new Properties();
		
		
		// load() method will help me read from the file to the proper-map
		proper.load(fileInp);
		System.out.println(proper);
		
		//1st way -> not common
		
		Object firstName = proper.get("FirstName");
		System.out.println(firstName);
		
		
		// 2nd way ->  correct way
		
		String school = proper.getProperty("School");
		
		// I will get the Age as a string because of getProperty()
		
		String age = proper.getProperty("Age");
		
		// add more key-value pairs
		proper.setProperty("SSN", "456-63-99");
		System.out.println(proper);
		
		// re-assign the age
				proper.setProperty("Age", "25");
				System.out.println(proper);
				
		
		// now let us save into a New File
				
				// The path to the new File
				
				String newPath = projectPath + "/extra/NewFile.txt";
				FileOutputStream fileOS = new FileOutputStream(newPath);
				
				proper.store(fileOS, "Raul is very smart!!!");
		
		
		
		
		
	}

}

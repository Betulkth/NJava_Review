package com.neotech.review12;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class CheckedExeptionDemo1 {

	public static void main(String[] args)   {
		
		// Dosya mevcut
		// throw ekliyoruz cunku eger o dosya yok ise diye compiler onlem aliyor
		// bize oneri sunuyor 
		// -> add throw (secersek)  -> happy coding yazdirildi
		// -> surrand try-catch  -> happy coding yazdirildi
		
		String projectPath = System.getProperty("user.dir");
		
		String filePath = projectPath + "/extra/demo.properties";
		
		
			try {
				FileInputStream fis = new FileInputStream (filePath);
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		
		System.out.println("Happy coding");
		// dosya var ve ismi dogru ise bu yazdirilicak cunku throw ile onlem alindi
		
		
		// throwsu silersek, try catchi secebiliyoruz
		// burada dosya ismi yanlis olarak duruyor
		// happy coding yazildi fakat errorun ne oldugunu da yazdi -> e.printStackTrace(); olarak
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}

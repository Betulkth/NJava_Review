package com.neotech.review09;

public class WrapperDemo {

	public static void main(String[] args) {
		
		// primitive data types
		
		int num1 = 12;
		
		// String is a class has method inside of the class, and has object
		
		// Integer is also a class different than primitive data int
		
		                    // new Integer(num1);
		Integer integer1 = new Integer(12); // until Java 1.8
		Integer integer3 = Integer.valueOf(12); // after java 1.8 -> do it this way:
		
		
		
		Integer integer2 = Integer.valueOf(num1); // Boxing/Wrapping
	    Integer integer4 = new Integer(num1); // boxing. primitive int -> inside of the object - wrapping
        int num2 = integer1.intValue(); // unboxing. unwrapping 
		
		
        // easy way
        int num3 =7;
        Integer integer5 = num3; // Auto-Boxing/Auto-Wrapping/Auto-Converting
        int num4 = integer5;  // Auto-UnBoxing/Auto-UnWrapping/Auto-Converting

        
        // Double Wrapper
        double d1 = 6.5;
        Double double3 = d1;  // easy way-auto boxing
        Double double4 = 6.5; // easy way-auto boxing 
        
        
        Double double0 = new Double(6.5);   // long way boxing
        Double double01 = new Double(d1);   // long way boxing
        Double double1 = Double.valueOf(d1);  // long way boxing
        Double double2 = Double.valueOf(6.5); // long way boxing
        
        
        
        double d5 = double4; // unboxing
        
        
        boolean b1 = false;  // primitive data
        Boolean b = true;  // class of Boolean
       
        
        Character c = '$'; // auto boxing - class
        char d = c; // unboxing - primitive data
        
//        int       -> Integer
//        byte      -> Byte
//        short     -> Short
//        long      -> Long
//        float     -> Float
//        double    -> Double
//        boolean   -> Boolean
//        char      -> Character
		
		
	}

}

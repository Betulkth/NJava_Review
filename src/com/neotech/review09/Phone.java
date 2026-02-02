package com.neotech.review09;

public class Phone {

	private String serialNumber;
	private String brand;  // brand should be view ONLY 
	                       // -> they can see and cannot change it(cannot Set)
    private String password;  // Password is hidden No Getter, No Setter

	// Constructorun gorevi olusturulan methodlara deger atamak
    // Constructor
	public Phone(String serialNumber, String brand, String password) {

		this.serialNumber = serialNumber;
		this.brand = brand;
		this.password = password;
	}
	// Is const a getter or setter method? const is kinda setter method 
	// but we do not say this in the interview --> answer is NO
    
	// Method
	public void displayInfo() { 
		System.out.println("This is a " + brand + " phone with serial number: " + serialNumber);
	}                     // this.brand (same,but the compiler automatically put it, 
	                      //  don't have to put again)
	                           

	

	// Get method -> SerialNumber
	
	// This method will return the serialNumber
		// ONLY if you provide the correct password
		
	public String getSerialNumber(String password) {
		
		if (this.password.equals(password)) {
          return serialNumber;
          
		} else {
			return "Access Denied!!";
			// burada ekstra bir return donduk else icin
		}

	}
	
	
	// Set method -> SerialNumber
	
	// This method will change/reassign the serialNumber
	// ONLY if it is 7 character long
	
	public void setSerialNumber(String serialNumber) {
		
		if(serialNumber.length() == 7) {
			this.serialNumber = serialNumber;
		}
		
	
}
	// Get method -> brand
	
	// brand should be view ONLY -> they can see and cannot change it(cannot Set)
	public String getBrand() {
		return brand;
	}

	// Password is hidden
	// No Getter, No Setter
	
	// Create a Setter method for the password
			// Password will be modified ONLY if the old password is correct
	        // Provide the old and the new password
	
	public String getPassword() {
		return password;
	}
	
	public void setPassword(String password1, String confirm) {
	
		if(password1.equals(confirm)) {
			this.password = confirm;
			System.out.println("Passwords are matching");
		} else {
			System.out.println("Password is wrong, try again");
		}
		
		
		
	}

	





}

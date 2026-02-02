package com.neotech.review04;

public class Methods {

	void sayWelcome() {      // geri donus yok parametre yok
		for (int i = 0; i <= 5; i++) {
			System.out.print("Welcome ");
		}
		System.out.println();
	}
	
	

	void sayWelcomeWithNumber(int n) {  // geri donus yok, Int parametre var
		for (int i = 0; i <= n; i++) {
			System.out.print(" Welcome with variable ");
		}
		System.out.println();
	}

	void sayGreeting(String greeting) {  // geri donus yok, String parametre var
		for(int i = 0; i <= 5; i++) {
			System.out.print(greeting + " " );
		}
		System.out.println();
	}
	
		
	void sayGreetingWithNumber(String greeting, int n) {  // geri donus yok, 2 farkli parametre var
			for(int i = 0; i <= n; i++) {
				System.out.print(greeting + " ");
			}
			System.out.println();
		
		
		
	}

	public static void main(String[] args) {

		Methods m = new Methods();

		m.sayWelcome();
		
		m.sayWelcomeWithNumber(3);
		
		m.sayGreeting("Hola");
		
		m.sayGreetingWithNumber("Merhaba", 3);
		
		System.out.println("--------------------------");
	}

}

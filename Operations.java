package basics.Bank_management_system;
import java.util.*;
public class Operations {
	
	Pin pin = new Pin();
	
	void deposit(Account acc, Scanner sc) {
		
		System.out.println("Enter amount to deposit: ");
		double deposit = sc.nextDouble();
		if (pin.getPINandValidate(sc, acc)) {
			acc.deposit(deposit);
		}
	}
	
	
	void withdraw(Account acc,Scanner sc) {
		System.out.println("-----------------------------------------------------------------------------");
		System.out.print("Enter amount to withdraw: ");
		double withdrawamt = sc.nextDouble();
		if(pin.getPINandValidate(sc, acc)) {
			acc.withdraw(withdrawamt);
			
			
		}
	}

	void balance(Account acc ,Scanner sc) {
		System.out.println("-----------------------------------------------------------------------------");
		if(pin.getPINandValidate(sc, acc)) {
			acc.balance();
		}
				
	
		
		}


}

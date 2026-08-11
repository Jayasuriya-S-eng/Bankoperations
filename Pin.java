package basics.Bank_management_system;

import java.util.Scanner;

public class Pin {
	
	public boolean getPINandValidate(Scanner sc, Account account) {
		System.out.print("Enter your PIN: ");
		int userEnteredPin=sc.nextInt();
		
		if(userEnteredPin != account.getatmPin()) {
			System.out.println("Entered PIN is incorrect!!");
			return false;
		}
		
		return true;
		
		
	}

}

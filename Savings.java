package basics.Bank_management_system;

class Savings extends Account{
	


	public Savings(String name, int age, String phoneNumber, char type, int atmPin, double balance) {
		super(name, age, phoneNumber, type, atmPin, balance);
	}

	void withdraw(double amount) {
		if(amount<=balance) {
			balance=balance-amount;
			System.out.println(amount+"  Amount withdraw successfully");
			System.out.println();
			
		}
		else {
			System.out.println("Insufficicent balance");
			System.out.println();
		}
		
	}
	
	void deposit(double amount) {
		balance=balance+amount;
		System.out.println(amount+" Amount deposited successfully");

		
	}
	
	void balance() {
		System.out.println("Account Number: " + this.accNumber);
		System.out.println("User Name: " + this.name);
		System.out.println("Account balance:" + this.balance);
	}
	/*void balance(Account acc) {
		System.out.println("Account Number: " + acc.id);
		System.out.println("User Name: " + acc.name);
		System.out.println("Account balance:" + acc.balance);
	}*/
	
	
	
	
	
}


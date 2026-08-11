package basics.Bank_management_system;

class Current extends Account{
	
	
	 


	 public Current(String name, int age, String phoneNumber, char type, int atmPin, double balance) {
		super(name, age, phoneNumber, type, atmPin, balance);
		// TODO Auto-generated constructor stub
	}


	 void withdraw(double amount) {
	        if (amount <= balance + 5000) {
	            balance = balance - amount;
	            System.out.println(amount + "  withdrawn from Current Account");
	            System.out.println();
	        } else {
	            System.out.println("Overdraft limit exceeded in Current Account");
	            System.out.println();
	        }
	    }

		
		void deposit(double amount) {
			balance=balance+amount;
			System.out.println(amount +" Amount deposited successfully");

			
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


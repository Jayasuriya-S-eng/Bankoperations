package basics.Bank_management_system;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
//		Savings save=new Savings();
//		Current cur=new Current();
		Account acc;
		Operations operations = new Operations();
		System.out.println("            Welcome to JS Bank             ");
		System.out.println();
		System.out.print("Create account(c):");
		char ch = sc.next().charAt(0);
		sc.nextLine();
		System.out.print("Enter name: ");
		String name = sc.nextLine();
		System.out.print("Enter age: ");
		int age = sc.nextInt();
		System.out.print("Enter phone number: ");
		sc.nextLine();
		String phoneNumber = sc.nextLine();
		while (phoneNumber.length() != 10) {
			System.out.print("Enter correct phonenumber: ");
			phoneNumber = sc.nextLine();

		}
		System.out.print("Enter account type (s/c):");
		char type = sc.next().charAt(0);
		System.out.print("Create your atm pin: ");
		int pin = sc.nextInt();
		System.out.print("Enter amount :");
		double amt = sc.nextDouble();
		System.out.println("-----------------------------------------------------------------------------");
		if (type == 's') {
			acc = new Savings(name, age, phoneNumber, type, pin, amt);
//			 save.account(name, age, phoneNumber, type,pin, amt);
		} else {
			acc = new Current(name, age, phoneNumber, type, pin, amt);
//			cur.account(name, age, phoneNumber, type,pin, amt);
		}

		/*
		 * else { sc.nextLine(); System.out.print("Enter User_name: "); String Username
		 * = sc.nextLine(); System.out.print("Enter Acc_number: "); String Accnumber =
		 * sc.next(); System.out.println(); // log.login(Username,Accnumber);
		 * 
		 * }
		 */
		System.out.println();
		System.out.print("Savings or Current acc:(s/c)");
		char acctype = sc.next().charAt(0);
		System.out.println();
		while (type != acctype) {
			System.out.println("Re-enter correct type(s/c): ");
			acctype = sc.next().charAt(0);
		}
		boolean performBankOperations = true;
		while (performBankOperations) {
			System.out.println();
			System.out.println("1.Deposit");
			System.out.println("2.Withdraw");
			System.out.println("3.Balance");
			System.out.println("4.Logout");
			int operation = sc.nextInt();

			if (operation == 1) {
				operations.deposit(acc, sc);
			} else if (operation == 2) {
				operations.withdraw(acc, sc);
			} else if (operation == 3) {
				operations.balance(acc, sc);
			} else if (operation == 4) {
				performBankOperations = false;
				System.out.println("Thanks for using our JS banking services!!");
			} else {
				performBankOperations = false;
				System.out.println("Thanks for using our JS banking services!!");
			}

		}
		sc.close();
	}
}

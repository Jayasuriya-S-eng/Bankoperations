package basics.Bank_management_system;
abstract class Account{
	protected String name;
	protected int age;
	protected String phoneNumber;
	protected char type;
	private int atmPin;
	protected double balance;
	protected  String accNumber;
	protected double amount;
	
	int getatmPin() {
		return atmPin;
	}
	void setatmPin(int atmPin) {
		this.atmPin=atmPin;
	}
	
	
	public Account(String name, int age ,
			String phoneNumber ,char type,int atmPin,double balance) {
		this.name=name;
		this.age=age;
		this.phoneNumber=phoneNumber;
		this.type=type;
		this.atmPin=atmPin;
		this.balance=balance;
     	this.accNumber="js"+(int)(Math.random()*10000000);//or""+(int)(Math.random()*10000);
		this.name=name;
		System.out.println("Your Account has been created");
		System.out.println("Your Amount has been deposited");
		System.out.println("Your Account number: "+accNumber);
		
		
	}
	abstract void withdraw(double amount);
	abstract void deposit(double amount);
	abstract void balance();
	
	
	
	
	
}



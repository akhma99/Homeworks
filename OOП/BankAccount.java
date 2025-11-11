public class BankAccount {

	private String accountNumber;
	private String ownerName;
	private double balance;
	private String currency;
	private boolean isActive;

	public BankAccount() {
		this("0","Name",0.0,"$",false);
	}

	public BankAccount(String accountNumber, String ownerName) {
		this(accountNumber,ownerName,0.0,"$",false);
	}

	public BankAccount(String accountNumber, String ownerName, double balance,String currency, boolean isActive) {
		this.accountNumber=accountNumber;
		this.ownerName=ownerName;
		this.balance=balance;
		this.currency=currency;
		this.isActive=isActive;
	}

	public void displayInfo(){
		System.out.println("Номер счёта: "+ this.accountNumber);
		System.out.println("Владелец счёта: "+this.ownerName);
		System.out.println("Баланс: "+this.balance);
		System.out.println("Валюта счёта: "+this.currency);
		System.out.println("Активность счёта: "+this.isActive);
	}

	public void deposit(double amount){
		this.balance+=amount;
		System.out.println(this.balance);
	}

	public void withdraw(double amount){
		if (amount<=this.balance){
			this.balance-=amount;
		}else{
			System.out.println("Недостаточно средст!");
		}
		System.out.println(this.balance);
	}

	public void activateAccount(){
		this.isActive=true;
		System.out.println(this.isActive);
	}

	public void deactivateAccount(){
		this.isActive=false;
		System.out.println(this.isActive);
	}	
}
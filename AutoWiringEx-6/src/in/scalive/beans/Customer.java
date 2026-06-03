package in.scalive.beans;

public class Customer {
	private String name;
	private Account acc;
    
	
	public Customer(Account acctId) {
		this.acc = acctId;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void display() {
		System.out.println("Customer name:" + name);
		System.out.println("Acc is "+acc);
		System.out.println("AcctId:" + acc.getAcctId());
		System.out.println("Balance:" + acc.getBalance());
	}

}

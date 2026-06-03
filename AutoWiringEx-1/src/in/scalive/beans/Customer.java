package in.scalive.beans;

public class Customer {
	private String name;
	private Account acc;
    
	public void setName(String name) {
		this.name = name;
	}

	public void setAcc(Account acc) {
		this.acc = acc;
	}

	public void display() {
		System.out.println("Customer name:" + name);
		System.out.println("Acc is "+acc);
		System.out.println("AcctId:" + acc.getAcctId());
		System.out.println("Balance:" + acc.getBalance());
	}

}

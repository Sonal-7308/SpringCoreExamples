package in.scalive.beans;

public class Customer {
	private String name;
	private int age;
	private Account acc;
	private Address addr;
    
	public Customer(String name, int age, Account acc, Address addr) {
		System.out.println("Four Param Constructor called in Customers");
		this.name = name;
		this.age = age;
		this.acc = acc;
		this.addr = addr;
	}
	public Customer(Account acc, Address addr) {
		System.out.println("Two Param Constructor called in Customers");
		this.acc = acc;
		this.addr = addr;
	}

	public void display() {
		System.out.println("Customer name:" + name);
		System.out.println("Customer age:" + age);
		System.out.println("AcctId:" + acc.getAcctId());
		System.out.println("Balance:" + acc.getBalance());
		System.out.println("HouseNo:" + addr.getHouseNo());
		System.out.println("City:" + addr.getCity());
	}

}

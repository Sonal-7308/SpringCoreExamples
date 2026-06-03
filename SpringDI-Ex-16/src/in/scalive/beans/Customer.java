package in.scalive.beans;

public class Customer {
    private String name;
    private Account acct;
    public Customer() {
    	System.out.println("Customer bean created...");
    }
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Account getAcct() {
		return acct;
	}
	public void setAcct(Account acct) {
		System.out.println("Account injected in customer");
		this.acct = acct;
	}
    
}

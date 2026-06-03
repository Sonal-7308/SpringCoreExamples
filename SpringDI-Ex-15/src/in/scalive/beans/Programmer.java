package in.scalive.beans;

public class Programmer {
    private String name;
    private Computer cmp;
	public Programmer() {
		System.out.println("Programmer bean created...");
	}
    
	

	public Computer getCmp() {
		return cmp;
	}



	public void setCmp(Computer cmp) {
		System.out.println("Computer inected in Programmer");
		this.cmp = cmp;
	}
	public String getName() {
		return name;
	}

	public void setName(String name) {
		System.out.println("setName called...");
		this.name = name;
	}
    public void writeCode() {
    	cmp.start();
    	System.out.println("Programmer writing code");
    }
    
}

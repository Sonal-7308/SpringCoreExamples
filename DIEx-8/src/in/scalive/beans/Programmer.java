package in.scalive.beans;

public class Programmer  {
	private Computer cp;
	public Programmer(Computer cp) {
		this.cp=cp;
	}
	public void setCp(Computer cp) {
		this.cp=cp;
	}
	public void writeCode() {
		
	    boolean res=cp.start();
	    if(res) {
	    	System.out.println("Coding starts");
	    }else {
	    	System.out.println("LapTop not started. Could not code");
	    }
	}

}

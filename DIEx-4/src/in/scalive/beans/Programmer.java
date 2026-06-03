package in.scalive.beans;

public class Programmer  {
	private LapTop lp;
	public Programmer(LapTop lp) {
		this.lp=lp;
	}
	public void writeCode() {
		
	    boolean res=lp.start();
	    if(res) {
	    	System.out.println("Coding starts");
	    }else {
	    	System.out.println("LapTop not started. Could not code");
	    }
	}

}

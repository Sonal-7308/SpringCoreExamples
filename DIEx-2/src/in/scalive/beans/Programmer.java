package in.scalive.beans;

public class Programmer  {
	private LapTop lp;
	public void writeCode() {
		lp=new LapTop();
	    boolean res=lp.start();
	    if(res) {
	    	System.out.println("Coding starts");
	    }else {
	    	System.out.println("LapTop not started. Could not code");
	    }
	}

}

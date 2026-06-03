package in.scalive.beans;

public class Programmer extends LapTop {
	public void writeCode() {
	    boolean res=super.start();
	    if(res) {
	    	System.out.println("Coding starts");
	    }else {
	    	System.out.println("LapTop not started. Could not code");
	    }
	}

}

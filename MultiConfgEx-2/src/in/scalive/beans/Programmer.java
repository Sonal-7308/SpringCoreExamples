package in.scalive.beans;

public class Programmer {
	private String name;
	private LapTop lp;

	public Programmer() {
		System.out.println("Programmer bean created...");
	}

	public LapTop getLp() {
		return lp;
	}

	public void setLp(LapTop lp) {
		System.out.println("LapTop injected in programmer");
		this.lp = lp;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		System.out.println("setName called...");
		this.name = name;
	}
    public void writeCode() {
    	boolean res=lp.start();
    	if(res) {
    		System.out.println("Coding started...");
    	}
    }
}

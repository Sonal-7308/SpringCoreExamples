package in.scalive.beans;

public class Engine {
    private int hp;

	public int getHp() {
		return hp;
	}

	public void setHp(int hp) {
		this.hp = hp;
		System.out.println("hp injected in Engine");
	}
    
}

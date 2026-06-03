package in.scalive.beans;

public class Car {
	private String model;
	private Engine engine;
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
		System.out.println("model injected in Car");
	}
	public Engine getEngine() {
		return engine;
	}
	public void setEngine(Engine engine) {
		this.engine = engine;
		System.out.println("engine injected in Car");
	}
	public String getCarInfo() {
		return "Model:"+model+",hp:"+engine.getHp();
	}

}

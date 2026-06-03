package in.scalive.beans;

public class Car {
    private Engine engine;
    private MusicPlayer musicSystem;
	public Car(Engine engine) {
		System.out.println("Engine bean injected in Car");
		this.engine = engine;
	}
	public MusicPlayer getMusicSystem() {
		return musicSystem;
	}
	public void setMusicSystem(MusicPlayer musicSystem) {
		System.out.println("MusicPlayer bean injected in Car");
		this.musicSystem = musicSystem;
	}
	public void drive() {
		engine.start();
		System.out.println("Car is getting driven...");
		if(musicSystem!=null) {
			musicSystem.play();
		}else {
			System.out.println("No music system installed");
		}
	}
    
}

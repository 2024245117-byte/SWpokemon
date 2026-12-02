package GameCharacter;

public class GameCharacter {
	private String name;
	
	//constructor
	public GameCharacter() {
		name = "Jiwoo";
	}
	
	public GameCharacter(String name) {
		this.name = name;
	}
	
	//getter and setter
	public void setName(String newName) {
		name = newName;
	}
	
	public String getName() {
		return name;
	}
}

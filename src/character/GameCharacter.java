package character;

public class GameCharacter {
	private String name;
	
	//constructor
	public GameCharacter() {
		name = "Jiwoo";
	}
	
	public GameCharacter(String name) {
		this.name = name;
	}
	
	public void printStatus() {
		System.out.println("**** 포켓몬 정보 ****");
		System.out.println("이름 : " + name);
	}
	
	//getter and setter
	public void setName(String newName) {
		name = newName;
	}
	
	public String getName() {
		return name;
	}
}

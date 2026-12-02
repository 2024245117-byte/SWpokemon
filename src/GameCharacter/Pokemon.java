package GameCharacter;

abstract class Pokemon extends GameCharacter {
	private int HP;
	private int level;
	private Player trainer;
	
	//constructor
	public Pokemon(String name) {
		super(name);
		HP = 30;
		level = 1;
		trainer = null;
	}
	
	//method
	abstract public void printStatus();
	abstract public void useSkill();
	
	public boolean isFainted() {
		return HP <= 0;
	}
	
	//getter and setter
	public void setHP(int newHP) {
		HP = newHP;
	}
	
	public int getHP() {
		return HP;
	}
	
	public void setLevel(int newLevel) {
		level = newLevel;
	}
	
	public int getLevel() {
		return level;
	}
	
	public void setTrainer(Player newTrainer) {
		trainer = newTrainer;
	}
	
	public Player getTrainer() {
		return trainer;
	}
}

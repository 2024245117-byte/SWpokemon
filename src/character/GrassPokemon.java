package character;

public class GrassPokemon extends Pokemon {
	public GrassPokemon() {
		super();
	}
	
	public GrassPokemon(String name) {
		super(name);
	}
	
	public void useSkill(Pokemon wild) {
		if (wild.getType().equals("Fire")) {
			if (wild.getHP() - 2 < 0) {
				wild.setHP(0);
			}
			else {
				wild.setHP(wild.getHP() - 2);
			}
		}
		
		else if (wild.getType().equals("Grass")) {
			if (wild.getHP() - 5 < 0) {
				wild.setHP(0);
			}
			else {
				wild.setHP(wild.getHP() - 5);
			}
		}
		
		else {
			if (wild.getHP() - 10 < 0) {
				wild.setHP(0);
			}
			else {
				wild.setHP(wild.getHP() - 10);
		
			}
		}
	}
	
	public String getType() {
		return "Grass";
	}
}

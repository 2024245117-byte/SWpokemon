package character;

public class FirePokemon extends Pokemon {
	
	private String pokemonType = "Fire";
	
	public FirePokemon() {
		super();
	}
	
	public FirePokemon(String name) {
		super(name);
	}
	
	
	public void useSkill(Pokemon wild) {
		if (wild.getType().equals("Fire")) {
			if (wild.getHP() - 5 < 0) {
				wild.setHP(0);
			}
			else {
				wild.setHP(wild.getHP() - 5);
			}
		}
		
		else if (wild.getType().equals("Grass")) {
			if (wild.getHP() - 10 < 0) {
				wild.setHP(0);
			}
			else {
				wild.setHP(wild.getHP() - 10);
			}
		}
		
		else {
			if (wild.getHP() - 2 < 0) {
				wild.setHP(0);
			}
			else {
				wild.setHP(wild.getHP() - 2);
		
			}
		}
	}
	
	public String getType() {
		return "Fire";
	}
}

package character;
import java.util.*;

public class Player extends GameCharacter {
	private List<Pokemon> pokemonList = new ArrayList<>();
	private int potionCount;
	
	//constructor
	public Player()
	{
		super();
		potionCount = 10;
	}
	
	public Player(String name) {
		super(name);
		potionCount = 10;
	}
	
	//method
	public boolean catchPokemon(Pokemon catchPokemon) {
		if (catchPokemon.getHP() < catchPokemon.getMaxHP() / 2) {
			pokemonList.add(catchPokemon);
			return true;
		}
		
		else {
			return false;
		}
	}
	
	public void addPokemon(Pokemon myPokemon) {
		pokemonList.add(myPokemon);
	}
	
	public void heal(Pokemon healToPokemon) {
		if (healToPokemon.getHP() + 15 < healToPokemon.getMaxHP()) {
			healToPokemon.setHP(healToPokemon.getHP() + 15);
		}
		else {
			healToPokemon.setHP(healToPokemon.getMaxHP());
		}
		
	}
	
	public void fullyHeal(Pokemon healToPokemon) {
			healToPokemon.setHP(healToPokemon.getMaxHP());
	}
		
	
	public void showPokemon() {
		System.out.println("**** 보유 포켓몬 ****");
		
		int number = 1;
		for (Pokemon pokemon : pokemonList) {
			System.out.println(number + ". " + pokemon.getName());
			number ++;
		}
		System.out.println();
	}
	
	//getter and setter
	public void setPokemonList(List<Pokemon> newList) {
		pokemonList = newList;
	}
	
	public List<Pokemon> getPokemonList(){
		return pokemonList;
	}
	
	public void setPotionCount(int newCount) {
		potionCount = newCount;
	}
	
	public int getPotionCount() {
		return potionCount;
	}
}

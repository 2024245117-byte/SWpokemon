package GameCharacter;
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
	public boolean getcha(Pokemon catchPokemon) {
		//구현 예정!!!!!!!!
		return true;
	}
	
	public void heal(Pokemon healToPokemon) {
		System.out.println("**** Healing the pokemon ****");
		System.out.println(healToPokemon.getName() + "'s HP: " + healToPokemon.getHP()
		+ " -> " + healToPokemon.getHP() + 15);
		System.out.println(healToPokemon.getName() + " has recoverd!");
		healToPokemon.setHP(healToPokemon.getHP() + 15);
	}
	
	public void showPokemon() {
		System.out.println("**** My pokemon ****");
		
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

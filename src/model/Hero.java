package model;
import java.util.*;
public class Hero {
	
		private String heroId;
		private String heroName;
		private HeroType herotype;
		private int attack;
		private int defence;
		private ArrayList<Equipment> equipments;
		
		public Hero(String heroId, String heroName, HeroType herotype, int attack, int defence) {
			this.heroId = heroId;
			this.heroName = heroName;
			this.herotype = herotype;
			this.attack = attack;
			this.defence = defence;
			
			this.equipments = new ArrayList<>();
		}
		
		public String getHeroName() {
			return heroName;
		}
		public HeroType getHeroType() {
			return herotype;
		}
		public String getHeroId(){
			return heroId;
		}
		public int getAttack(){
			return attack;
		}
		public int getDefence(){
			return defence;
		}
		public ArrayList<Equipment> getEquipments(){
			return equipments;
		}
		public void addEquipment(Equipment equipment){
			equipments.add(equipment);
		}
}

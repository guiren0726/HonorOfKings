package model;
import java.util.*;
public class Player extends Person{
		
			private int level;
			private double winRate;
			private ArrayList<Hero> heroes;
			
			public Player(String id, String name, String password, int level, double winRate) {
				super(id, name, password);
				this.level = level;
				this.winRate = winRate;
				this.heroes = new ArrayList<>(); 
			}
}

package service;
import java.util.*;
import model.*;
public class GameDataManager {
		 
			private ArrayList<Player> players;
			private ArrayList<Hero> heroes;
			private ArrayList<Team> teams;
			private ArrayList<Equipment> equipments;
			private ArrayList<MatchRecord> matchRecords;
			private ArrayList<Admin> admins;
			public GameDataManager() {
				players = new ArrayList<>();
				heroes = new ArrayList<>();
				teams = new ArrayList<>();
				equipments = new ArrayList<>();
				matchRecords = new ArrayList<>();
				admins = new ArrayList<>();
				
			}
			public ArrayList<Player> getPlayers(){
				return players;
			}
			public ArrayList<Hero> getHeroes(){
				return heroes;
			}
			public ArrayList<Team> getTeams(){
				return teams;
			}
			public ArrayList<Equipment> getEquipments(){
				return equipments;
			}
			public ArrayList<MatchRecord> getMatchRecords(){
				return matchRecords;
			}
			public ArrayList<Admin> getAdmins(){
				return admins;
			}
}

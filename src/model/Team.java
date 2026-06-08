package model;
import java.util.*;
public class Team {
			
	
			private String teamId;
			private String teamName;
			private ArrayList<Player> players;
			
			public Team(String teamId, String teamName ) {
				this.teamId = teamId;
				this.teamName = teamName;
				this.players = new ArrayList<>();
			}
			
			public String getTeamName() {
				return teamName;
			}
			public String getTeamId(){
				return teamId;
			}
			public ArrayList<Player> getPlayers(){
				return players;
			}
}

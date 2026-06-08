package model;
import java.util.*;
public class MatchRecord {
	
			private String matchId;
			private String opponent;
			private String result;
			
			private String date;
			private ArrayList<Hero> participants;
			public MatchRecord(String matchId, String opponent, String result, String date) {
				this.matchId = matchId;
				this.opponent = opponent;
				this.result = result;
				this.date = date;
				this.participants = new ArrayList<>();
			}
			public String getMatchId(){
				return matchId;
			}
			public String getOpponent(){
				return opponent;
			}
			public String getDate(){
				return date;
			}
			public ArrayList<Hero> getParticipants(){
				return participants;
			}
			public void addParticipants(Hero hero){
				participants.add(hero);
			}
			
			public String getResult() {
				return result;
			}

}

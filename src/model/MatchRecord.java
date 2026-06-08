package model;

public class MatchRecord {
	
			private String matchId;
			private String opponent;
			private String result;
			
			public MatchRecord(String matchId, String opponent, String result) {
				this.matchId = matchId;
				this.opponent = opponent;
				this.result = result;
			}
			
			public String getResult() {
				return result;
			}

}

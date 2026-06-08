package service;
import model.Player;
import java.util.*;

public class SearchService {
		
			private GameDataManager dataManager;
			
			public SearchService(GameDataManager dataManager) {
				this.dataManager = dataManager;
			}
			public Player findPlayerById(String id) {
				for (Player player : dataManager.getPlayers()) {
					if(player.getId().equals(id)) {
						return player;
					}
				}
				return null;
			}
}

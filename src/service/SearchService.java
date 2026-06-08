package service;

import model.Hero;
import model.Player;
import model.Team;

public class SearchService {

    private GameDataManager dataManager;

    public SearchService(GameDataManager dataManager) {
        this.dataManager = dataManager;
    }

    public Player findPlayerById(String id) {
        for (Player player : dataManager.getPlayers()) {
            if (player.getId().equals(id)) {
                return player;
            }
        }
        return null;
    }

    public Player findPlayerByName(String name) {
        for (Player player : dataManager.getPlayers()) {
            if (player.getName().equalsIgnoreCase(name)) {
                return player;
            }
        }
        return null;
    }

    public Hero findHeroByName(String name) {
        for (Hero hero : dataManager.getHeroes()) {
            if (hero.getHeroName().equalsIgnoreCase(name)) {
                return hero;
            }
        }
        return null;
    }

    public Team findTeamByName(String name) {
        for (Team team : dataManager.getTeams()) {
            if (team.getTeamName().equalsIgnoreCase(name)) {
                return team;
            }
        }
        return null;
    }
	public Hero findHeroById(String id){
			for(Hero hero : dataManager.getHeroes()){
				if(hero.getHeroId().equals(id)){
					return hero;
				}
			}
			return null;
	}
	public Team findTeamById(String id){
		for(Team team : dataManager.getTeams()){
			if(team.getTeamId().equals(id)){
				return team;
			}
		}
		return null;
	}
}
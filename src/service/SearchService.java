package service;

import java.util.Objects;
import model.Hero;
import model.Player;
import model.Team;

public class SearchService implements Searchable{

    private GameDataManager dataManager;

    public SearchService(GameDataManager dataManager) {
        this.dataManager = dataManager;
    }

    public Player findPlayerById(String id) {
        for (Player player : dataManager.getPlayers()) {
            if (Objects.equals(player.getId(), id)) {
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
				if(Objects.equals(hero.getHeroId(), id)){
					return hero;
				}
			}
			return null;
	}
	public Team findTeamById(String id){
		for(Team team : dataManager.getTeams()){
			if(Objects.equals(team.getTeamId(), id)){
				return team;
			}
		}
		return null;
	}
    @Override
public Object searchById(String id) {
    Player player = findPlayerById(id);
    if (player != null) {
        return player;
    }

    Hero hero = findHeroById(id);
    if (hero != null) {
        return hero;
    }

    Team team = findTeamById(id);
    if (team != null) {
        return team;
    }

    return null;
}
}
package Main;

import service.DataInitializer;
import service.GameDataManager;
import service.SearchService;
import model.Player;
import model.Team;

public class Main {

    public static void main(String[] args) {

        GameDataManager dataManager = new GameDataManager();

        DataInitializer.initialize(dataManager);

        System.out.println("=== Data Initialization Complete ===");
        System.out.println("Players: " + dataManager.getPlayers().size());
        System.out.println("Heroes: " + dataManager.getHeroes().size());
        System.out.println("Teams: " + dataManager.getTeams().size());
        System.out.println("Equipment: " + dataManager.getEquipments().size());
        System.out.println("MatchRecords: " + dataManager.getMatchRecords().size());

        SearchService searchService = new SearchService(dataManager);

        System.out.println("\n=== Test: Team Overview ===");

        Team team = searchService.findTeamByName("银河战舰");
        if (team != null) {
            team.displayTeamOverview();
        }

        Team team2 = searchService.findTeamById("T002");
        if (team2 != null) {
            team2.displayTeamOverview();
        }

        Team team3 = searchService.findTeamById("T003");
        if (team3 != null) {
            team3.displayTeamOverview();
        }

        System.out.println("\n=== Test: Player Search (from previous) ===");
        Player found = searchService.findPlayerByName("梦泪");
        if (found != null) {
            System.out.println("Found player: " + found.getName()
                    + " | Level: " + found.getLevel()
                    + " | WinRate: " + found.getWinRate()
                    + " | Heroes owned: " + found.getHeroes().size());
        }
    }
}
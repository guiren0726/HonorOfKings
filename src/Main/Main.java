package Main;

import service.DataInitializer;
import service.GameDataManager;
import service.SearchService;
import model.Player;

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
        Player found = searchService.findPlayerByName("梦泪");
        if (found != null) {
            System.out.println("\nFound player: " + found.getName()
                    + " | Level: " + found.getLevel()
                    + " | WinRate: " + found.getWinRate()
                    + " | Heroes owned: " + found.getHeroes().size());
        }
    }
}
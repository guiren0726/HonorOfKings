package Main;

import java.util.Scanner;
import service.DataInitializer;
import service.GameDataManager;
import service.SearchService;
import service.RankingService;
import model.*;

public class Main {

    private static GameDataManager dataManager;
    private static SearchService searchService;
    private static RankingService rankingService;
    private static Scanner scanner;

    public static void main(String[] args) {

        dataManager = new GameDataManager();
        DataInitializer.initialize(dataManager);

        searchService = new SearchService(dataManager);
        rankingService = new RankingService(dataManager);
        scanner = new Scanner(System.in);

        System.out.println("=== Honor of Kings IMS ===");
        System.out.println("Players: " + dataManager.getPlayers().size()
                + " | Heroes: " + dataManager.getHeroes().size()
                + " | Teams: " + dataManager.getTeams().size()
                + " | Equipment: " + dataManager.getEquipments().size()
                + " | MatchRecords: " + dataManager.getMatchRecords().size());
        System.out.println();

        while (true) {
            showMenu();
            int choice = readChoice();

            switch (choice) {
                case 1 -> findPlayerByName();
                case 2 -> findHeroByName();
                case 3 -> showTeamOverview();
                case 4 -> showTopPlayer();
                case 5 -> showAllMatchRecords();
                case 0 -> {
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid option. Please enter 0-5.");
            }

            System.out.println();
        }
    }

    private static void showMenu() {
        System.out.println("===== Menu =====");
        System.out.println("1) Find player by name");
        System.out.println("2) Find hero and show details");
        System.out.println("3) Show team overview");
        System.out.println("4) Show top player by win rate");
        System.out.println("5) Show all match records");
        System.out.println("0) Exit");
        System.out.print("Your choice: ");
    }

    private static int readChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // === Menu 1: Find player by name (SearchService.findPlayerByName) ===
    private static void findPlayerByName() {
        System.out.print("Enter player name: ");
        String name = scanner.nextLine();
        Player player = searchService.findPlayerByName(name);

        if (player == null) {
            System.out.println("Player not found: " + name);
            return;
        }

        System.out.println("--- Player Info ---");
        System.out.println("ID: " + player.getId());
        System.out.println("Name: " + player.getName());
        System.out.println("Level: " + player.getLevel());
        System.out.println("Win Rate: " + player.getWinRate() + "%");
        System.out.println("Heroes owned: " + player.getHeroes().size());
        for (Hero h : player.getHeroes()) {
            System.out.println("  - " + h.getHeroName() + " (" + h.getHeroType() + ")");
        }
    }

    // === Menu 2: Find hero by name (SearchService.findHeroByName) ===
    private static void findHeroByName() {
        System.out.print("Enter hero name: ");
        String name = scanner.nextLine();
        Hero hero = searchService.findHeroByName(name);

        if (hero == null) {
            System.out.println("Hero not found: " + name);
            return;
        }

        System.out.println("--- Hero Details ---");
        System.out.println("ID: " + hero.getHeroId());
        System.out.println("Name: " + hero.getHeroName());
        System.out.println("Type: " + hero.getHeroType());
        System.out.println("Attack: " + hero.getAttack());
        System.out.println("Defence: " + hero.getDefence());
        System.out.println("Equipment (" + hero.getEquipments().size() + "):");
        for (Equipment eq : hero.getEquipments()) {
            System.out.println("  - " + eq.getEquipmentName()
                    + " (ATK+" + eq.getAttackBonus()
                    + " | DEF+" + eq.getDefenceBonus() + ")");
        }
    }

    // === Menu 3: Team overview (SearchService.findTeamByName + Team.displayTeamOverview) ===
    private static void showTeamOverview() {
        System.out.print("Enter team name: ");
        String name = scanner.nextLine();
        Team team = searchService.findTeamByName(name);

        if (team == null) {
            System.out.println("Team not found: " + name);
            return;
        }

        team.displayTeamOverview();
    }

    // === Menu 4: Top player by win rate (RankingService.getTopPlayerByWinRate) ===
    private static void showTopPlayer() {
        Player top = rankingService.getTopPlayerByWinRate();

        if (top == null) {
            System.out.println("No player data available.");
            return;
        }

        System.out.println("--- Top Player by Win Rate ---");
        System.out.println("Name: " + top.getName());
        System.out.println("Level: " + top.getLevel());
        System.out.println("Win Rate: " + top.getWinRate() + "%");

        System.out.println("\n--- Full Ranking ---");
        for (Player p : rankingService.getPlayersSortedByWinRate()) {
            System.out.println("  " + p.getName() + " | Level: " + p.getLevel()
                    + " | WinRate: " + p.getWinRate() + "%");
        }
    }

    // === Menu 5: Show all match records (GameDataManager.getMatchRecords) ===
    private static void showAllMatchRecords() {
        System.out.println("--- Match Records (" + dataManager.getMatchRecords().size() + ") ---");
        for (MatchRecord mr : dataManager.getMatchRecords()) {
            System.out.println("[" + mr.getMatchId() + "] "
                    + mr.getOpponent() + " | "
                    + mr.getResult() + " | "
                    + mr.getDate());

            System.out.print("  Heroes: ");
            for (int i = 0; i < mr.getParticipants().size(); i++) {
                System.out.print(mr.getParticipants().get(i).getHeroName());
                if (i < mr.getParticipants().size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
    }
}
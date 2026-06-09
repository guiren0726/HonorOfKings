package model;
import java.util.*;

public class Team {

    private String teamId;
    private String teamName;
    private ArrayList<Player> players;

    public Team(String teamId, String teamName) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.players = new ArrayList<>();
    }

    public String getTeamId() {
        return teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    public double getAverageLevel() {

        if(players.isEmpty()) {
            return 0;
        }

        int total = 0;

        for(Player player : players) {
            total += player.getLevel();
        }

        return (double) total / players.size();
    }

    public double getAverageWinRate() {

        if(players.isEmpty()) {
            return 0;
        }

        double total = 0;

        for(Player player : players) {
            total += player.getWinRate();
        }

        return total / players.size();
    }

    public Player getTopPlayer() {

        if(players.isEmpty()) {
            return null;
        }

        Player top = players.get(0);

        for(Player player : players) {

            if(player.getWinRate() > top.getWinRate()) {
                top = player;
            }
        }

        return top;
    }

    public int getTotalPlayers() {
        return players.size();
    }

    public void displayTeamOverview() {

        System.out.println("========== Team Overview ==========");
        System.out.println("Team Name: " + teamName);
        System.out.println("Team ID: " + teamId);
        System.out.println("Total Players: " + getTotalPlayers());
        System.out.println("Average Level: " + String.format("%.1f", getAverageLevel()));
        System.out.println("Average Win Rate: " + String.format("%.1f%%", getAverageWinRate()));

        System.out.println("--- Members ---");
        for (Player player : players) {
            System.out.println("  " + player.getName()
                    + " | Level: " + player.getLevel()
                    + " | WinRate: " + player.getWinRate() + "%");
        }

        Player top = getTopPlayer();
        if (top != null) {
            System.out.println("--- Top Player ---");
            System.out.println("  " + top.getName()
                    + " | Level: " + top.getLevel()
                    + " | WinRate: " + top.getWinRate() + "%");
        }

        System.out.println("===================================");
    }
}
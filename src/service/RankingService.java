package service;

import java.util.*;
import model.Player;

public class RankingService {

    private GameDataManager dataManager;

    public RankingService(GameDataManager dataManager) {
        this.dataManager = dataManager;
    }

    public Player getTopPlayerByWinRate() {

        if (dataManager.getPlayers().isEmpty()) {
            return null;
        }

        Player top = dataManager.getPlayers().get(0);

        for (Player player : dataManager.getPlayers()) {
            if (player.getWinRate() > top.getWinRate()) {
                top = player;
            }
        }

        return top;
    }

    public ArrayList<Player> getPlayersSortedByWinRate() {

        ArrayList<Player> sortedPlayers =
                new ArrayList<>(dataManager.getPlayers());

        for (int i = 0; i < sortedPlayers.size(); i++) {
            for (int j = i + 1; j < sortedPlayers.size(); j++) {
                if (sortedPlayers.get(j).getWinRate()
                        > sortedPlayers.get(i).getWinRate()) {

                    Player temp = sortedPlayers.get(i);
                    sortedPlayers.set(i, sortedPlayers.get(j));
                    sortedPlayers.set(j, temp);
                }
            }
        }

        return sortedPlayers;
    }
}
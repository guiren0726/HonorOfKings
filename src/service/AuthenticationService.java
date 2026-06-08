package service;

import model.Admin;
import model.Person;
import model.Player;

public class AuthenticationService {

    private GameDataManager dataManager;

    public AuthenticationService(GameDataManager dataManager) {
        this.dataManager = dataManager;
    }

    public Person login(String id, String password) {

        for (Player player : dataManager.getPlayers()) {
            if (player.getId().equals(id)
                    && player.getPassword().equals(password)) {
                return player;
            }
        }

        for (Admin admin : dataManager.getAdmins()) {
            if (admin.getId().equals(id)
                    && admin.getPassword().equals(password)) {
                return admin;
            }
        }

        return null;
    }
}
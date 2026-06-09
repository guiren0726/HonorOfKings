package service;

import java.util.Objects;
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
            if (Objects.equals(player.getId(), id)
                    && Objects.equals(player.getPassword(), password)) {
                return player;
            }
        }

        for (Admin admin : dataManager.getAdmins()) {
            if (Objects.equals(admin.getId(), id)
                    && Objects.equals(admin.getPassword(), password)) {
                return admin;
            }
        }

        return null;
    }
}
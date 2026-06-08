package Main;

import model.Admin;
import model.Person;
import model.Player;
import service.AuthenticationService;
import service.GameDataManager;
import service.SearchService;
public class Main {

    public static void main(String[] args) {

        GameDataManager dataManager = new GameDataManager();

        Player p1 = new Player(
                "LinJiawang",
                "Li Xin",
                "123456",
                50,
                75.5
        );

        dataManager.getPlayers().add(p1);

        System.out.println("Player count: " +
                dataManager.getPlayers().size());

        SearchService searchService =
                new SearchService(dataManager);

        Player result =
                searchService.findPlayerByName("Li Xin");

        if (result != null) {
            System.out.println("Found player:");
            System.out.println(result.getName());
            System.out.println(result.getId());
            System.out.println(result.getLevel());
            System.out.println(result.getWinRate());
        } else {
            System.out.println("Player not found");
        }
         Admin admin = new Admin(
        "A001",
        "SystemAdmin",
        "admin123"
    );
    dataManager.getAdmins().add(admin);
    AuthenticationService auth = new AuthenticationService(dataManager);
    Person user = auth.login("A001", "admin123");

    if(user!=null){
        System.out.println(user.getName());
    }
    }
   
}
package Main;
import model.Player;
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
			SearchService searchService = new SearchService(dataManager);
			Player result = searchService.findPlayerById("LinJiawang");
			
			System.out.println(result.getName());
	}

}

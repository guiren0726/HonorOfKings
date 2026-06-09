package service;

import java.util.*;
import model.*;

public class DataInitializer {

    public static void initialize(GameDataManager dataManager) {

        initEquipment(dataManager);

        initHeroes(dataManager);

        initPlayers(dataManager);

        initTeams(dataManager);

        initMatchRecords(dataManager);
    }

    // ===== 20 Equipment =====
    private static void initEquipment(GameDataManager dm) {

        String[][] eqData = {
            {"E01", "无尽战刃", "120", "0"},
            {"E02", "破军", "180", "0"},
            {"E03", "泣血之刃", "100", "0"},
            {"E04", "宗师之力", "80", "0"},
            {"E05", "碎星锤", "80", "0"},
            {"E06", "制裁之刃", "100", "0"},
            {"E07", "暗影战斧", "85", "0"},
            {"E08", "破魔刀", "100", "50"},
            {"E09", "红莲斗篷", "0", "240"},
            {"E10", "不祥征兆", "0", "270"},
            {"E11", "反伤刺甲", "40", "420"},
            {"E12", "魔女斗篷", "0", "360"},
            {"E13", "极寒风暴", "0", "360"},
            {"E14", "霸者重装", "0", "200"},
            {"E15", "贤者的庇护", "0", "0"},
            {"E16", "回响之杖", "240", "0"},
            {"E17", "博学者之怒", "400", "0"},
            {"E18", "虚无法杖", "240", "0"},
            {"E19", "噬神之书", "180", "0"},
            {"E20", "辉月", "160", "0"}
        };

        for (int i = 0; i < eqData.length; i++) {
            String id = eqData[i][0];
            String name = eqData[i][1];
            int atk = Integer.parseInt(eqData[i][2]);
            int def = Integer.parseInt(eqData[i][3]);
            dm.getEquipments().add(new Equipment(id, name, atk, def));
        }
    }

    // ===== 15 Heroes =====
    private static void initHeroes(GameDataManager dm) {

        Object[][] heroData = {
            {"H01", "李白", HeroType.ASSASSIN, 200, 80},
            {"H02", "韩信", HeroType.ASSASSIN, 210, 70},
            {"H03", "赵云", HeroType.FIGHTER, 180, 120},
            {"H04", "关羽", HeroType.FIGHTER, 190, 110},
            {"H05", "貂蝉", HeroType.MAGE, 220, 60},
            {"H06", "诸葛亮", HeroType.MAGE, 230, 50},
            {"H07", "后羿", HeroType.MARKSMAN, 190, 70},
            {"H08", "鲁班七号", HeroType.MARKSMAN, 200, 60},
            {"H09", "廉颇", HeroType.TANK, 80, 250},
            {"H10", "程咬金", HeroType.TANK, 90, 240},
            {"H11", "蔡文姬", HeroType.SUPPORT, 60, 100},
            {"H12", "大乔", HeroType.SUPPORT, 70, 90},
            {"H13", "花木兰", HeroType.FIGHTER, 185, 115},
            {"H14", "孙悟空", HeroType.ASSASSIN, 215, 75},
            {"H15", "王昭君", HeroType.MAGE, 225, 55}
        };

        for (int i = 0; i < heroData.length; i++) {
            String id = (String) heroData[i][0];
            String name = (String) heroData[i][1];
            HeroType type = (HeroType) heroData[i][2];
            int atk = (int) heroData[i][3];
            int def = (int) heroData[i][4];
            dm.getHeroes().add(new Hero(id, name, type, atk, def));
        }

        // equip heroes with compatible equipment
        ArrayList<Equipment> eqList = dm.getEquipments();

        // ASSASSIN heroes: E01-E07 (physical attack items)
        equipHero(dm, "H01", eqList, 0, 1, 2, 4, 6);
        equipHero(dm, "H02", eqList, 0, 1, 3, 4, 6);
        equipHero(dm, "H14", eqList, 0, 1, 2, 5, 7);

        // FIGHTER heroes: E01-E11 (mixed)
        equipHero(dm, "H03", eqList, 0, 3, 6, 9, 11);
        equipHero(dm, "H04", eqList, 1, 4, 8, 10, 12);
        equipHero(dm, "H13", eqList, 0, 2, 6, 9, 11);

        // MAGE heroes: E16-E20 (magic items)
        equipHero(dm, "H05", eqList, 15, 16, 17, 18, 19);
        equipHero(dm, "H06", eqList, 15, 16, 17, 18, 19);
        equipHero(dm, "H15", eqList, 16, 17, 18, 19, 15);

        // MARKSMAN heroes: E01-E07 (physical)
        equipHero(dm, "H07", eqList, 0, 2, 3, 4, 6);
        equipHero(dm, "H08", eqList, 0, 2, 3, 5, 7);

        // TANK heroes: E09-E15 (defense)
        equipHero(dm, "H09", eqList, 8, 9, 10, 11, 14);
        equipHero(dm, "H10", eqList, 8, 10, 12, 13, 14);

        // SUPPORT heroes: E12-E19 (mix of def and magic)
        equipHero(dm, "H11", eqList, 11, 12, 14, 18, 19);
        equipHero(dm, "H12", eqList, 11, 13, 14, 16, 19);
    }

    private static void equipHero(GameDataManager dm, String heroId,
            ArrayList<Equipment> eqList, int... indices) {
        Hero hero = null;
        for (Hero h : dm.getHeroes()) {
            if (h.getHeroId().equals(heroId)) {
                hero = h;
                break;
            }
        }
        if (hero == null) return;

        for (int idx : indices) {
            if (idx >= 0 && idx < eqList.size()) {
                hero.addEquipment(eqList.get(idx));
            }
        }
    }

    // ===== 10 Players =====
    private static void initPlayers(GameDataManager dm) {

        Object[][] playerData = {
            {"P001", "梦泪", "pass001", 50, 85.5},
            {"P002", "飞牛", "pass002", 48, 82.3},
            {"P003", "久诚", "pass003", 47, 80.1},
            {"P004", "刺痛", "pass004", 40, 75.6},
            {"P005", "猫神", "pass005", 42, 78.2},
            {"P006", "无痕", "pass006", 38, 72.8},
            {"P007", "虔诚", "pass007", 30, 68.5},
            {"P008", "初晨", "pass008", 32, 65.9},
            {"P009", "一诺", "pass009", 28, 62.3},
            {"P010", "暖阳", "pass010", 35, 70.4}
        };

        for (int i = 0; i < playerData.length; i++) {
            String id = (String) playerData[i][0];
            String name = (String) playerData[i][1];
            String pwd = (String) playerData[i][2];
            int lv = (int) playerData[i][3];
            double wr = (double) playerData[i][4];
            dm.getPlayers().add(new Player(id, name, pwd, lv, wr));
        }

        // assign 3 heroes per player
        ArrayList<Hero> heroes = dm.getHeroes();
        String[][] playerHeroIds = {
            {"H01", "H05", "H14"},
            {"H02", "H03", "H13"},
            {"H06", "H15", "H05"},
            {"H07", "H08", "H01"},
            {"H11", "H12", "H06"},
            {"H09", "H10", "H03"},
            {"H04", "H13", "H14"},
            {"H08", "H07", "H02"},
            {"H15", "H05", "H11"},
            {"H01", "H14", "H10"}
        };

        for (int i = 0; i < dm.getPlayers().size(); i++) {
            Player p = dm.getPlayers().get(i);
            String[] heroIds = playerHeroIds[i];
            for (String hid : heroIds) {
                for (Hero h : heroes) {
                    if (h.getHeroId().equals(hid)) {
                        p.addHero(h);
                        break;
                    }
                }
            }
        }
    }

    // ===== 3 Teams =====
    private static void initTeams(GameDataManager dm) {

        ArrayList<Player> players = dm.getPlayers();

        // Team 1: 银河战舰
        Team team1 = new Team("T001", "银河战舰");
        team1.addPlayer(players.get(0));
        team1.addPlayer(players.get(1));
        team1.addPlayer(players.get(2));
        team1.addPlayer(players.get(3));
        team1.addPlayer(players.get(4));
        dm.getTeams().add(team1);

        // Team 2: 复仇者联盟
        Team team2 = new Team("T002", "复仇者联盟");
        team2.addPlayer(players.get(5));
        team2.addPlayer(players.get(6));
        team2.addPlayer(players.get(7));
        team2.addPlayer(players.get(8));
        team2.addPlayer(players.get(9));
        dm.getTeams().add(team2);

        // Team 3: 星光战队 (overlapping players)
        Team team3 = new Team("T003", "星光战队");
        team3.addPlayer(players.get(0));
        team3.addPlayer(players.get(2));
        team3.addPlayer(players.get(4));
        team3.addPlayer(players.get(6));
        team3.addPlayer(players.get(8));
        dm.getTeams().add(team3);
    }

    // ===== 10 MatchRecords =====
    private static void initMatchRecords(GameDataManager dm) {

        String[][] matchData = {
            {"M001", "复仇者联盟", "Win", "2026-05-10"},
            {"M002", "星光战队", "Loss", "2026-05-12"},
            {"M003", "银河战舰", "Win", "2026-05-15"},
            {"M004", "复仇者联盟", "Win", "2026-05-18"},
            {"M005", "星光战队", "Loss", "2026-05-20"},
            {"M006", "银河战舰", "Loss", "2026-05-22"},
            {"M007", "复仇者联盟", "Win", "2026-05-25"},
            {"M008", "星光战队", "Win", "2026-05-28"},
            {"M009", "银河战舰", "Loss", "2026-06-01"},
            {"M010", "复仇者联盟", "Win", "2026-06-03"}
        };

        ArrayList<Hero> heroes = dm.getHeroes();

        for (int i = 0; i < matchData.length; i++) {
            String mid = matchData[i][0];
            String opp = matchData[i][1];
            String res = matchData[i][2];
            String date = matchData[i][3];
            MatchRecord mr = new MatchRecord(mid, opp, res, date);

            // add 3 random heroes as participants
            int heroIdx1 = (i * 3) % heroes.size();
            int heroIdx2 = (i * 3 + 1) % heroes.size();
            int heroIdx3 = (i * 3 + 2) % heroes.size();
            mr.addParticipants(heroes.get(heroIdx1));
            mr.addParticipants(heroes.get(heroIdx2));
            mr.addParticipants(heroes.get(heroIdx3));

            dm.getMatchRecords().add(mr);
        }
    }
}

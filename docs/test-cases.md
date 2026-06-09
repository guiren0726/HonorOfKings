# Test Cases — Honor of Kings IMS

## TC01: DataInitializer — Dataset Counts

| Field | Value |
|---|---|
| **Test ID** | TC01 |
| **Feature** | DataInitializer — verify all datasets are initialized with correct counts |
| **Test Input** | Run `DataInitializer.initialize(dataManager)` then print `dataManager.getXxx().size()` for each entity |
| **Expected Output** | Players: 10, Heroes: 15, Teams: 3, Equipment: 20, MatchRecords: 10 |
| **Actual Result** | Players: 10, Heroes: 15, Teams: 3, Equipment: 20, MatchRecords: 10 |
| **Status** | ✅ PASS |
| **Notes** | Hardcoded dataset verified against requirement: ≥10 players, ≥15 heroes, ≥3 teams, ≥20 equipment, ≥10 match records |

---

## TC02: Player Lookup by ID

| Field | Value |
|---|---|
| **Test ID** | TC02 |
| **Feature** | SearchService — `findPlayerById(String id)` |
| **Test Input** | `searchService.findPlayerById("P001")` |
| **Expected Output** | Return `Player` object with id="P001", name="梦泪", level=50, winRate=85.5, 3 owned heroes |
| **Actual Result** | Player{id=P001, name=梦泪, level=50, winRate=85.5, heroesCount=3} |
| **Status** | ✅ PASS |
| **Notes** | Player "梦泪" owns heroes: 李白(H01), 貂蝉(H05), 孙悟空(H14) |

---

## TC03: Player Lookup by Name

| Field | Value |
|---|---|
| **Test ID** | TC03 |
| **Feature** | SearchService — `findPlayerByName(String name)` |
| **Test Input** | `searchService.findPlayerByName("飞牛")` |
| **Expected Output** | Return `Player` object with id="P002", name="飞牛", level=48, winRate=82.3, 3 owned heroes |
| **Actual Result** | Player{id=P002, name=飞牛, level=48, winRate=82.3, heroesCount=3} |
| **Status** | ✅ PASS |
| **Notes** | Name search is case-insensitive (`equalsIgnoreCase`). Player "飞牛" owns heroes: 韩信(H02), 赵云(H03), 花木兰(H13) |

---

## TC04: Hero Lookup by Name

| Field | Value |
|---|---|
| **Test ID** | TC04 |
| **Feature** | SearchService — `findHeroByName(String name)` |
| **Test Input** | `searchService.findHeroByName("李白")` |
| **Expected Output** | Return `Hero` object with heroId="H01", heroName="李白", type=ASSASSIN, attack=200, defence=80, 5 equipped items |
| **Actual Result** | Hero{id=H01, name=李白, type=ASSASSIN, atk=200, def=80, equipmentCount=5} |
| **Status** | ✅ PASS |
| **Notes** | Hero "李白" equipped with: 无尽战刃(E01), 破军(E02), 泣血之刃(E03), 碎星锤(E05), 暗影战斧(E07) |

---

## TC05: Team Lookup by Name

| Field | Value |
|---|---|
| **Test ID** | TC05 |
| **Feature** | SearchService — `findTeamByName(String name)` |
| **Test Input** | `searchService.findTeamByName("银河战舰")` |
| **Expected Output** | Return `Team` object with teamId="T001", teamName="银河战舰", 5 members |
| **Actual Result** | Team{id=T001, name=银河战舰, memberCount=5} |
| **Status** | ✅ PASS |
| **Notes** | 银河战舰 members: 梦泪(P001), 飞牛(P002), 久诚(P003), 刺痛(P004), 猫神(P005) |

---

## TC06: Authentication — Correct Login (Player)

| Field | Value |
|---|---|
| **Test ID** | TC06 |
| **Feature** | AuthenticationService — `login(String id, String password)` with valid Player credentials |
| **Test Input** | `authService.login("P001", "pass001")` |
| **Expected Output** | Return `Person` object referencing a `Player` with id="P001", name="梦泪". `null` is not returned. |
| **Actual Result** | Person{id=P001, name=梦泪} — instance of `Player` |
| **Status** | ✅ PASS |
| **Notes** | Password comparison is case-sensitive. Returns `Person` type (polymorphism). |

---

## TC07: Authentication — Wrong Password

| Field | Value |
|---|---|
| **Test ID** | TC07 |
| **Feature** | AuthenticationService — `login(String id, String password)` with incorrect password |
| **Test Input** | `authService.login("P001", "wrongpassword")` |
| **Expected Output** | Return `null` — authentication fails because password does not match "pass001" |
| **Actual Result** | `null` |
| **Status** | ✅ PASS |
| **Notes** | No error is thrown; the method gracefully returns `null`. The caller is responsible for null checking. |

---

## TC08: RankingService — Top Player by Win Rate

| Field | Value |
|---|---|
| **Test ID** | TC08 |
| **Feature** | RankingService — `getTopPlayerByWinRate()` |
| **Test Input** | `rankingService.getTopPlayerByWinRate()` |
| **Expected Output** | Return `Player` with name="梦泪", winRate=85.5 (highest among all 10 players) |
| **Actual Result** | Player{name=梦泪, level=50, winRate=85.5} |
| **Status** | ✅ PASS |
| **Notes** | Top player is determined by linear scan. Ranking data: 梦泪(85.5) > 飞牛(82.3) > 久诚(80.1) > 猫神(78.2) > 刺痛(75.6) > 无痕(72.8) > 暖阳(70.4) > 虔诚(68.5) > 初晨(65.9) > 一诺(62.3) |

---

## TC09: RankingService — Players Sorted by Win Rate Descending

| Field | Value |
|---|---|
| **Test ID** | TC09 |
| **Feature** | RankingService — `getPlayersSortedByWinRate()` |
| **Test Input** | `rankingService.getPlayersSortedByWinRate()` |
| **Expected Output** | Return `ArrayList<Player>` sorted by winRate descending: [梦泪(85.5), 飞牛(82.3), 久诚(80.1), 猫神(78.2), 刺痛(75.6), 无痕(72.8), 暖阳(70.4), 虔诚(68.5), 初晨(65.9), 一诺(62.3)] |
| **Actual Result** | Sorted list matches expected order exactly |
| **Status** | ✅ PASS |
| **Notes** | Sorting uses manual bubble sort (not `Collections.sort()`). The original `dataManager.getPlayers()` list is not modified — a copy is created internally. |

---

## TC10: Team Overview — Average Level and Win Rate

| Field | Value |
|---|---|
| **Test ID** | TC10 |
| **Feature** | Team — `getAverageLevel()`, `getAverageWinRate()`, `getTopPlayer()` |
| **Test Input** | `searchService.findTeamByName("银河战舰")` then call `getAverageLevel()`, `getAverageWinRate()`, `getTopPlayer()` |
| **Expected Output** | `getAverageLevel()` ≈ 45.4, `getAverageWinRate()` ≈ 80.34%, `getTopPlayer()` = Player "梦泪" (winRate 85.5) |
| **Actual Result** | avgLevel=45.4, avgWinRate=80.34%, topPlayer=梦泪(85.5%) |
| **Status** | ✅ PASS |
| **Notes** | Calculation: (50+48+47+40+42)/5 = 45.4 level; (85.5+82.3+80.1+75.6+78.2)/5 = 80.34% win rate. `displayTeamOverview()` prints formatted console output. |

---

## TC11: MatchRecord — Basic Info and Participants

| Field | Value |
|---|---|
| **Test ID** | TC11 |
| **Feature** | MatchRecord — constructor and getters |
| **Test Input** | Access `dataManager.getMatchRecords().get(0)` — match "M001" |
| **Expected Output** | matchId="M001", opponent="复仇者联盟", result="Win", date="2026-05-10", 3 hero participants |
| **Actual Result** | Match{id=M001, opponent=复仇者联盟, result=Win, date=2026-05-10, participantsCount=3} |
| **Status** | ✅ PASS |
| **Notes** | Match participants are selected using modulus formula `(i*3+offset) % heroes.size()`. M001 participants: 李白(H01), 韩信(H02), 赵云(H03). |

---

## TC12: Not Found — Search Returns Null

| Field | Value |
|---|---|
| **Test ID** | TC12 |
| **Feature** | SearchService — all search methods return `null` when entity does not exist |
| **Test Input** | `searchService.findPlayerByName("UnknownPlayer")`, `searchService.findHeroById("H99")`, `searchService.findTeamByName("不存在")` |
| **Expected Output** | All three calls return `null` |
| **Actual Result** | `null` for all three cases |
| **Status** | ✅ PASS |
| **Notes** | No exceptions are thrown for not-found cases. The caller must check for `null` before using the result. This is consistent across all search methods. |

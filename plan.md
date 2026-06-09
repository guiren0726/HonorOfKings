# Plan — AI-Assisted Honor of Kings Information Management System

## 1. Project Goal

An interactive console-based Java application that manages players, heroes, equipment, teams, and match records for *Honor of Kings*. The system supports search, ranking, team overview, hero details, equipment statistics, match history, data management (CRUD), and role-based authentication (Admin/Player).

**Users:**
- **Admin** — can create, modify, and delete all data.
- **Player** — can view public data and edit their own basic information.

---

## 2. Requirement Analysis

| # | Feature | Status | Implementation Plan |
|---|---|---|---|
| F1 | Player Lookup (by ID / Name) | ✅ Done | `SearchService.findPlayerById()` / `findPlayerByName()`; display team, level, win rate, owned heroes, equipment |
| F2 | Team Overview | ✅ Done | `Team.getAverageLevel()`, `getAverageWinRate()`, `getTopPlayer()`, `displayTeamOverview()` |
| F3 | Hero Details | ❌ Pending | New method in `SearchService` + display class; show type, base stats, compatible equipment, owning players |
| F4 | Equipment Statistics | ❌ Pending | Rank equipment by usage count (how many heroes equip it); show attack/defence sorted lists |
| F5 | Match History | ❌ Pending | `MatchHistoryService.getLastNMatches(player/team, n)`; display opponent, result, date, heroes picked |
| F6 | Leaderboard | ⚠️ Partial | `RankingService.getPlayersSortedByWinRate()` exists; needs integration with menu, level sorting, tie-handling |
| F7 | Data Management (CRUD) | ❌ Pending | `AdminService` with add/edit/delete Player, Hero, Equipment, Team, MatchRecord |
| F8 | Authentication | ⚠️ Partial | `AuthenticationService.login()` exists; needs menu loop, logout, role-based authorization |
| F9 | Interactive Menu System | ❌ Pending | `Main.java` — Scanner-based loop with role-dependent menu options |
| F10 | Data Persistence (File I/O) | ❌ Pending | `FileStorageService` — save/load data as CSV or text files |
| F11 | Exception Handling | ❌ Pending | Wrap user input with try-catch; validate IDs, NumberFormat, null references |
| F12 | Initial Dataset | ✅ Done | 20 equipment, 15 heroes, 10 players, 3 teams, 10 match records (hardcoded in DataInitializer) |

---

## 3. Java Concepts Used

| Concept | Where Used | Status |
|---|---|---|
| **Inheritance** | `Person` (abstract) → `Player`, `Admin` | ✅ |
| **Association** | `Player` owns `List<Hero>`; `Hero` owns `List<Equipment>` | ✅ |
| **Aggregation** | `Team` contains `List<Player>` | ✅ |
| **Interface** | `Searchable` — `searchById(String)` method contract | ⚠️ Defined but not implemented by `SearchService` |
| **Polymorphism** | `AuthenticationService.login()` returns `Person` (Player or Admin) | ⚠️ Present but limited |
| **Collections** | `ArrayList<Player>`, `ArrayList<Hero>`, `ArrayList<Equipment>`, `ArrayList<Team>`, `ArrayList<MatchRecord>`, `ArrayList<Admin>` | ✅ |
| **Enums** | `HeroType` (ASSASSIN, MAGE, TANK, MARKSMAN, SUPPORT, FIGHTER) | ✅ |
| **Exception Handling** | Input validation, null checks, parse errors, file I/O errors | ❌ Pending |
| **File I/O** | Save/load via CSV or text files | ❌ Pending |

---

## 4. Class Design

### Model Layer (`src/model/`)

| Class | Responsibility |
|---|---|
| `Person` (abstract) | Base class with `id`, `name`, `password` and getters/setters |
| `Player extends Person` | Adds `level`, `winRate`, `List<Hero>` |
| `Admin extends Person` | No extra fields (inherits all) |
| `Hero` | Attributes: `heroId`, `heroName`, `HeroType`, `attack`, `defence`, `List<Equipment>` |
| `Equipment` | Attributes: `equipmentId`, `equipmentName`, `attackBonus`, `defenceBonus` |
| `Team` | Attributes: `teamId`, `teamName`, `List<Player>`; methods: `getAverageLevel()`, `getAverageWinRate()`, `getTopPlayer()`, `getTotalPlayers()` |
| `MatchRecord` | Attributes: `matchId`, `opponent`, `result`, `date`, `List<Hero> participants` |

### Service Layer (`src/service/`)

| Class | Responsibility |
|---|---|
| `GameDataManager` | Central data holder; holds `List` collections for all entities |
| `DataInitializer` | Static `initialize(GameDataManager)` to seed initial dataset |
| `SearchService` | Lookup by ID/Name for Player, Hero, Team |
| `AuthenticationService` | `login(id, password)` → `Person` or `null` |
| `RankingService` | `getTopPlayerByWinRate()`, `getPlayersSortedByWinRate()` |

### Planned Service Classes

| Class | Responsibility |
|---|---|
| `MatchHistoryService` | Retrieve last N matches for a player/team |
| `AdminService` | CRUD operations for all entity types |
| `FileStorageService` | Save/load data from files |
| `MenuHandler` | Console menu loop, role-based routing |
| `InputHelper` | Input validation helpers |

---

## 5. UML Draft

```
╔══════════════════╗       ╔══════════════════╗
║    Person        ║       ║   Searchable     ║ (interface)
║  -id: String     ║       ║  +searchById()   ║
║  -name: String   ║       ╚══════════════════╝
║  -password:String║                ▲
╚══════════════════╝                │ implements (planned)
        ▲                           │
        │ extends           ╔════════════════════╗
        │                   ║   SearchService    ║
╔═══════════╗══════╗       ╠════════════════════╣
║  Player   ║ Admin║       ║ -dataManager       ║
╠═══════════╣      ║       ║ +findPlayer*()     ║
║ -level    ║      ║       ║ +findHero*()       ║
║ -winRate  ║      ║       ║ +findTeam*()       ║
║ -heroes[] ║      ║       ╚════════════════════╝
╚═══════╤═══╝══════╝
        │ owns (0..*)
        ▼
╔══════════════════╗       ╔════════════════════╗
║      Hero        ║       ║ AuthenticService  ║
╠══════════════════╣       ╠════════════════════╣
║ -heroId          ║       ║ -dataManager       ║
║ -heroName        ║       ║ +login() → Person  ║
║ -heroType:enum   ║       ╚════════════════════╝
║ -attack          ║               
║ -defence         ║       ╔════════════════════╗
║ -equipments[]    ║       ║  RankingService    ║
╚══════╤═══════════╝       ╠════════════════════╣
       │ uses (0..*)       ║ +getTopByWinRate() ║
       ▼                   ║ +getSortedByWin()  ║
╔══════════════════╗       ╚════════════════════╝
║   Equipment      ║
╠══════════════════╣       ╔════════════════════╗
║ -equipmentId     ║       ║ GameDataManager   ║
║ -equipmentName   ║       ╠════════════════════╣
║ -attackBonus     ║       ║ +players[]         ║
║ -defenceBonus    ║       ║ +heroes[]          ║
╚══════════════════╝       ║ +teams[]           ║
                           ║ +equipments[]      ║
╔══════════════════╗       ║ +matchRecords[]    ║
║      Team        ║       ║ +admins[]          ║
╠══════════════════╣       ╚════════════════════╝
║ -teamId          ║
║ -teamName        ║       ╔════════════════════╗
║ -players[]       ║       ║  DataInitializer   ║
║ +avgLevel()      ║       ╠════════════════════╣
║ +avgWinRate()    ║       ║ +initialize()      ║
║ +getTopPlayer()  ║       ╚════════════════════╝
╚══════════════════╝
       │ contains (0..*)
       ▼
╔══════════════════╗
║    Player        ║
╚══════════════════╝

╔══════════════════════╗
║    MatchRecord        ║
╠══════════════════════╣
║ -matchId              ║
║ -opponent             ║
║ -result               ║
║ -date                 ║
║ -participants: Hero[] ║
╚══════════════════════╝
```

---

## 6. Data Design

### Initial Dataset (hardcoded in `DataInitializer.java`)

| Entity | Count | Details |
|---|---|---|
| Equipment | 20 | IDs E01–E20; physical (E01–E07), mixed (E08–E15), magic (E16–E20) |
| Heroes | 15 | IDs H01–H15; 6 types; each with attack/defence stats |
| Players | 10 | IDs P001–P010; real player names; level 28–50; win rate 62.3%–85.5% |
| Teams | 3 | T001 (银河战舰), T002 (复仇者联盟), T003 (星光战队) — overlapping rosters |
| Match Records | 10 | IDs M001–M010; opponents, result (Win/Loss), dates (May–June 2026) |

### Storage Strategy

- **Phase 1 (current):** Hardcoded in `DataInitializer` — loaded into memory at startup.
- **Phase 2 (planned):** CSV/text file persistence via `FileStorageService`. Data saved on exit, loaded on startup. Admin CRUD operations persist changes to files.

---

## 7. AI Usage Plan

### Agent Roles

| Agent Role | Scope of Assistance | Tool |
|---|---|---|
| **Architect Agent** | Class design, UML suggestions, module planning, requirement gap analysis | Claude / OpenCode |
| **Implementation Agent** | Generate selected Java methods, DataInitializer, Team Overview, menu system, service classes | Claude / OpenCode |
| **Review Agent** | Bug finding, code review (OOP/encapsulation/null safety), test case suggestions | Claude / OpenCode |
| **Documentation Agent** | Help structure plan.md, prompts.md, agent-log.md, README, test-cases.md | Claude / OpenCode |

### Boundaries

- AI may generate code snippets, but every line must be understood before committing.
- AI will **not** make commits or push code.
- AI will **not** make design decisions without human approval.
- All AI suggestions are logged in `ai/prompts.md` with accept/modify/reject decisions.

---

## 8. Prompt Strategy

### Prompt Quality Principles

1. **Be specific** — specify class names, method signatures, existing context.
2. **Set boundaries** — "Do not rewrite unrelated code", "Explain edge cases".
3. **Verify outputs** — compile and run before accepting; question suspicious logic.
4. **Iterate** — if result is wrong, provide feedback and refine the prompt.

### Example Prompt Templates

```
Design prompt:
  "Suggest a class design for a Java OOP Honor of Kings IMS.
   Include inheritance, interfaces, collections, and class responsibilities.
   Do not write full code."

Implementation prompt:
  "Implement only the [method name] method using the existing
   [ClassA, ClassB] classes below. Explain assumptions and edge cases."

Review prompt:
  "Review this Java class for OOP design, encapsulation, collection usage,
   and potential null pointer bugs. Give specific line comments."
```

---

## 9. Development Timeline

| Stage | Task | Estimated Effort | Status |
|---|---|---|---|
| **Stage 1** | Read requirements, create repo, write initial plan.md | 1h | ✅ Done |
| **Stage 2** | Architect Agent review; revise design manually | 1h | ✅ Done |
| **Stage 3** | Implement model classes + DataInitializer + basic Main.java | 2h | ✅ Done |
| **Stage 4** | Implement SearchService + RankingService + AuthenticationService | 2h | ✅ Done |
| **Stage 5** | Implement interactive menu system + login/logout flow | 3h | ❌ Pending |
| **Stage 6** | Implement Hero Details + Equipment Statistics | 2h | ❌ Pending |
| **Stage 7** | Implement Match History + Admin CRUD | 3h | ❌ Pending |
| **Stage 8** | Implement File I/O persistence + Exception Handling | 3h | ❌ Pending |
| **Stage 9** | Review Agent pass; fix bugs found; fill test-cases.md | 1h | ❌ Pending |
| **Stage 10** | Fill reflection.md; generate git-history.txt; final polish | 1h | ❌ Pending |
| **Stage 11** | Fill README.md; final check against submission checklist | 1h | ❌ Pending |

---

## 10. Testing Plan

Test cases will be documented in `docs/test-cases.md`. Each test includes: test ID, function, input, expected output, actual output, pass/fail, and bug notes.

### Planned Test Cases (≥10)

| ID | Function | Input | Expected |
|---|---|---|---|
| TC01 | Player Lookup by ID | "P001" | Display 梦泪, level 50, winRate 85.5%, 3 heroes |
| TC02 | Player Lookup by Name | "飞牛" | Display player info + owned heroes |
| TC03 | Player Lookup — not found | "INVALID" | Return null; menu shows "not found" message |
| TC04 | Team Overview by Name | "银河战舰" | Display 5 members, avg level, avg win rate, top player |
| TC05 | Hero Details | "李白" | Display ASSASSIN, atk 200, def 80, compatible equipment list |
| TC06 | Equipment Statistics | (no input) | Display equipment ranked by usage count descending |
| TC07 | Match History (player) | "P001", n=3 | Last 3 matches with opponent, result, date, heroes |
| TC08 | Leaderboard by win rate | (no input) | Top 10 players sorted by win rate descending |
| TC09 | Authentication — valid Admin | id="admin", pw="admin123" | Return Admin object; menu switches to admin mode |
| TC10 | Authentication — wrong password | id="P001", pw="wrong" | Return null; login fails |
| TC11 | Data Management — add Hero | Hero details | Hero appears in hero list; persisted to file |
| TC12 | Data Management — delete Player | "P010" | Player removed; associated team updated |
| TC13 | File I/O — save and reload | (trigger save, restart) | All data identical to before save |

---

## 11. Risk Analysis

| Risk | Likelihood | Impact | Mitigation |
|---|---|---|---|
| **plan.md incomplete at submission** | Medium | High (−2 marks) | Fill now; review before final commit |
| **reflection.md empty at submission** | Medium | High (−2 marks) | Answer 10 questions in Stage 10 |
| **test-cases.md empty at submission** | Medium | Medium (−1 mark) | Write ≥10 cases during/after implementation |
| **git-history.txt missing** | Low | Medium (−0.5–1 mark) | Generate at end before final commit |
| **File I/O incomplete** | Medium | Medium (−1 mark on design) | Start early in Stage 8; CSV is straightforward |
| **Menu system buggy** | Low | High (program unusable) | Test all menu paths; add input validation |
| **NullPointerException in services** | High | Medium | Add `Objects.equals()` and null guards (Review Agent found this) |
| **AI-generated code not understood** | Low | High (viva risk) | Read every line before committing; comment unclear sections |

---

## 12. Final Reflection Placeholder

*(To be completed in Stage 10 after all features are implemented.)*

Required answers (from coursework §6.4):
1. Which AI tools or models did you use?
2. Which prompt was the most useful? Why?
3. Which AI-generated suggestion was wrong, incomplete, or misleading?
4. How did you check whether AI-generated code was correct?
5. What bugs did you fix yourself instead of asking AI to fix?
6. What Java concept did you understand better after using AI?
7. What Java concept are you still unsure about?
8. Did AI make the project easier, harder, or both? Explain.
9. Which parts of the final project were mainly written by you?
10. Which parts were mainly generated or heavily assisted by AI?

---

## Appendix: Submission Checklist

- [ ] Java code compiles and runs
- [ ] 7 required classes present
- [ ] Initial dataset (20/15/10/3/10) loaded
- [ ] Interactive menu system working
- [ ] Player Lookup (ID + Name)
- [ ] Team Overview (avg level, win rate, top player)
- [ ] Hero Details (type, stats, equipment, owners)
- [ ] Equipment Statistics (usage ranking)
- [ ] Match History (last N matches)
- [ ] Leaderboard (by win rate / level)
- [ ] Data Management (CRUD for Admin)
- [ ] Authentication (login/logout, role-based menu)
- [ ] Exception Handling (input validation, null safety)
- [ ] File I/O (save/load CSV)
- [ ] `plan.md` complete
- [ ] `ai/prompts.md` (≥8 prompts with decisions)
- [ ] `ai/agent-log.md` (≥3 agent roles)
- [ ] `ai/reflection.md` (all 10 questions answered)
- [ ] `docs/test-cases.md` (≥10 test cases)
- [ ] `README.md` complete
- [ ] `git-history.txt` included
- [ ] ≥12 Git commits with role prefixes
- [ ] UML diagram included

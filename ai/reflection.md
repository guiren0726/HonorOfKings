# Reflection — AI-Assisted Honor of Kings IMS

## 1. Which AI tools or models did you use?

I used **OpenCode (opencode.ai)** as the primary AI coding assistant throughout this project. OpenCode supports multiple sub-agent roles (explore, general), which allowed me to switch between Architect, Implementation, and Review personas within the same tool. The underlying model was DeepSeek accessed via OpenCode's inference backend.

For PDF extraction of the coursework requirements, I used a local Node.js script with the `pdf-parse` library to convert `temp_req.pdf` into readable text.

## 2. Which prompt was the most useful? Why?

The most useful prompt was **Prompt 01 — Architect Analysis** (`7a72d79`). I asked the Architect Agent to review my existing Java prototype against the full coursework requirements without modifying any code. The response gave me a structured gap analysis that directly shaped my entire development backlog:

- It confirmed which model classes I already had (Person, Player, Admin, Hero, Equipment, Team, MatchRecord) and which concepts were adequate (inheritance, enums, basic encapsulation).
- It listed every missing requirement in priority order — interfaces, exception handling, file I/O, menu system, full dataset initialization, ranking, authentication, and documentation.

This single prompt saved me hours of manually cross-referencing the 18-page PDF against my code. Every subsequent commit — from DataInitializer to Team Overview to the AuthenticationService — was planned based on the gaps it identified.

## 3. Which AI-generated suggestion was wrong, incomplete, or misleading?

The AI's suggestion for **DataInitializer** was functionally correct but structurally fragile. When I asked the Implementation Agent to seed equipment and assign them to heroes, it used **hardcoded array indices** like `equipHero(dm, "H01", eqList, 0, 1, 2, 4, 6)` — where the integers 0,1,2,4,6 refer to positions in the `eqData` array.

This works, but if anyone adds or removes an equipment item at the beginning of the array, every index shifts and the assignments silently break. The AI did not warn about this fragility or suggest using equipment IDs instead of indices. I accepted it for now because the dataset is static and time was limited, but the Review Agent later flagged this as a medium-severity maintainability issue (`DataInitializer.java:90-114`).

Additionally, the AI's initial suggestion for `SearchService` used `player.getId().equals(id)` without null guards. The Review Agent later caught this as a high-severity NPE risk — if `getId()` returns `null`, the code throws a `NullPointerException`. I should have caught this myself, but the AI's default pattern was unsafe.

## 4. How did you check whether AI-generated code was correct?

I used three verification methods:

1. **Compile check** — Every AI-generated file was compiled with `javac` before committing. If it didn't compile, I either fixed the issue myself or fed the error back to the AI.

2. **Manual run** — `Main.java` was updated to call new services after each addition. For example, after DataInitializer was generated, I ran the program and verified the counts (20 equipment, 15 heroes, 10 players, 3 teams, 10 matches). After Team Overview, I verified the console output for all three teams.

3. **Review Agent pass** — After the main implementation phase, I asked the Review Agent to audit `Team.java`, `SearchService.java`, `AuthenticationService.java`, and `DataInitializer.java` specifically for OOP design, encapsulation, and potential bugs. This caught the NPE issue, the plaintext password concern, and the exposed mutable collection problem.

I did not write automated JUnit tests, which is a limitation. Verification was entirely manual and compile-based.

## 5. What bugs did you fix yourself instead of asking AI to fix?

I fixed several issues without AI assistance:

- **Inconsistent indentation in SearchService** — The last two methods (`findHeroById`, `findTeamById`) had mixed tabs and spaces from copy-paste. I normalized the formatting manually.
- **Main.java test stubs** — After adding AuthenticationService and RankingService, Main.java still only tested team overview and player search. I manually added test calls for the new services but decided not to commit a full menu system yet.
- **Agent-log date alignment** — The Git commit dates (2026-06-08 and 2026-06-09) didn't match the actual development flow. I adjusted the log entries to reflect real dates.
- **rank typo** — The commit message `9add642` reads "[Human] implement ranking srevice by win rate" with a typo ("srevice"). I left this unfixed in Git history as evidence of human error, but I noted it for the reflection.
- **Prompt record formatting** — The initial prompts.md had inconsistent date formats and missing fields. I restructured it after the Review Agent pass to match the coursework template exactly.

## 6. Which Java concept did you understand better after using AI?

**Polymorphism through abstract classes and interface references.**

Before this project, I understood polymorphism in theory but rarely used it in practice. When the AI generated `AuthenticationService.login()` returning `Person` (the abstract superclass), it clicked: a single method can return `Player` or `Admin` objects, and the caller doesn't need to know which subclass it gets.

More concretely, when I manually wrote the ranking logic in `RankingService.getPlayersSortedByWinRate()`, I used a manual bubble sort instead of `Collections.sort()`. The AI's code for DataInitializer used `Object[][]` arrays that required casting — and when I compared that to the type-safe `List<Hero>` approach in SearchService, I understood why programming to interfaces (`List<X>` instead of `ArrayList<X>`) matters for maintainability.

The Review Agent's finding about returning raw `ArrayList` references also reinforced my understanding of **encapsulation** — I now see that `return players` exposes the internal list to mutation, and `return Collections.unmodifiableList(players)` is the correct pattern.

## 7. Which Java concept are you still unsure about?

**File I/O and exception handling design patterns.**

I know how to use `BufferedReader` and `FileWriter` individually, but I'm not confident about designing a clean `FileStorageService` that:

- Serializes/deserializes six different entity types from a single file (or multiple files)
- Handles partial write failures without corrupting data
- Integrates with the existing `GameDataManager` without tight coupling
- Throws meaningful custom exceptions (e.g., `DataLoadException`, `DataSaveException`)

The coursework requires file I/O for full marks (section 3.2 and 10.4), but I haven't implemented it yet. I understand the mechanics but I'm unsure about the architecture. I plan to use CSV format with one file per entity type, but I need the Review Agent to check my design before committing.

I'm also unsure about **when to use checked vs unchecked exceptions** in a console application. `IOException` is checked, which forces handling, but for a simple coursework project, catching `Exception` broadly might be acceptable even though it's not best practice.

## 8. Did AI make the project easier, harder, or both? Explain.

**Both.**

**Easier because:**
- The Architect Agent saved me from re-reading the 18-page PDF multiple times. The gap analysis was clear and actionable.
- DataInitializer and Team Overview were generated in minutes. Writing 20 equipment items, 15 heroes with equipment assignments, and 10 players with hero picks by hand would have taken much longer.
- The Review Agent found issues I would have missed, especially the NPE risks in SearchService and AuthenticationService. Having a second "pair programmer" catch these before submission is valuable.

**Harder because:**
- I spent significant time **verifying** AI output. Every generated method had to be read, compiled, run, and checked for correctness. The DataInitializer's hardcoded indices looked correct at first glance but are fragile.
- I had to **structure prompts carefully** to avoid getting irrelevant or overly complex code. Weak prompts produced weak results (e.g., "implement search" once generated a full GUI suggestion that I had to discard).
- **Documenting AI usage** added overhead. Every prompt, decision, and agent interaction had to be logged in prompts.md, agent-log.md, and now reflection.md. Without the coursework requirement, I would not have kept this level of detail.
- The NPE bug from prompt 3.3 shows that **AI makes the same mistakes I do** — it does not inherently write safer code. I cannot trust it; I must verify.

Overall, AI accelerated the **implementation** phase (writing code) but added work to the **verification and documentation** phases. For a coursework context, this is a good trade-off because the documentation is assessed. For a real project, I would want stronger automated testing to reduce the verification burden.

## 9. Which parts of the final project were mainly written by you?

The following parts were **primarily my own code**, with minimal AI assistance:

| File | My Contribution |
|---|---|
| `SearchService.java` | I wrote the initial `findPlayerById` and `findPlayerByName` methods manually. The AI later added `findHeroByName`, `findTeamByName`, `findHeroById`, `findTeamById` based on my existing pattern. |
| `AuthenticationService.java` | Entirely my own implementation. The login loop logic with Player-first-then-Admin iteration was my design. |
| `RankingService.java` | I wrote the manual bubble sort and the `getTopPlayerByWinRate` linear scan myself. The coursework required demonstrating understanding of sorting, so I intentionally avoided `Collections.sort()`. |
| `RankingService` bug fix | The AI initially suggested using `Collections.sort()` with a Comparator. I rejected that and wrote the manual sort to meet the learning outcome. |
| Match record model improvements | `7a8fd90` — I added `date` and `participants` fields to `MatchRecord.java` and the `getResult()` method myself. |
| Git commit structure | I manually managed all commits with role prefixes and meaningful messages. |
| `prompts.md` and `agent-log.md` | I structured these files according to the coursework template. The AI helped draft content for specific entries, but the format, decisions, and commit references were mine. |

## 10. Which parts were mainly generated or heavily assisted by AI?

| File | AI Role |
|---|---|
| `DataInitializer.java` | Nearly 100% AI-generated. I provided the data (equipment names, hero stats, player names) and the AI structured them into `String[][]` / `Object[][]` arrays with the loop logic. I manually reviewed and verified every count (20, 15, 10, 3, 10). |
| `Team.java` — overview methods | The `getAverageLevel()`, `getAverageWinRate()`, `getTopPlayer()`, `getTotalPlayers()`, and `displayTeamOverview()` methods were AI-generated as a batch. I wrote the earlier `addPlayer()` and `getPlayers()` myself. |
| `prompts.md` entries | Prompts 01 (Architect analysis), 06 (DataInitializer), and 07 (Team Overview) were based on actual AI conversations. The AI helped format the entries. |
| `agent-log.md` | The architect and implementation agent entries were drafted collaboratively — I provided the facts, the AI suggested concise wording. |
| Code Review (this session) | The Review Agent's analysis of Team.java, SearchService.java, AuthenticationService.java, and DataInitializer.java was entirely AI-generated. I reviewed the findings and decided which to accept, modify, or dismiss. |
| `plan.md` | The AI helped structure the 12 required sections based on the PDF specification. I filled in the project-specific content (class names, commit hashes, completion status, risk assessments). |
| `reflection.md` (this file) | The AI helped organize the reflection around the coursework's 10 questions. The experiences, decisions, and examples are my own. |

---

**Summary:** The project was a genuine human-AI collaboration. Data-intensive boilerplate (DataInitializer, Team Overview display, documentation formatting) was AI-assisted. Core logic (search, authentication, ranking, sorting, data modeling) was human-written. The Review Agent provided a valuable quality check that caught issues I would have missed. The most important lesson: **AI accelerates but does not replace understanding**. Every line of AI-generated code had to be verified, and the concepts it used (polymorphism, encapsulation, exception safety) are things I must know independently to pass assessment.

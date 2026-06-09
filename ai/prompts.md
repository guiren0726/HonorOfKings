# Prompts Log

## Prompt 01 — Architect Analysis

- **Date:** 2026-06-08
- **Prompt:** 请审查我当前 Honor of Kings Java IMS 项目结构，指出它和课程要求相比已经满足什么、缺少什么、哪些 Java OOP 设计需要改进。不要修改代码，只做分析。
- **AI Response Summary:** The Architect Agent reviewed the current Java prototype. It confirmed existing model classes (Person, Player, Admin, Hero, Equipment, Team, MatchRecord, HeroType) and partial use of inheritance, encapsulation, ArrayList, and enums. Identified missing requirements: interface usage, exception handling, file I/O, menu system, full dataset initialization, team overview, hero details, equipment statistics, match history, leaderboard, data management, and authentication.
- **Human Decision:** Partially accepted. Keep the existing prototype; add missing requirements incrementally without rewriting.
- **Related Commit:** `7a72d79` — [AI-Architect] review prototype against coursework requirements

---

## Prompt 02 — SearchService (Hero & Team by Name)

- **Date:** 2026-06-08
- **Prompt:** SearchService 现在可以按 ID 和 Name 查找 Player 和 Hero。请添加按名称查找 Team 的方法，以及按 ID 查找 Hero 和 Team 的方法。保持一致的命名风格。
- **AI Response Summary:** Added `findTeamByName(String name)`, `findHeroById(String id)`, and `findTeamById(String id)` to SearchService. Each uses linear search with `equalsIgnoreCase` for name lookups and `equals` for ID lookups. Return `null` if not found.
- **Human Decision:** Accepted. All three methods added successfully.
- **Related Commit:** `66d9a91` — [Human] add hero and team search methods

---

## Prompt 03 — SearchService (ID-based)

- **Date:** 2026-06-08
- **Prompt:** SearchService 中已经有按名称查找的方法了，但还缺少按 ID 查找的统一支持。请给 SearchService 添加 `findHeroById` 和 `findTeamById` 方法，让所有实体都能通过 ID 搜索。
- **AI Response Summary:** Added `findHeroById(String id)` and `findTeamById(String id)` using the same linear scan pattern. Followed existing code conventions (case-sensitive `equals` for ID comparison, return `null` on miss).
- **Human Decision:** Accepted.
- **Related Commit:** `3da78a8` — [Human] add id based search methods

---

## Prompt 04 — AuthenticationService

- **Date:** 2026-06-08
- **Prompt:** 请实现一个 AuthenticationService，能够通过 ID 和密码验证用户身份。用户可能是 Player 或 Admin。验证成功后返回对应的用户对象，失败返回 null。
- **AI Response Summary:** Implemented `AuthenticationService` with a `login(String id, String password)` method that iterates through all players first, then admins. Returns the matching `Person` (polymorphic return type via the `Person` parent class) or `null` if no match found. Uses plaintext `String.equals()` for password comparison.
- **Human Decision:** Accepted and committed.
- **Related Commit:** `da8fb79` — [Human] implement authentication service

---

## Prompt 05 — RankingService

- **Date:** 2026-06-08
- **Prompt:** 请实现一个 RankingService，能够按胜率对玩家进行排名。需要两个功能：(1) 获取胜率最高的玩家；(2) 获取按胜率降序排列的玩家列表。不要使用 Collections.sort，手动实现排序。
- **AI Response Summary:** Created `RankingService` with `getTopPlayerByWinRate()` (linear scan for max win rate) and `getPlayersSortedByWinRate()` (manual bubble selection sort copying the list first to avoid modifying the original). Returns `null` from `getTopPlayerByWinRate()` when player list is empty.
- **Human Decision:** Accepted. Ranking logic integrated into the service layer.
- **Related Commit:** `9add642` — [Human] implement ranking service by win rate

---

## Prompt 06 — DataInitializer

- **Date:** 2026-06-09
- **Prompt:** 请实现一个 DataInitializer 类，为 GameDataManager 填充完整的初始数据：20 件装备、15 个英雄（含装备分配）、10 个玩家（含英雄分配）、3 个队伍（成员可重叠）、10 条比赛记录（含参与英雄和日期）。所有数据基于王者荣耀真实内容。
- **AI Response Summary:** Implemented `DataInitializer` with static `initialize(GameDataManager)` method calling private helpers. Hardcoded data as `String[][]` / `Object[][]` arrays. `equipHero()` helper assigns equipment by array index ranges matching categories (ASSASSIN → physical items, MAGE → magic items, etc.). Hero IDs and indices are hardcoded. Players assigned 3 heroes each; match records use modulus-based random-like selection for participants.
- **Human Decision:** Accepted. Data initializer integrated into project bootstrap.
- **Related Commit:** `22fda8e` — [AI-Implementation] add data initializer

---

## Prompt 07 — Team Overview

- **Date:** 2026-06-09
- **Prompt:** 请在 Team.java 中实现队伍概览功能，要求显示：队伍名称、ID、总人数、平均等级、平均胜率、成员列表（每个成员的名称、等级、胜率）以及最佳玩家（胜率最高者）。
- **AI Response Summary:** Added `getAverageLevel()`, `getAverageWinRate()`, `getTopPlayer()`, `getTotalPlayers()` business methods, plus `displayTeamOverview()` which prints a formatted console output. `getTopPlayer()` returns `null` for empty teams. Average methods handle empty team edge case by returning 0.
- **Human Decision:** Accepted. Team overview usable from console menu.
- **Related Commit:** `3da4d00` — [AI-Implementation] implement team overview feature

---

## Prompt 08 — Code Review (Team, SearchService, AuthenticationService, DataInitializer)

- **Date:** 2026-06-09
- **Prompt:** 请审查 Team.java、SearchService.java、AuthenticationService.java、DataInitializer.java 四个文件。从 OOP 设计、封装性、命名规范、潜在 Bug、可维护性五个维度检查，不要修改代码，只输出 Review Findings、Suggested Improvements、Overall Assessment。
- **AI Response Summary:** Identified high-priority NPE risks from `player.getId().equals(id)` patterns in SearchService and AuthenticationService; plaintext password vulnerability in AuthenticationService; broken encapsulation from exposing raw `ArrayList` references; SRP violation in `displayTeamOverview()` (console I/O in model); hardcoded magic indices in DataInitializer; and minor style issues (ArrayList vs List typing, inconsistent indentation). Scored overall 6.5/10.
- **Human Decision:** Accepted the review findings as valid future improvement points. Major refactoring was postponed because the immediate priority was completing core coursework functionality, testing, and documentation.
- **Related Commit:** `4ea8ae4` — [AI-Review] update agent log documentation

---

## Prompt 09 — Git Workflow

- **Date:** 2026-06-09
- **Prompt:** 我们一直在使用 "git commit" 直接提交，但我想规范提交信息格式，方便后期生成 Changelog。以后每次提交应该采用什么格式？AI 和 Human 的提交如何区分？
- **AI Response Summary:** Recommended conventional commit format: `[Actor-Type] description` where Actor is `AI` or `Human` and Type reflects the category (e.g., `[AI-Architect]`, `[AI-Implementation]`, `[Human]`, `[AI-Review]`). Examples: `[AI-Implementation] add data initializer`, `[Human] implement authentication service`. Keep descriptions imperative and under 72 chars.
- **Human Decision:** Accepted and applied this naming convention in later commits.
- **Related Commit:** Applied across later AI and human commits.

---

## Prompt 10 — Documentation Structure

- **Date:** 2026-06-08
- **Prompt:** 项目已经有一些代码了，但缺少文档。请帮我规划一下项目文档应该包含哪些文件，放在什么位置，每个文件的作用是什么。
- **AI Response Summary:** Recommended creating an `ai/` directory with `requirements.md` (coursework spec mapping), `agent-log.md` (agent activity record), `prompts.md` (prompt-response history), `review.md` (code review archive); plus `plan.md` (development roadmap), `README.md` (project overview), and `docs/testing.md` (test documentation). Suggested using Markdown for all documentation.
- **Human Decision:** Accepted. Created initial documentation structure with `ai/` directory, `README.md`, and `plan.md`.
- **Related Commit:** `69221e9` — [Human] create project documentation structure

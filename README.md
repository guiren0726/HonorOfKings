# HonorOfKingsIMS

## Project Overview

HonorOfKingsIMS is a Java Object-Oriented Programming (OOP) coursework project that simulates an information management system for the game Honor of Kings.

The system manages players, heroes, equipment, teams, and match records. It demonstrates the use of inheritance, encapsulation, polymorphism, interfaces, collections, enums, and service-layer design.

---

## Features

### Implemented Features

- Player search by ID
- Player search by name
- Hero search by ID
- Hero search by name
- Team search by ID
- Team search by name
- Team overview
  - Average level
  - Average win rate
  - Top player
- Authentication service
- Ranking service
  - Highest win-rate player
  - Sorted player ranking list
- Initial dataset loading
  - 20 Equipment
  - 15 Heroes
  - 10 Players
  - 3 Teams
  - 10 Match Records

---

## Project Structure

```
src
├── Main
├── model
├── service
└── util

ai
├── prompts.md
├── agent-log.md
└── reflection.md

docs
└── test-cases.md
```

---

## Main Classes

### Model Layer

- Person (abstract)
- Player
- Admin
- Hero
- Equipment
- Team
- MatchRecord
- HeroType (enum)

### Service Layer

- GameDataManager
- DataInitializer
- SearchService
- AuthenticationService
- RankingService

---

## Technologies Used

- Java
- Object-Oriented Programming
- ArrayList Collections
- Git & GitHub
- OpenCode AI Assistant

---

## How to Run

1. Open the project in Eclipse or VS Code.
2. Compile the Java source files.
3. Run `Main.java`.
4. The system will load the initial dataset automatically.

---

## AI Assistance

AI tools were used for:
- Architecture review
- Dataset generation
- Team overview implementation
- Code review
- Documentation support

All AI interactions are recorded in:

- ai/prompts.md
- ai/agent-log.md
- ai/reflection.md

---

## Author

Coursework project for Java Object-Oriented Programming.
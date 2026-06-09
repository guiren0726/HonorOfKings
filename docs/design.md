# Design Notes

This project follows a layered Java OOP structure.

## Model Layer
The model package contains entity classes such as Person, Player, Admin, Hero, Equipment, Team, and MatchRecord.

## Service Layer
The service package contains logic classes such as SearchService, RankingService, AuthenticationService, and DataInitializer.

## OOP Concepts
- Inheritance: Player and Admin extend Person.
- Interface: SearchService implements Searchable.
- Aggregation: Team contains Player objects.
- Association: Player owns Hero objects; Hero owns Equipment objects.
- Polymorphism: AuthenticationService returns Person.
- Enum: HeroType represents hero roles.

## Limitations
File I/O and full CRUD are planned future improvements.
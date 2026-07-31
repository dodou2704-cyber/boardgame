# Board Game Simulation

## Introduction

This is a Java console application for the 1CWK100 Software Design and
Architecture assessment. It simulates a board game in which each player follows
a path from a Home position to an End position. The project starts with the
required basic 5 x 5 game and then runs separate games to demonstrate each
functional variation.

The application does not include a graphical interface or advanced features.
Its purpose is to demonstrate the required game rules, object-oriented design,
simple design patterns, automated tests and a layered architecture.

## Requirements implemented

| Requirement | Implementation |
| --- | --- |
| Basic game | Game 1 uses a 5 x 5 board, Red and Blue players, two dice, ignored hits, ignored wormholes and an overshoot win |
| Single die | Game 2 uses one random six-sided die |
| Exact End | Game 3 uses fixed rolls and bounces a player back after an overshoot |
| No Move on Hit | Game 4 uses fixed rolls and forfeits a move when its destination is occupied |
| Teleport | Game 5 uses bidirectional wormholes at 4-9 and 19-23 |
| Large board | Game 6 uses a 6 x 6 board with Red, Blue, Yellow and Green |
| Console output | Every game prints its board, players, dice and selected rules before play |
| Spring Boot DI | Spring creates the game use case and injects it into the console runner |
| Testing | JUnit tests cover movement, exact end, hits, wormholes, a complete basic game and the Spring context |

The random dice implementations are used for the one-die and two-dice
demonstrations. Fixed rolls are used for rule variations so their behaviour is
repeatable.

## Game design

`Board` stores the number of rows and columns and checks whether a position is
on the board. A `Player` has a name, current position and `PlayerPath`. The first
position in a path is Home and the last position is End. This avoids storing
duplicate Home and End values which could disagree with the path.

Red and Blue travel in opposite directions on the small board. The four-player
game uses a separate path for each player. Movement is calculated using an
index in the player's path, rather than assuming that every player moves by
adding to a board position.

A `Wormhole` connects two different positions. The game configuration checks
that both ends are on the board and that neither end is a player's Home or End
position. Wormholes work in both directions, as described in the assessment
brief.

## Variations

The basic game uses `SimpleEndRule`, `IgnoreHitRule` and
`IgnoreWormholeRule`. `SimpleEndRule` moves to End when a roll lands on or
passes it, so an overshoot wins.

The Exact End variation replaces only the end rule with `ExactEndRule`. This
uses the path index to bounce back by the amount that the player overshot.

The Hit variation replaces only the hit rule with `NoMoveOnHitRule`. The game
first calculates the proposed destination and checks whether another player is
already there. If occupied, the rule returns the original position and the
turn is forfeited.

The Teleport variation uses `TeleportWormholeRule`. Landing on either end of a
configured wormhole returns the position at its other end. The basic game uses
`IgnoreWormholeRule`, which returns the unchanged position.

`GameConfigurations` creates each complete setup before it is played. It is in
the infrastructure configuration package because it selects concrete dice and
rule implementations. This keeps variation selection separate from the
turn-running code and makes it clear which rule is active in each demonstration.

## Architecture

The project uses Spring Boot as its dependency injection container:

```text
BoardgameApplication
        |
        v starts Spring
AppConfig creates beans
        |
        +--> GameDemonstrationRunner
        |           |
        |           v
        +--------> Game use case
                    |
                    v
             domain rule interfaces
                    ^
                    |
       infrastructure rule implementations
```

The domain package contains the central models and small rule interfaces. The
use-case package coordinates a game without constructing concrete rules. The
infrastructure package contains the console runner, configuration factory, dice
and concrete rule strategies.

`BoardgameApplication` only starts Spring Boot. `AppConfig` creates the
`Game`, `MovementRule` and `GameConfigurations` beans. Spring injects the game
use case and configuration factory into `GameDemonstrationRunner`, which is a
`CommandLineRunner`. Spring runs it after the application context starts.

This follows the main Clean Architecture dependency direction. The `Game` use
case depends on the domain `MovementRule` interface rather than directly on
`PathMovementRule`. `AppConfig`, which is in infrastructure, selects the
concrete implementation and supplies it through constructor injection.

## Design patterns

The main pattern is **Strategy**. `MovementRule`, `EndRule`, `HitRule`,
`WormholeRule` and `DiceShaker` define interchangeable behaviours. For example,
the game engine does not contain an `if` statement to decide whether hits are
ignored. It calls the selected `HitRule`, which can be `IgnoreHitRule` or
`NoMoveOnHitRule`.

`GameConfigurations` acts as a small **Factory**. Its methods assemble the
board, players, dice and rule strategies for each game. This prevents the
`Game` class from mixing configuration with gameplay.

Spring constructor injection supplies `GameDemonstrationRunner` with the
`Game` use case and configuration factory. `Game` receives its output stream
and `MovementRule`, while each `GameConfiguration` supplies the rules needed
for an individual run.

## SOLID principles

- **Single Responsibility:** `Game` runs turns, rule classes resolve one type
  of behaviour, and `GameConfigurations` creates setups.
- **Open/Closed:** a new end, hit, wormhole or dice behaviour can be added as a
  new implementation without changing the main game loop.
- **Liskov Substitution:** either implementation of each rule interface can be
  supplied to the game configuration.
- **Interface Segregation:** rule interfaces are small and contain only the
  operation needed for that behaviour.
- **Dependency Inversion:** the use case depends on domain rule interfaces,
  while Spring configuration supplies concrete infrastructure classes.

## Testing

The tests use JUnit 5. Rule tests check normal path movement, exact-end bounce,
blocked hits, ignored and active wormholes. `GameTest` runs a complete basic
game with `FixedDiceShaker` and checks the winner, total turn count and console
result. Fixed rolls make this test repeatable. `BoardgameApplicationTests`
starts the Spring context and checks that Spring creates the `Game` use-case
bean successfully.

Run the tests from IntelliJ by right-clicking the `src/test/java` folder and
selecting **Run Tests**, or use:

```bash
./mvnw test
```

On Windows:

```text
mvnw.cmd test
```

## Running in IntelliJ IDEA

1. Open the `boardgame` folder as a project.
2. Select a Java 21 SDK if IntelliJ asks for one.
3. Allow Maven to load the Spring Boot project.
4. Open `BoardgameApplication.java`.
5. Run its `main` method.

Spring Boot starts the injected `GameDemonstrationRunner`, and the console runs
six games in sequence. Each heading lists the selected board, players, dice,
End rule, Hit rule and Wormhole rule so the start and end of every variation
are clear.

## Evaluation

The main strength is that variations are assembled from small rule classes
instead of being combined in one large method. The same game loop can therefore
run the basic game and all requested variations. Fixed dice also make rule
demonstrations and tests repeatable.

The application is intentionally a console simulation. It has no user menu,
saved games or graphical interface. Random games can produce different turn
sequences each time, while the fixed demonstrations are predictable. These are
reasonable limits because the advanced features are outside the functional
requirements attempted in this submission.

## Author

Dodou Dezoao - 23660651

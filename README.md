# Dungeon Crawler: A Design Pattern Showcase

## Project Overview
This repository contains a console-based Dungeon Crawler game developed in
Java. The goal of this software design project was to build one cohesive,
working application that integrates **multiple design patterns from three
categories**: creational, structural and behavioral. The patterns are not
applied in isolation. They work together in the game flow: a factory creates
an enemy, the enemy is observed by a logger, the player's actions are
commands, attacks are strategies, and equipment is added at runtime through
a decorator.

## GitHub Repository
**Link:** `https://github.com/EsmaYlmz55/Console-Based-Dungeon-Crawler.git`

## Submission
All source code is hosted on GitHub **and** submitted as a **zip-file** as
required by the course.

## Team Cooperation
This project was created **in pairs** as part of the software design course.

- **Team member A:** Esma Yilmaz: implemented the `domain` layer
  (`Combatant`, `AbstractCombatant`, `Player`, `Monster`, `GameObserver`)
  and the **Builder** pattern (`CombatantBuilder`).
- **Team member B:** Adnan Al-Msuker: implemented the `application` layer
  (`GameEngine`, `GameState`), the **Command** pattern, the **Strategy**
  pattern and the **Decorator** pattern.
- **Shared work:** Both members designed the **Factory Method** and
  **Adapter** patterns, wrote this README, and performed integration
  testing.

From the commit history and the submitted code it can be derived that both
team members contributed **roughly equally** to the program.

## Architecture
The application uses a **layered architecture** to separate concerns:

- `domain`: core entities and interfaces (`Combatant`, `AbstractCombatant`,
  `Player`, `Monster`, `GameObserver`). It has no dependency on the other
  layers and no knowledge of console input or output.
- `pattern`: all design-pattern implementations, grouped by category
  (`creational`, `structural`, `behavioral`).
- `application`: orchestrates the game flow, the main loop and the current
  state (`GameEngine`, `GameState`).
- `ui`: output-specific classes such as `ConsoleLogger`.

Because the domain layer does not depend on the UI, the console output can be
replaced (for example by a GUI) without changing the core game logic.

## Design Patterns Implemented (7 in total)

### Creational Patterns

#### 1. Builder Pattern
Files: `CombatantBuilder`.  
Players and monsters are constructed step by step through a fluent interface
(`withHealth`, `withAttack`, `withDefense`). The final call, `buildPlayer()`
or `buildMonster()`, validates the values (name not blank, health greater
than 0, attack and defense not negative) before the object is created. The
attributes of the built objects are `final`; only the current health points
change during the game. One builder serves both product types, so there is
no duplicated builder code.

#### 2. Factory Method Pattern (interface-based variant)
Files: `MonsterFactory`, `GoblinShamanFactory`, `AncientGolemFactory`.  
`MonsterFactory` declares `Combatant createMonster(String name)`. Each
concrete factory decides *which* enemy is created and *how*:
`GoblinShamanFactory` uses the `CombatantBuilder`, while
`AncientGolemFactory` wraps a legacy system through the Adapter. The
`GameEngine` only works against the `MonsterFactory` interface, so new
monsters can be added without modifying the game loop.

### Structural Patterns

#### 3. Decorator Pattern
Files: `EquipmentDecorator`, `Weapon`.  
When the player uses the `equip` command, the `Player` class is not
modified. Instead, `Weapon` wraps the existing `Combatant` at runtime and
adds bonus attack power (and a changed display name). All other calls,
including `takeDamage` and `addObserver`, are delegated to the wrapped
object. A weapon can only be equipped once. This follows the Open-Closed
Principle: behavior is extended without changing existing classes.

#### 4. Adapter Pattern
Files: `LegacyMonsterSystem`, `LegacyMonsterAdapter`.  
`LegacyMonsterSystem` simulates an old external API with an incompatible
interface (`title()`, `hitPoints()`, `strength()`, `receiveStrike(int)`).
`LegacyMonsterAdapter` implements `Combatant` and translates each call to the
legacy object. The adapter also keeps track of the current health points and
the observers, because the legacy system has no such concept. The rest of the
game only sees a `Combatant` and knows nothing about the legacy API.

### Behavioral Patterns

#### 5. Strategy Pattern
Files: `AttackStrategy`, `MeleeStrategy`, `MagicStrategy`.  
Attack behaviors are encapsulated as interchangeable objects with the common
method `executeAttack(attacker, target)`. The player attacks with
`MeleeStrategy` (via `AttackCommand`). The `GameEngine` assigns a strategy to
each enemy wave: the golem uses `MeleeStrategy`, the goblin shaman uses
`MagicStrategy` (double attack damage). No `if/else` chain over attack types
is needed.

#### 6. Command Pattern
Files: `Command`, `AttackCommand`, `EquipCommand`, `StatusCommand`.  
User input is encapsulated as command objects with an `execute()` method.
Each command also states whether it uses up the player's turn
(`consumesTurn()`); for example, `status` does not. The `GameEngine` maps
the input text to a command and executes it without knowing the concrete
action, so new commands can be added without changing the combat loop.

#### 7. Observer Pattern
Files: `GameObserver`, `ConsoleLogger`.  
Combatants publish events (damage taken, death) to registered observers
without knowing who listens. `ConsoleLogger` subscribes and prints the events
to the console, which keeps the domain logic independent of the UI.

### Pattern-to-Code Map
| Pattern | Category | Files |
|---|---|---|
| Builder | Creational | `CombatantBuilder` |
| Factory Method | Creational | `MonsterFactory`, `GoblinShamanFactory`, `AncientGolemFactory` |
| Decorator | Structural | `EquipmentDecorator`, `Weapon` |
| Adapter | Structural | `LegacyMonsterSystem`, `LegacyMonsterAdapter` |
| Strategy | Behavioral | `AttackStrategy`, `MeleeStrategy`, `MagicStrategy` |
| Command | Behavioral | `Command`, `AttackCommand`, `EquipCommand`, `StatusCommand` |
| Observer | Behavioral | `GameObserver`, `ConsoleLogger` |

## Gameplay
The player fights two enemy waves in turn-based combat. Available commands:

| Command | Effect | Uses a turn |
|---|---|---|
| `attack` | Attacks the current enemy with melee | yes |
| `equip` | Equips a short sword (+5 attack), only once | yes |
| `status` | Shows the player's stats | no |
| `quit` | Leaves the dungeon | n/a |

Damage is calculated as `max(1, attack - defense)`. After each turn-consuming
action, the enemy attacks with its own strategy.

## Prerequisites
- Java Development Kit (JDK) **17 or higher** (switch expressions are used).
- Any Java IDE (IntelliJ IDEA, Eclipse, VS Code) or a terminal.

## How to Run

**In the IDE:**  
Open the project, navigate to `src/main/java/Main.java` and run the `Main`
class.

**From the command line:**
```bash
# Compile all sources (adjust the path if your src layout differs)
javac -d out $(find src -name "*.java")

# Run
java -cp out Main
```
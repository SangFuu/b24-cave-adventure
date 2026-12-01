# Diagramme de classes — University B24 Cave Adventure

Diagramme complet du jeu (Adnane + Marwane + Orell).
Il s'affiche dans GitLab, GitHub, ou VS Code avec l'extension *Markdown Preview Mermaid Support*.

## Légende

| Flèche | Sens | Exemple |
|---|---|---|
| `<|--` | héritage (`extends`) | `Item <|-- Food` |
| `<|..` | réalisation (`implements`) | `Command <|.. GoCommand` |
| `*--` | composition : créé dans le constructeur, pas de getter | `Hero *-- Bag` |
| `o--` | agrégation : passé en paramètre | `Location o-- Item` |
| `-->` | association | `Exit --> Location` |
| `..>` | dépendance (utilise, lance) | `Command ..> GameException` |

`+` public, `-` private, `#` protected. Souligné (`$`) = `static`. `*` = abstrait.

## Diagramme

```mermaid
classDiagram
    direction TB

    %% ===== Lieux et sorties =====
    class Location {
        -String name
        -String description
        -Map~String,Exit~ exits
        -List~Item~ items
        -List~Character~ characters
        +Location(String name, String description)
        +getName() String
        +getDescription() String
        +addExit(String neighbourName, Exit exit) void
        +getExit(String neighbourName) Exit
        +getExits() Map~String,Exit~
        +addItem(Item i) void
        +takeItem(String name) Item
        +getItems() List~Item~
        +addCharacter(Character c) void
        +getCharacter(String name) Character
        +removeCharacter(String name) void
        +onEnter(Hero h) void
        +toString() String
    }
    class StinkyLocation {
        -int damage
        +StinkyLocation(String name, String description, int damage)
        +onEnter(Hero h) void
    }
    class Exit {
        -Location destination
        +Exit(Location destination)
        +getDestination() Location
        +canCross(Hero h) boolean
        +getBlockedMessage() String
        +enterCode(String code) boolean
        +toString() String
    }
    class LockedExit {
        -String keyName
        +LockedExit(Location destination, String keyName)
        +canCross(Hero h) boolean
        +getBlockedMessage() String
    }
    class CodeExit {
        -String secretCode
        -boolean locked
        +CodeExit(Location destination, String secretCode)
        +canCross(Hero h) boolean
        +getBlockedMessage() String
        +enterCode(String code) boolean
    }

    %% ===== Objets =====
    class Item {
        <<abstract>>
        -String name
        -int volume
        +Item(String name, int volume)
        +getName() String
        +getVolume() int
        +use(Game game)* void
        +getDamageBonus() int
        +toString() String
    }
    class Food {
        -int healPoints
        +Food(String name, int volume, int healPoints)
        +getHealPoints() int
        +use(Game game) void
    }
    class Key {
        +Key(String name, int volume)
        +use(Game game) void
    }
    class Tool {
        -String message
        +Tool(String name, int volume, String message)
        +use(Game game) void
    }
    class Weapon {
        -int damageBonus
        +Weapon(String name, int volume, int damageBonus)
        +getDamageBonus() int
        +use(Game game) void
    }
    class Bag {
        +int DEFAULT_CAPACITY$
        -int maxVolume
        -List~Item~ items
        +Bag(String name, int volume, int maxVolume)
        -usedVolume() int
        +add(Item i) boolean
        +get(String name) Item
        +remove(String name) Item
        +contains(String name) boolean
        +getTotalDamageBonus() int
        +use(Game game) void
        +toString() String
    }
    class SpellItem {
        -Spell spell
        +SpellItem(String name, int volume, Spell spell)
        +use(Game game) void
    }

    %% ===== Héros =====
    class Hero {
        +int MAX_HP$
        +int BASE_DAMAGE$
        -int hp
        -Bag bag
        -Location currentLocation
        +Hero(Location start)
        +getHp() int
        +heal(int n) void
        +takeDamage(int n) void
        +isDead() boolean
        +getCurrentLocation() Location
        +setCurrentLocation(Location l) void
        +addItem(Item i) boolean
        +removeItem(String name) Item
        +getItem(String name) Item
        +hasItem(String name) boolean
        +showInventory() void
        +getAttackDamage() int
        +toString() String
    }

    %% ===== Personnages (Orell) =====
    class Character {
        <<abstract>>
        -String name
        -int hp
        -String dialogue
        +Character(String name, int hp, String dialogue)
        +getName() String
        +getHp() int
        +takeDamage(int n) void
        +isDead() boolean
        +interact(Hero h) void
        +accept(Item i) boolean
        +canBeAttacked() boolean
        +getDamage() int
        +toString() String
    }
    class Npc {
        +Npc(String name, String dialogue)
        +canBeAttacked() boolean
    }
    class Enemy {
        -int damage
        -String favoriteItem
        +Enemy(String name, int hp, String dialogue, int damage, String favoriteItem)
        +getDamage() int
        +accept(Item i) boolean
    }

    %% ===== Sorts (Orell) =====
    class Spell {
        <<interface>>
        +cast(Game game) void
    }
    class CodeSpell {
        +cast(Game game) void
    }
    class HealSpell {
        +cast(Game game) void
    }

    %% ===== Jeu et commandes =====
    class Game {
        -Hero hero
        -Map~String,Command~ commands
        -boolean running
        +Game(Hero hero)
        +getHero() Hero
        +addCommand(String name, Command c) void
        +removeCommand(String name) void
        +getCommands() Map~String,Command~
        +stop() void
        +handle(String line) void
        +run() void
        -checkEvents() void
    }
    class GameException {
        +GameException(String message)
    }
    class Exception
    class Command {
        <<interface>>
        +execute(Game game, String[] args) void
        +getDescription() String
    }
    class GoCommand
    class HelpCommand
    class LookCommand
    class TakeCommand
    class DropCommand
    class UseCommand
    class InventoryCommand
    class QuitCommand
    class CodeCommand
    class TalkCommand
    class AttackCommand
    class HealCommand
    class Main {
        +String SECRET_CODE$
        +main(String[] args)$ void
        -link(Location a, Location b)$ void
    }

    %% ===== Héritages =====
    Location <|-- StinkyLocation
    Exit <|-- LockedExit
    Exit <|-- CodeExit
    Item <|-- Food
    Item <|-- Key
    Item <|-- Tool
    Item <|-- Weapon
    Item <|-- Bag
    Item <|-- SpellItem
    Character <|-- Npc
    Character <|-- Enemy
    Exception <|-- GameException
    Spell <|.. CodeSpell
    Spell <|.. HealSpell
    Command <|.. GoCommand
    Command <|.. HelpCommand
    Command <|.. LookCommand
    Command <|.. TakeCommand
    Command <|.. DropCommand
    Command <|.. UseCommand
    Command <|.. InventoryCommand
    Command <|.. QuitCommand
    Command <|.. CodeCommand
    Command <|.. TalkCommand
    Command <|.. AttackCommand
    Command <|.. HealCommand

    %% ===== Relations =====
    Hero *-- "1" Bag : bag
    Bag o-- "0..*" Item : items
    Hero --> "1" Location : currentLocation
    Location o-- "0..*" Exit : exits
    Exit --> "1" Location : destination
    Location o-- "0..*" Item : items
    Location o-- "0..*" Character : characters
    Game --> "1" Hero : hero
    Game o-- "0..*" Command : commands
    SpellItem --> "1" Spell : spell
    Command ..> GameException : throws
    Item ..> Game : use(game)
    Spell ..> Game : cast(game)
    Main ..> Game : crée
```

## Ce qu'il faut savoir dire (CC2 / soutenance)

- **Polymorphisme, pas d'`instanceof`** : `canCross`, `enterCode`, `onEnter`, `use`, `getDamageBonus`, `accept`, `getDamage`, `execute`.
- **Composition** `Hero *-- Bag` : le sac est créé dans `Hero(...)`, il n'y a pas de `getBag()`.
- **Agrégation** : sorties, objets et personnages sont passés en paramètre (`addExit`, `addItem`, `addCharacter`).
- **Pattern Command** : `Game` garde une `Map<String, Command>`. Les sorts ajoutent `CODE` et `HEAL` en cours de partie.
- **Pattern Composite** : `Bag extends Item` et contient des `Item`.
- **Exceptions** : `GameException extends Exception`, lancée par les commandes, attrapée dans `Game.run()`.

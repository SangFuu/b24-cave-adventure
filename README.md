# University B24 Cave Adventure

A text adventure game in Java, in the style of *Colossal Cave Adventure*. You play a student stuck in building B24 the night before the OOP exam. Rumour has it the exam paper was left in the professor's office: your mission is to steal it and walk out through the hall.

We made it as a team of three for our object-oriented programming course (third year of the Computer Science degree). The game is in English; the comments and the design notes in `docs/` are in French.

The project subject (in English): [docs/Text-Adventure-Game-Subject.pdf](docs/Text-Adventure-Game-Subject.pdf)

## The game

- Find the `badge` to open the professor's office.
- Survive the places that stink (`toilets`, `basement`), or find the `mask`.
- Read the `postit` in the basement to unlock the `CODE` command and open the lab.
- Once you take the `exam`, the alarm rings and a `guard` shows up in the hall: fight him, or give him a `coffee`.

You win if you are in the `hall` with the exam and no guard. You lose at 0 HP.

Commands: `GO`, `HELP`, `LOOK`, `TAKE`, `DROP`, `USE`, `INVENTORY`, `TALK`, `ATTACK`, `QUIT`. `CODE` and `HEAL` are unlocked during the game.

## What I'm proud of in the design

- **A command is an object.** Every command implements a `Command` interface and is stored in a `Map<String, Command>`. Adding a new command means writing one class and registering it, nothing else changes. Spells use this to add commands while you play (`CODE` from the post-it, `HEAL` from the Red Bull, which disappears after one use).
- **Polymorphism instead of `instanceof`.** The game only asks an exit `canCross(hero)`: a plain `Exit` always says yes, a `LockedExit` checks for the badge, a `CodeExit` asks for the code. Same for items (`Food`, `Key`, `Tool`, `Weapon`, `SpellItem`, `Bag`), locations (`StinkyLocation` hurts you when you enter) and characters (`Npc` can't be attacked, `Enemy` fights back).
- **One-way exits**, as the subject asked: the broken step from the stairs only goes down to the basement.
- **Errors as exceptions.** A wrong command or a wrong argument throws a `GameException`, caught in the game loop, which prints the message and goes on.
- **A picture of each place.** A small Swing window shows an ASCII-style photo of the room you're in, and it changes at every `GO`.
- **Tests**: `TestCommands` (17 checks) and `TestCharacters` (9 checks).

The full class diagram is in [docs/UML.md](docs/UML.md), the map in [docs/CARTE.md](docs/CARTE.md) and the scenario in [docs/SCENARIO.md](docs/SCENARIO.md).

## The team

- **Marwane El Fadily (me):** the game engine and the commands. I wrote the `Command` interface, `GameException`, the `Game` class (the loop and the parsing of each line), and the `GO`, `HELP`, `LOOK`, `TAKE`, `DROP`, `USE`, `INVENTORY`, `QUIT` and `CODE` commands, with their tests.
- **Adnane Serrai:** the world. Locations and exits (`Location`, `StinkyLocation`, `Exit`, `LockedExit`, `CodeExit`), the items and the bag, and the `Hero`.
- **Orell Delavaud:** the characters and the spells. `Character`, `Npc`, `Enemy`, the `TALK`, `ATTACK` and `HEAL` commands, `CodeSpell` and `HealSpell`, the alarm, the guard and the victory, with their tests.

## Build and run

Java 17 or later.

```bash
cd src
javac -encoding UTF-8 *.java
java Main
```

Run it from `src`, otherwise the window can't find the pictures in `src/images`. Type the commands in the terminal.

The tests:

```bash
java TestCommands
java TestCharacters
```

The shortest way to win:

```
GO corridor     GO classroom    TAKE badge
GO corridor     GO stairs       GO office       TAKE exam
GO stairs       GO corridor     GO hall         (the guard shows up)
GO cafeteria    TAKE coffee     GO hall         USE coffee guard
```

## About this repository

This is the final version of the project. We worked on it from a shared folder, not from a Git repository, so the history starts here.

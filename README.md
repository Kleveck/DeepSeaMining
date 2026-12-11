# Deep Sea Mining

Turn-based strategy game built in **Java** with a **JavaFX** interface. You sail a mining ship across the ocean surface and send drones down marine trenches to explore the seabed, collect minerals and recover lost artifacts. Collect every artifact to win; lose all your drones or run out of fuel and the game is over.

Group project developed for **Advanced Programming** (Programação Avançada) at ISEC - Polytechnic University of Coimbra (2025/26).

## Gameplay

- **Surface**: move the ship around a 15×30 grid, managing fuel, and choose where to dive
- **Descent and ascent**: guide a drone through a marine trench full of sea animals and currents
- **Seabed**: explore a grid with fog of war, avoid monsters and collect minerals and artifacts
- **Puzzle**: solve a 4×4 sliding puzzle within a limited number of moves
- **Maintenance**: refuel, repair and upgrade your drones with the minerals you collected
- Save and load games, and a log window with every action

## Architecture

- **State machine** (State pattern) with seven states: Navigating, In maintenance, Descending, Exploring, Solving puzzle, Ascending and Game over. See the [state diagram](docs/States_diagram.pdf)
- **Facade**: the UI talks to the model only through a manager class, and the model returns copies instead of internal references
- **JavaFX UI** with a canvas and pane for each phase, a menu bar and a global game info panel
- **Serialization** to save and load games, and a singleton log
- **JUnit 5** tests for the data model and every state

## Tech

Java 25 · JavaFX 21 · Maven · JUnit 5

## Run

```bash
mvn javafx:run     # play
mvn test           # run the tests
```

## Authors

- Carina ([@carina2024122880](https://github.com/carina2024122880))
- Diogo ([@Diogo2018013532](https://github.com/Diogo2018013532))
- Marco Marcelo ([@Kleveck](https://github.com/Kleveck))

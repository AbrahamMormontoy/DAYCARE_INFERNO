# CMPT276S26_Group10
# DAYCARE INFERNO

## Introduction
Set on a burning daycare, “DAYCARE INFERNO” is a 2D-arcade style Maze game in java that consists of a daycare burning and an employee trapped inside. The main objective is to rescue all of the children without being touched by the living flares or run into debris.

The core mechanics for the game are AI-driven enemies, collision through bounds, a UI system, score system through rewards and a timer.

![alt text](image.png)
![alt text](image-3.png)
![alt text](image-1.png)

## Features

### Map and Rendering
- Map based in a **64 x 64** grid system managed by 'Map' with a resolution of 768x768.
- This are the following entities and zones that can be find rendered:
    - **Walkable Area** 
    - **Walls** 
    - **Kid** 
    - **Belonging**
    - **Fire Enemy** 
    - **Debris** 
    - **Exit**
    - **Scoreboard Zone**
### Player Movement
- Use the **WASD/ARROW KEYS** to move the player restricted by the walls and map bounds.
- Dynamic movement accross a **64 x 64** grid.
- Interaction with elements such as scattered children, belonging spawning around the map and enemies.
### Collision detection
- Use rectangle inner method intersect for the collision.
- Players cannot go through walls
- Rewards like children and belongings are removed after their interserction.
- Enemies capture player when they intersect.
- When the player intersect with debris it gets stunned for 4 seconds and the debris dissapear.
### Rewards and Score System
- 10 children scattered accross the map +10 points each
- Belonging bonus +20 that appears randomy every 20 seconds and last for 10 seconds in the map
- If you run into debris you lose -10 points
### Enemy AI
- Four Living flares (moving enemies) use **Greedy Search**.
- Spawn away from the enemies. 
- Cannot go through walls but debris stun doesnt affect them.
### Game States
- **Timer:** Time limit to collect all children and escape.
- **Win:** Collect all the children and reach the exit on the top left.
- **Loss:** 
    - Caugh by a living flare
    - Run out of time
    - Player score turns negative
- **Pause Menu** ('ESC') for pausing the game. This stops the timer and the enemies.
## Getting Started
### Prerequisites
- Java 17 or higher installed.
- Java IDE such as vscode or intellij, is also possible to use the terminal.
### Running the Game
1. Download the file or clone the repository.
2. Open the project on the terminal or IDE.
3. From **CMPT276S26_GROUP10** make sure to navigate to **DAYCARE INFERNO**.
```bash 
cd 'DAYCARE INFERNO'
```
4. Run the code through Maven writing the following in the terminal:
```bash 
mvn clean compile exec:java -Dexec.mainClass="org.example.Main"
```
## Group Members
Abraham Mormontoy, Jasneer Sidhu, Mayanknoor Singh and
Samuel Brooke 


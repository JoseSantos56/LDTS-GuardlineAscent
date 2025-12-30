# LDTS_T15_G03 - Guardline Ascent

## Implemented Features

- **Screen Navigation** - The user is able to browse through different pages (Main Menu, Settings, 
Color Selection, Controls, Superpower Selection, Battlefield and Pause).

- **Color Personalization** - The user is capable of changing the colors for the main menu and settings pages by
providing a valid hex code, as well as resetting them to the default ones.

- **Superpower Selection** - The user can choose one from three superpowers (quadruple its speed, gain a shield or 
double the damage dealt by each bullet and halve the cooldown time of the weapon).

- **Shield Complexity** - Our shield must be used cleverly and not immediately activated in order to get the most out of 
it, since it loses less hp from higher leveled bullets and strikes.

- **Shooting Mechanics** - Both the player and the shooters have a gun that is capable of firing bullets at any wanted
speed and with any shot cooldown (provided that these values are compatible with the game fps), which deal a specific
amount of damage (unless it hits an obstacle or a wall).

- **Enemy Reactions** - While the shooters are stationary and keep firing in the direction they are facing at a constant 
rate, whenever the player is vertically closer than 11 pixels, the knights pursue the player (catching up horizontally 
first) whenever the same condition is true and strike him with their swords if they are 1 pixel away from him (diagonal 
counts too), respecting the cooldown associated with them.

- **Soldiers Death** - The player is able to kill every enemy and use the knights bodies as cover from the gunfire.

- **Dynamic Map Rendering** - As the player goes up, the battlefield is revealed, which allows the map height to be 
bigger than the terminal's. To do so we implemented a Viewport that transforms "world" coordinates to screen ones.

- **Levels Implementation** - There are three levels in our game, each associated with a different difficulty that is 
reflected by the shots and knights speed, strikes and bullets damage and the amount of knights on the field. The game 
gets progressively harder.

- **Time Tracking** - Our program keeps track of the game's total duration, excluding the time spent on the pause page.

- **Game Conclusion** - When the player reaches the jewel or loses all its health points, the game ends and a final 
screen appears with a message and information about that game.

- **Points Calculation** - We came up with a simple formula to estimate the player's performance, that takes into 
consideration the time spent and the hp left. Its result is printed together with those values.


## Planned Features

All the planned features were successfully implemented.


## Design

### General Structure
#### Problem in Context:
The first concern of our project was how the structure would look like. Since our game is dealling with a GUI and is divided by different gameStates some specific patterns came to mind in order to fullfil our needs the best way possible.

#### The Pattern:
Two main patterns were applied to the project, the **_Architectural Pattern_**, more specifically the Model-View-Controller style which is commonly used in a GUI and the **_State Pattern_** which is a behavioral design pattern that lets an object alter its behavior when its internal state changes.

#### Implementation:
Regarding the implementation, we now have classes which main purpose is to store data (model), classes that control the logic of the game (controllers) and classes that are responsible for the visual effects on the screen (viewers), these types of classes associate with each other in the following manner:

<p align="center" justify="center">
  <img src="images/UML/MVC.png"/>
</p>
<p align="center">
  <b><i>Fig 1. Model, Controller and Viewer pattern design</i></b>
</p>

As for the different states, they are divided with the same methodology as the mvc style, and permite the game to alter its behavior in a simple and efficient way.

#### Consequences:
The use of these patterns in the current design allow the following benefits:
- The several states that represent the different menus become explicit in the code, instead of relying on a series of flags.
- A well organized code acknowledging the Single Responsibility Principle.
- Easy to add new features throughout the development stage.

### GUI
#### Problem in Context:
Aiming for a structured and unstable (easy to change) code, we tried to make it as general as possible. The lanterna library contains various functions that aren't useful to our program, Interface Segregation Principle violation, and lacks some other functions that our interface needs. Also, if using the raw library, our game (high level module) would be directly depending on a low level module. This is a violation of the Dependency Inversion Principle (DIP). A need to implement an interface that solves these problems was born.

#### The Pattern:
We have applied the **_Facade_** pattern. A facade provides a simple interface to a complex subsystem which contains lots of moving parts, allowing us to only include the features that really matter.

#### Implementation:
<p align="center" justify="center">
  <img src="images/UML/GUI.png"/>
</p>
<p align="center">
  <b><i>Fig 5. Observers and Listeners screenshot</i></b>
</p>

These classes can be found in the following files:
- [LanternaGUI](../src/main/java/com/guardlineascent/gui/LanternaGUI.java)

#### Consequences:
The use of the Facade Pattern in the current design allows the following benefits:
- Isolate code from the complexity of a subsystem.
- Promotes testability and replaceability.
- Expand lanterna functionalities as well as respecting the Interface Segregation Principle.


## Known-code smells

- Every controller is currently expecting a character and a screen height despite the fact that for each of these values 
only one is using it.

- Partly related to the previous one, we have an ACTION enum and an Input record which is composed of an ACTION and a 
character, for the case where we want to know which character was pressed and not just the key type. But this does not 
seem like the best solution.

- Despite being applied to different elements of the game, the weapon boost and the shooter boost decorators essentially 
do the same, which we feel like is repeated code and could maybe be avoided with the creation of a new class.

- The initial health of the shield is being defined in two different places, which forces the user to update it on both
whenever it decides to change it.


## Testing

### Screenshot of coverage report
<p align="center" justify="center">
  <img src="images/screenshots/codeCoverage"/>
</p>
<p align="center">
  <b><i>Fig 6. Code coverage screenshot</i></b>
</p>

### Link to mutation testing report
[Mutation tests](../build/reports/pitest/202105302045/index.html)

## Self-evaluation

- Henrique Pinto: 33.3%
- Inês Reis: 33.3%
- José Dinis Santos: 33.3%
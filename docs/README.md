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

### Main Structure
#### Problem in Context:
After the first submission, we realized that our game, being GUI-based, needed a clear separation between data 
representation, logic and visual presentation. We also knew that in order to have multiple distinct screens, each with 
completely different rendering logic, input handling and behavior, we needed something to help us deal with that.

#### The Patterns:
We decided to implement two patterns for this problem:
- the State pattern, a behavioral design pattern that lets an object alter its behavior when its internal state changes
- the Model-View-Controller Architectural Pattern, that divides the app into three interconnected components

#### Implementation:
Each game page is now represented by a concrete state class that implements a common interface. The Game class maintains 
a reference to the current state and delegates all rendering and input handling to it. Additionally, the storage of 
data, the control of the game logic and the presentation of the visual effects on the screen are now separated.

In [this](images/UML/manualSimplifiedUML.png) image you can visualize a high-level representation of these patterns.

And the relevant classes can be found in the following files:
- [Game](../src/main/java/com/guardlineascent/Game.java)
- [Menu](../src/main/java/com/guardlineascent/model/Menu.java)
- [State](../src/main/java/com/guardlineascent/state/State.java)
- [HomeState](../src/main/java/com/guardlineascent/state/HomeState.java)
- [Controller](../src/main/java/com/guardlineascent/controller/Controller.java)
- [MenuController](../src/main/java/com/guardlineascent/controller/MenuController.java)
- [Viewer](../src/main/java/com/guardlineascent/view/Viewer.java)
- [MenuViewer](../src/main/java/com/guardlineascent/view/MenuViewer.java)

#### Consequences:
The use of these patterns in the current design allow the following benefits:
- Each state encapsulates its own behavior, promoting the SRP
- Adding new pages is straightforward—simply create a new state class without modifying existing code (OCP)

### GUI
#### Problem in Context:
Lanterna's input system returns KeyStroke objects that contain low-level keyboard information specific to the Lanterna 
library. Our game logic shouldn't need to understand Lanterna-specific data structures since this would create tight 
coupling and violate the Dependency Inversion Principle. Additionally, while powerful, it exposes a complex API with 
many methods and classes that are not relevant to our game's needs.

#### The Patterns:
We decided to implement two patterns for this problem:
- the Facade pattern, a structural design pattern that provides a simplified interface to a complex subsystem
- the Adapter pattern, a structural design pattern that allows objects with incompatible interfaces to collaborate

#### Implementation:
We created a GUI interface that defines all the operations our game needs. The LanternaGUI class implements it and 
internally uses Lanterna's Screen and TextGraphics classes. This way, the Game class depends only on the GUI interface, 
not on the concrete Lanterna implementation. Moreover, the LanternaGUI class contains adapter methods getAction() and 
getActionAndChar() which read KeyStroke objects from Lanterna and translate them into ACTION enums or Input records. The 
translation logic is centralized in one place, and the rest of the game code works exclusively with our domain types.

In [this](images/UML/manualSimplifiedUML.png) image you can visualize a high-level representation of these patterns.

And the relevant classes can be found in the following files:
- [Game](../src/main/java/com/guardlineascent/Game.java)
- [GUI](../src/main/java/com/guardlineascent/gui/GUI.java)
- [LanternaGUI](../src/main/java/com/guardlineascent/gui/LanternaGUI.java)

#### Consequences:
The use of these patterns in the current design allow the following benefits:
- Testing, which would be difficult without an abstraction layer as it would require initializing the entire Lanterna 
terminal system, was made much easier
- The graphics library can be swapped by creating a new GUI implementation without changing game code

### Game Progression
#### Problem in Context:
The game needed to run continuously, updating game state and rendering frames at a consistent rate regardless of varying 
input speeds or processor performance. Without a proper game loop, the game would be tied to the frame rate—faster 
computers would run the game faster, and slower ones would lag. Additionally, the game needed to handle user input, 
update game logic and render graphics in a coordinated manner without one blocking the others.

#### The Pattern:
We decided to implement the following pattern for this problem:
- the Game Loop pattern, that decouples the progression of game time from user input and processor speed

#### Implementation:
The main game loop runs continuously in the start() method of the Game class. Each iteration processes input through the 
current state, updates the game state with a fixed time step which we decided to be the equivalent to 20 fps, and 
renders the current frame. The loop continues until an exit condition is met, which in this case is the user quitting.

In [this](images/UML/manualSimplifiedUML.png) image you can visualize a high-level representation of these patterns.

And the relevant classes can be found in the following files:
- [Game](../src/main/java/com/guardlineascent/Game.java)
- [State](../src/main/java/com/guardlineascent/state/State.java)
- [Controller](../src/main/java/com/guardlineascent/controller/Controller.java)
- [Viewer](../src/main/java/com/guardlineascent/view/Viewer.java)

#### Consequences:
The use of this pattern in the current design allow the following benefits:
- User input is processed regularly without blocking game updates or rendering
- Physics, movement, and timing are consistent and predictable across different execution environments
- Additional complexity, but worth it

### Map Construction
#### Problem in Context:
Creating the battlefield, which consists of a complex assembly of elements (soldiers, walls, obstacles, the player and 
the gem), directly in a constructor would be inflexible and would mix the construction logic with the battlefield's 
operational logic, violating the Single Responsibility Principle. We needed a way to construct complex battlefields 
step-by-step in a clean, flexible manner that separates "what" to build from "how" to build it.

#### The Pattern:
We decided to implement the following pattern for this problem:
- the Builder pattern, a creational design pattern that lets you construct complex objects step by step

#### Implementation:
The BattlefieldBuilder class encapsulates all battlefield construction logic. It reads the map file in its constructor, 
storing the lines for processing. The builder identifies delimiter positions that divide the map into difficulty zones. 
Private methods handle the creation of each element type and the public build() method orchestrates the entire 
construction process, calling each creation method in sequence and assembling the complete battlefield.

In [this](images/UML/manualSimplifiedUML.png) image you can visualize a high-level representation of these patterns.

And the relevant classes can be found in the following files:
- [SuperpowerSelectionController](../src/main/java/com/guardlineascent/controller/SuperpowerSelectionController.java)
- [BattlefieldBuilder](../src/main/java/com/guardlineascent/model/Battlefield/BattlefieldBuilder.java)
- [Battlefield](../src/main/java/com/guardlineascent/model/Battlefield/Battlefield.java)

#### Consequences:
The use of this pattern in the current design allow the following benefits:
- The complex battlefield is built incrementally through clearly named methods, making the construction process easy to 
understand and maintain
- New element types can be added by creating new create*() methods without disrupting existing construction logic
- File reading, parsing and object instantiation are separated from the Battlefield's operational logic, respecting the 
Single Responsibility Principle
- The construction process is tightly coupled to the map file format

### Shield Monitoring
#### Problem in Context:
The player's shield has HP that decreases when the player takes damage while the shield is activated. The Battlefield 
model needs to track the current shield HP to display it in the UI and potentially trigger game events when the shield 
is damaged or broken. Without a proper notification mechanism, the Battlefield would need to constantly poll the 
shield's status by repeatedly calling getter methods, which is inefficient and creates tight coupling between the shield 
decorator and the battlefield.

#### The Pattern:
We decided to implement the following pattern for this problem:
- the Observer pattern, a behavioral design pattern that allows all the dependents from an object that had its state 
changed to be notified and updated automatically

#### Implementation:
The ShieldDecorator implements the ShieldUser interface, which extends the observer pattern by providing the 
addListener() method for registration. The decorator maintains a list of ShieldEventsListener objects and notifies them 
whenever the shield HP changes by calling their onShieldHpUpdate() method with a ShieldHpUpdateEvent containing the new 
HP value. The Battlefield class implements the ShieldEventsListener interface and registers itself as an observer during 
construction if the player has a shield. When notified, the battlefield updates its local shieldHp variable.

In [this](images/UML/manualSimplifiedUML.png) image you can visualize a high-level representation of these patterns.

And the relevant classes can be found in the following files:
- [ShieldHpUpdateEvent](../src/main/java/com/guardlineascent/model/Battlefield/Player/ShieldHpUpdateEvent.java)
- [ShieldUser](../src/main/java/com/guardlineascent/model/Battlefield/Player/ShieldUser.java)
- [ShieldDecorator](../src/main/java/com/guardlineascent/model/Battlefield/Player/ShieldDecorator.java)
- [ShieldEventsListener](../src/main/java/com/guardlineascent/model/Battlefield/Player/ShieldEventsListener.java)
- [Battlefield](../src/main/java/com/guardlineascent/model/Battlefield/Battlefield.java)

#### Consequences:
The use of this pattern in the current design allow the following benefits:
- The ShieldDecorator doesn't need to know about the Battlefield class or any other specific observers—it only knows 
about the ShieldEventsListener interface
- New observers (such as UI components for shield bar animation, sound effects, or achievement systems) can be added 
without modifying the ShieldDecorator code
- Additional classes for the event system needed
- Slightly more complex initialization in the battlefield class

### Boosting Attributes
#### Problem in Context:
The game features multiple playable characters, each with a unique superpower that modifies their abilities. Enemies 
also become progressively stronger as they appear in higher zones of the map, with their attributes being boosted to 
increase difficulty. Creating separate classes for every possible combination would lead to a class explosion. 
Therefore, we needed a flexible way to dynamically add abilities to players and boost enemy attributes without modifying 
base classes or creating dozens of specialized subclasses.

#### The Pattern:
We decided to implement the following pattern for this problem:
- the Decorator pattern, a structural design pattern that lets you attach new behaviors to objects by placing them 
inside wrapper objects that contain these behaviors

#### Implementation:
We created abstract decorator classes that implement the same interfaces as the base entities. Each decorator maintains 
a reference to a wrapped object and delegates most method calls directly to it. Concrete decorators override specific 
methods to modify behavior. For instance, WeaponBoostDecorator doubles the damage and halves the cooldown, while 
KnightBoostDecorator doubles damage, halves cooldown, and halves movement delay. Multiple decorators can wrap the same 
object (nesting), which looks like this: new KnightBoostDecorator(new KnightBoostDecorator(new BasicKnight(x, y))).

In [this](images/UML/manualSimplifiedUML.png) image you can visualize a high-level representation of these patterns.

And the relevant classes can be found in the following files:
- [Player](../src/main/java/com/guardlineascent/model/Battlefield/Player/Player.java)
- [PlayerDecorator](../src/main/java/com/guardlineascent/model/Battlefield/Player/PlayerDecorator.java)
- [WeaponBoostDecorator](../src/main/java/com/guardlineascent/model/Battlefield/Player/WeaponBoostDecorator.java)
- [SpeedBoostDecorator](../src/main/java/com/guardlineascent/model/Battlefield/Player/SpeedBoostDecorator.java)
- [ShieldDecorator](../src/main/java/com/guardlineascent/model/Battlefield/Player/ShieldDecorator.java)
- [Knight](../src/main/java/com/guardlineascent/model/Battlefield/Knight/Knight.java)
- [KnightDecorator](../src/main/java/com/guardlineascent/model/Battlefield/Knight/KnightDecorator.java)
- [KnightBoostDecorator](../src/main/java/com/guardlineascent/model/Battlefield/Knight/KnightBoostDecorator.java)
- [Shooter](../src/main/java/com/guardlineascent/model/Battlefield/Shooter/Shooter.java)
- [ShooterDecorator](../src/main/java/com/guardlineascent/model/Battlefield/Shooter/ShooterDecorator.java)
- [ShooterBoostDecorator](../src/main/java/com/guardlineascent/model/Battlefield/Shooter/ShooterBoostDecorator.java)

#### Consequences:
The use of this pattern in the current design allow the following benefits:
- New superpowers or boost types can be added by creating new decorator classes without touching existing code
- Decorated objects implement the same interface as base objects, so they can be used interchangeably throughout the 
codebase
- Character abilities are determined at object creation time, allowing for potential future features like power-up 
collection during gameplay
- Debugging slightly more complex, requires instanceof checks

### State Components Creation
#### Problem in Context:
Each game state needs to create its own specific controller and viewer. However, the base State class needs to 
coordinate the execution flow using these components without knowing the concrete types. Hard-coding the creation of 
specific controllers and viewers in each state would work but would be inflexible since the exact type of controller or 
viewer might need to vary. We needed a way for the base class to use controllers and viewers without knowing their 
concrete types, while allowing subclasses to specify which concrete types to instantiate.

#### The Pattern:
We decided to implement the following pattern for this problem:
- the Factory Method pattern, a creational design pattern that provides an interface for creating objects in a 
superclass but allows subclasses to alter the type of objects that will be created

#### Implementation:
The abstract State<T> class declares abstract factory methods createController() and createViewer(). Each concrete state 
overrides these methods to instantiate and return its specific controller and viewer types. The base class uses these 
factory methods during initialization but works with the components through their interfaces.

In [this](images/UML/manualSimplifiedUML.png) image you can visualize a high-level representation of these patterns.

And the relevant classes can be found in the following files:
- [State](../src/main/java/com/guardlineascent/state/State.java)
- [HomeState](../src/main/java/com/guardlineascent/state/HomeState.java)

#### Consequences:
The use of this pattern in the current design allow the following benefits:
- All states follow the same pattern for component creation
- New state types can introduce new controller/viewer types without modifying the base State class
- Subclasses must implement the factory methods even if the implementation is straightforward, but it is a minor 
inconvenience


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

### Coverage Report

<p align="center" justify="center">
  <img src="images/screenshots/codeCoverage.png"/>
</p>
<p align="center">
  <b><i>Fig 1. Code Coverage </i></b>
</p>

### Mutation Testing Report

<p align="center" justify="center">
  <img src="images/screenshots/pitestReport.png"/>
</p>
<p align="center">
  <b><i>Fig 2. Pitest Report </i></b>
</p>

## Self-evaluation

- Henrique Pinto: 35%
- Inês Reis: 30%
- José Dinis Santos: 35%
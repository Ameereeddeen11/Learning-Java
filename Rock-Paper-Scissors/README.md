# Rock Paper Scissors Game (Java)

This is a simple, console-based implementation of the classic **Rock, Paper, Scissors** game written in Java. It allows a user to play against the computer in a continuous loop until they choose to stop.

---

## 🎮 How to Play

1. **Run the Program:** Compile and run the `Main.java` file.
2. **Make a Move:** When prompted, type either `rock`, `paper`, or `scissors`.
3. **See the Result:** The computer will randomly select its move, and the program will announce if you won, lost, or tied.
4. **Play Again:** You will be asked if you want to play another round. Type `yes` or `y` to continue, or anything else to exit.

---

## 🛠 Features

* **Input Validation:** The game checks for invalid inputs and prompts the user to try again if they type something other than the three allowed options.
* **Case Insensitivity:** The game accepts input in any case (e.g., "Rock", "ROCK", or "rock" are all handled correctly).
* **Looping Gameplay:** Enjoy multiple rounds without needing to restart the application.

---

## 🚀 How to Run

### Prerequisites

* [Java Development Kit (JDK)](https://www.oracle.com/java/technologies/downloads/) installed on your machine.

### Steps

1. **Clone or copy** the code into a file named `Main.java`.
2. **Open your terminal** or command prompt.
3. **Compile the code:**
```bash
javac Main.java

```


4. **Run the game:**
```bash
java Main

```



---

## 💻 Tech Stack

* **Language:** Java
* **Core Concepts Used:**
* `Scanner` for user input.
* `Random` for computer logic.
* `do-while` loops for continuous gameplay.
* Conditional logic (`if-else`) to determine game winners.
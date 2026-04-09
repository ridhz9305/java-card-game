# 🃏 Java Card Game

A two-player card game built with **Java Swing** where a player competes against the computer to score points without exceeding 33.

## 🎮 How to Play

- The game has **5 rounds**
- Each turn, click a card button — both you and the computer draw a random card
- Cards are worth their face value (1–13)
- **Goal:** Have a higher total than the computer without going over **33 points**
- You can **Skip** a round if you want to hold your score
- The player with the most points (without busting) wins!

## 🖥️ Demo

| Player Turn | Game Board |
|---|---|
| Click a card button to draw | Cards are revealed with images |
| Your score updates live | Computer draws automatically |

## 🛠️ Technologies Used

- **Java** — core game logic
- **Java Swing** — graphical user interface (GUI)
- **OOP Principles** — separation of UI (`Game.java`) and logic (`Handler.java`)
- **Event-Driven Programming** — ActionListeners for button interactions
- **Eclipse IDE** — development environment
- **Git** — version control

## 📁 Project Structure

```
card-game/
├── src/
│   └── game/
│       ├── Game.java        # Main UI frame — JFrame, buttons, labels, layout
│       ├── Handler.java     # Game logic — scoring, card drawing, win conditions
│       └── image/           # Card images (1.jpg to 13.jpg)
├── .classpath
├── .project
└── README.md
```

## ⚙️ How to Run

### Requirements
- Java JDK 8 or higher
- Eclipse IDE (recommended) or any Java IDE

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/YOUR_USERNAME/java-card-game.git
   ```

2. **Open in Eclipse**
   - File → Import → Existing Projects into Workspace
   - Select the project folder

3. **Run the game**
   - Right-click `Game.java` → Run As → Java Application

## 🧠 Key Concepts Demonstrated

- **Object-Oriented Programming** — Two classes with clear responsibilities
- **Java Swing GUI** — `JFrame`, `JButton`, `JLabel`, `JTextField`, `JOptionPane`
- **Arrays** — `JButton[]` and `JLabel[]` for dynamic card management
- **Static variables** — Shared game state across Handler instances
- **Random number generation** — `Math.random()` for card draws
- **Image handling** — Loading and scaling card images dynamically
- **Event handling** — `ActionListener` interface implementation
- **Win/loss conditions** — Multiple game outcome scenarios

## 🔮 Future Improvements

- [ ] Add a restart button without closing the app
- [ ] Support 2-player human mode
- [ ] Add sound effects on card draw
- [ ] Implement a proper deck (no duplicate cards)
- [ ] Add animated card flip effect
- [ ] Write JUnit tests for game logic

## 👩‍💻 Author

**Riddhi Patel**  
BTech Information Technology — Kwantlen Polytechnic University  
📧 riddhi.patel@student.kpu.ca

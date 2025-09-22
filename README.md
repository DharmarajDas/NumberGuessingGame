# 🎮 Number Guessing Game (Java)

A fun and interactive **console-based Number Guessing Game** built in Java.  
This project includes difficulty levels, scoring system, hints, warm/cold feedback,  
leaderboard (saved in a file), and player profiles with cumulative scores.

---

## ✨ Features
- **Difficulty Levels**  
  - Easy → Range: 1–50 (10 attempts)  
  - Medium → Range: 1–100 (7 attempts)  
  - Hard → Range: 1–500 (5 attempts)  

- **Scoring System**  
  - Points are based on attempts and time taken.  
  - Fewer guesses = higher score.  
  - Scores are saved across multiple rounds.  

- **Leaderboard**  
  - Stores top scores in `leaderboard.txt`.  
  - Shows best players across sessions.  

- **Hints**  
  - After 3 wrong guesses, you get a hint (odd/even, divisible, etc.).  

- **Warm/Cold Feedback**  
  - Very close (≤ 5) 🔥  
  - Close (≤ 10) ⚡  
  - Far (> 10)  

- **Player Profiles**  
  - Enter your name once, track cumulative score across multiple games.  

- **Input Validation**  
  - Handles invalid input gracefully (non-numbers or out of range).  

---

## 🛠️ Tech Stack
- **Language**: Java (JDK 8+)  
- **Tools**: Console-based (no external libraries)  
- **Persistence**: File I/O (`leaderboard.txt` for scores)  

---

## 🚀 How to Run
1. Clone this repository:
   ```bash
   git clone https://github.com/your-username/NumberGuessingGame-Java.git
   cd NumberGuessingGame-Java
2. Compile the project:
   ```bash
   javac Main.java Game.java Player.java Leaderboard.java
3. Run the game:
   ```bash
   java Main

---

## 📂 Project Structure
NumberGuessingGame/
│
├── Main.java         # Entry point, shows menu
├── Game.java         # Handles game logic
├── Player.java       # Tracks player name & cumulative score
├── Leaderboard.java  # File-based leaderboard management
├── leaderboard.txt   # (Auto-created) stores top scores

---

## 📝 Example Gameplay
==================================
 🎮 Welcome to Number Guessing Game 
==================================
Enter your name: Alex

========= MAIN MENU =========
1. Play Game
2. View Leaderboard
3. Exit
=============================
Choose an option: 1

Choose difficulty level:
1. Easy (1-50, 10 attempts)
2. Medium (1-100, 7 attempts)
3. Hard (1-500, 5 attempts)

---

## 🔮 Future Improvements
Add multiplayer mode (2 players take turns).

Add graphical UI (JavaFX or Swing).

Online leaderboard (store scores on server/DB).

More hint types (range hints, prime check, etc.).

Achievements (streaks, fastest guess, etc.).

---

## 🤝 Contributing
Contributions, issues, and feature requests are welcome!
Feel free to fork this repo and submit a pull request.

---

## 📜 License
This project is licensed under the MIT License – free to use and modify.

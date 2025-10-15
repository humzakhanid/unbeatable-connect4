# Unbeatable Connect 4 — Honors Algorithms

Java/BlueJ project from Honors Algorithms (Period 6, Mr. Pinta) — submitted 03/14/2025.  
A Connect 4 bot programmed with a minimax algorithm and enhanced using alpha-beta pruning, designed to play optimally and never lose.

---

## Overview
- Implements the minimax algorithm for decision-making, evaluating all possible future moves up to a certain search depth.
- Uses alpha-beta pruning to eliminate unnecessary branches in the search tree, improving speed and efficiency.
- The AI analyzes board states by scoring configurations based on:
  - Consecutive tokens (horizontal, vertical, diagonal)
  - Threat detection and blocking opponent’s potential wins
  - Preference for central columns (stronger positional advantage)
- The depth limit is adjustable (default: 5). Increasing it (e.g., to 7) makes the AI even stronger but computationally heavier.
- Result: The bot is effectively unbeatable by a human player under standard conditions.

---

## How it works (key methods)
- aiChoice(Board board, String human, String ai) — main AI logic:
  1. Checks for an immediate winning move; if found, plays it.
  2. Checks for possible human winning moves and blocks them.
  3. Evaluates all valid columns using minimax() and chooses the best-scoring move.
- minimax(Board board, int depth, boolean isMaximizing, String human, String ai):
  - Recursively simulates all possible plays up to maxDepth.
  - Returns a score based on win/loss/tie outcomes or intermediate board states.
  - Uses pruning (alpha-beta logic) to skip irrelevant branches once an optimal path is found.
- scoreTheBoard(Board board, String botPlayer, String humanPlayer):
  - Assigns weighted values for sequences of 2 or 3 connected pieces.
  - Rewards offensive potential and penalizes positions favoring the opponent.
- checkWinner(Board board) — detects game-ending conditions (win, tie, or ongoing).

---

## Run
### Option A — BlueJ (recommended)
1. Open the project folder in BlueJ (uses package.bluej).
2. Right-click Runner → Run main.

### Option B — Command line
javac *.java
java Runner
EOF

# 🗺️ Procedural Cave Generation (Cellular Automata)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Algorithms](https://img.shields.io/badge/Algorithms-Cellular_Automata-4CAF50?style=for-the-badge)
![Algorithms](<https://img.shields.io/badge/Algorithms-Flood_Fill_(BFS)-007396?style=for-the-badge>)

A procedural map generator built entirely in core Java. It uses **Cellular Automata** (inspired by Conway's Game of Life) to transform random noise into organic, interconnected cave systems. It also implements a **Flood Fill (Breadth-First Search)** algorithm to detect and eliminate isolated, unreachable rooms, ensuring a fully playable map topology.

## 🎥 Generation Process

![Simulation Demo](CaveGen.gif)

## ✨ Key Features

- **Zero External Dependencies:** Built strictly using core Java and Java Swing/AWT for rendering.
- **Cellular Automata Smoothing:** Simulates rock erosion to create natural-looking walls and paths.
- **Flood Fill Cleanup:** Automatically finds and fills small, disconnected rooms that could trap players or NPCs.
- **Real-time Visualization:** Includes a custom HUD and an animated rendering engine to visualize the step-by-step evolution of the map.

## 💻 How to Run

1. Clone the repository and compile the Java file:
   ```bash
   git clone [https://github.com/0zan0cak/Procedural-Cave-Generation.git](https://github.com/0zan0cak/Procedural-Cave-Generation.git)
   javac MapGenerator.java
   ```

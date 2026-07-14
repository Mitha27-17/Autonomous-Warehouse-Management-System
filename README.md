# Autonomous Warehouse Management System (AWMS) — Java Edition

A lightweight, object-oriented Java simulation of a warehouse operated by autonomous mobile robots (AMRs). The system models inventory storage, order generation, and robot-based order fulfillment in a simplified grid-based warehouse.

## Features
- 🤖 Multiple autonomous mobile robots (AMRs) with position, battery, and status tracking
- 📦 Randomized inventory placement across a grid-based warehouse
- 🧾 Order generation and fulfillment simulation
- 🔋 Basic battery management with auto-recharge
- 🧱 Clean, extensible OOP design — easy to build on with pathfinding, concurrency, or a GUI (Swing/JavaFX)

## Tech Stack
- Java (no external dependencies)

## Getting Started
```bash
javac -d bin src/*.java
java -cp bin Main
```

## Project Structure
- `Location.java` — grid coordinates
- `AMR.java` — autonomous robot behavior (movement, picking, delivery, battery)
- `Warehouse.java` — inventory and robot management
- `Order.java` — order data model
- `InventoryManager.java` — order fulfillment logic
- `Main.java` — simulation entry point

## Status
Educational/demo project — a solid starting point for exploring warehouse automation concepts, robotics simulation, or extending into a full GUI/concurrent system.

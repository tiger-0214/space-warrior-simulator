[中文版](./README_CN.md) | English

# ⚔️ Space Warrior Simulator

[![Java](https://img.shields.io/badge/Java-17-red.svg)](https://www.java.com/)
[![Maven](https://img.shields.io/badge/Maven-3.x-C71A36.svg)](https://maven.apache.org/)
[![JUnit](https://img.shields.io/badge/JUnit-5.9-green.svg)](https://junit.org/)
[![JaCoCo](https://img.shields.io/badge/JaCoCo-0.8.10-orange.svg)](https://www.jacoco.org/)

A space combat simulation demonstrating **Strategy Pattern** and **interface-driven design** in Java. Warriors battle each other using configurable attack strategies and shields.

---

## Design Pattern

```
┌──────────────┐       ┌────────────────┐       ┌──────────┐
│   Warrior    │──────▶│ AttackStrategy  │       │  Shield  │
│  (interface) │       │   (interface)   │       │(interface)│
└──────────────┘       └────────────────┘       └──────────┘
        │                       │                      │
        ▼                       ▼                      ▼
┌──────────────┐       ┌────────────────┐       ┌──────────┐
│ WarriorImpl  │       │ AttackStratImpl│       │ShieldImpl│
└──────────────┘       └────────────────┘       └──────────┘
```

## Project Structure

```
space-warrior-simulator/
├── src/main/java/hw1/
│   ├── Warrior.java                  # Warrior interface
│   ├── WarriorImplementation.java    # Warrior logic
│   ├── AttackStrategy.java           # Attack queue interface
│   ├── AttackStrategyImplementation.java
│   ├── Shield.java                   # Shield interface
│   └── ShieldImplement.java          # Shield implementation
├── src/test/java/hw1/
│   ├── WarriorTest.java
│   ├── AttackStrategyTest.java
│   └── ShieldTest.java
├── pom.xml
└── README.md
```

## Key Interfaces

### Warrior
```java
public interface Warrior {
    boolean alive();
    void addShield(int newShield);
    boolean repel(AttackStrategy anAttackStrategy);
    int shields();
    int remainingPower();
    boolean repel(int anAttack);
}
```

### AttackStrategy
```java
public interface AttackStrategy {
    void add(int newAttack);
    int remove();
    boolean isEmpty();
}
```

## Build & Test

```bash
# Compile and run tests
mvn clean test

# Generate JaCoCo coverage report
mvn test
# Report: target/site/jacoco/index.html
```

## Tech Stack

- **Language**: Java 17
- **Build**: Maven
- **Testing**: JUnit Jupiter 5.9
- **Coverage**: JaCoCo 0.8.10

## Build & Test

```bash
# Compile
mvn clean compile

# Run tests with coverage
mvn test

# Generate coverage report (JaCoCo)
mvn jacoco:report
# Open target/site/jacoco/index.html
```

## Why This Matters for Your Career

This project demonstrates **interface-driven design** and **Strategy Pattern** — the foundation of clean, extensible OOP. Combined with 100% test coverage via JUnit and JaCoCo, it proves you write testable, maintainable code — exactly what technical interviewers look for.

---

## Author

**Tiger (Qingming Li)**  
Data Structures Coursework  
Coventry University → UCL Data Science & Machine Learning MSc (2026)

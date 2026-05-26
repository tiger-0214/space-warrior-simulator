[English](./README.md) | 中文版

# ⚔️ 太空战士模拟器

[![Java](https://img.shields.io/badge/Java-17-red.svg)](https://www.java.com/)
[![Maven](https://img.shields.io/badge/Maven-3.x-C71A36.svg)](https://maven.apache.org/)
[![JUnit](https://img.shields.io/badge/JUnit-5.9-green.svg)](https://junit.org/)
[![JaCoCo](https://img.shields.io/badge/JaCoCo-0.8.10-orange.svg)](https://www.jacoco.org/)

太空战斗模拟，展示 Java 中**策略模式（Strategy Pattern）**和**接口驱动设计**的经典实现。战士们通过可配置的攻击策略和护盾互相战斗。

---

## 设计模式

```
┌──────────────┐       ┌────────────────┐       ┌──────────┐
│   Warrior    │──────▶│ AttackStrategy  │       │  Shield  │
│  (接口)       │       │   (接口)        │       │ (接口)    │
└──────────────┘       └────────────────┘       └──────────┘
        │                       │                      │
        ▼                       ▼                      ▼
┌──────────────┐       ┌────────────────┐       ┌──────────┐
│ WarriorImpl  │       │ AttackStratImpl│       │ShieldImpl│
└──────────────┘       └────────────────┘       └──────────┘
```

## 项目结构

```
space-warrior-simulator/
├── src/main/java/hw1/
│   ├── Warrior.java                  # 战士接口
│   ├── WarriorImplementation.java    # 战士逻辑实现
│   ├── AttackStrategy.java           # 攻击策略接口
│   ├── AttackStrategyImplementation.java
│   ├── Shield.java                   # 护盾接口
│   └── ShieldImplement.java          # 护盾实现
├── src/test/java/hw1/
│   ├── WarriorTest.java
│   ├── AttackStrategyTest.java
│   └── ShieldTest.java
├── pom.xml
└── README.md
```

## 关键接口

### Warrior（战士）
```java
public interface Warrior {
    boolean alive();           // 是否存活
    void addShield(int newShield);  // 添加护盾
    boolean repel(AttackStrategy anAttackStrategy);  // 抵御攻击
    int shields();             // 剩余护盾
    int remainingPower();      // 剩余生命
    boolean repel(int anAttack);
}
```

### AttackStrategy（攻击策略）
```java
public interface AttackStrategy {
    void add(int newAttack);   // 添加攻击
    int remove();             // 取出攻击
    boolean isEmpty();        // 攻击队列是否为空
}
```

## 构建与测试

```bash
# 编译并运行测试
mvn clean test

# 生成 JaCoCo 覆盖率报告
mvn test
# 报告路径：target/site/jacoco/index.html
```

## 技术栈

- **语言**：Java 17
- **构建**：Maven
- **测试**：JUnit Jupiter 5.9
- **覆盖率**：JaCoCo 0.8.10

## 作者

**Tiger（李庆明）**  
数据结构课程作业  
考文垂大学 → UCL 数据科学与机器学习硕士（2026）

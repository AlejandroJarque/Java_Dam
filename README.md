# ☕ Java Exercises

Exercises and small console programs I solved during my first year of **DAM** (Multiplatform Application Development) at STUCOM, Barcelona. They go from the basics to object-oriented programming.

## 📂 Contents

| Folder | What's inside |
|---|---|
| [01-fundamentos](01-fundamentos) | Basics: variables, operators, user input and calculations |
| [02-condicionales-bucles](02-condicionales-bucles) | Conditionals and loops: `if`, `switch`, loops and first arrays |
| [03-arrays-arraylist](03-arrays-arraylist) | Three menu-based programs, each solved in two ways |
| [04-poo](04-poo) | Object-oriented programming: classes, objects and encapsulation  |

## ⭐ Featured programs

Each one is built twice: with an **array**, which has a fixed size, and with an **ArrayList** (files ending in `_2`), which grows as needed.

- **[Stack](03-arrays-arraylist/01-pila)**: push and pop numbers. The last one in is the first one out.
- **[Digital clock](03-arrays-arraylist/02-reloj)**: move hours and minutes forward and backward.
- **[Bestiary](03-arrays-arraylist/03-bestiario)**: a creature register to add, search, delete and count entries, with no duplicates.

## 🏦 Object-oriented programming

- **[Bank account](04-poo/01-cuenta-bancaria)**: check balance, deposit, withdraw and transfer money between accounts. Built with two classes, `Account` and `Bank`.

This one has more than one file, so compile it first:

```bash
cd 04-poo/01-cuenta-bancaria
javac *.java
java Bank
```

### 🛒 Shop

**[Shop](04-poo/02-tienda)** is a console program to manage a small store: cash, inventory, stock and sales.

It is a debugging assignment: my teacher provided a program with bugs and missing parts, and my job is to find and fix them. I work on each problem with its own issue, branch and pull request, as in a real project.

```bash
cd 04-poo/02-tienda/src
javac main/Shop.java
java main.Shop
```

## ▶️ How to run

You need Java 21 or later. Go to the program's folder and run it:

```bash
cd 03-arrays-arraylist/01-pila
java Pila.java
```

## 📝 Note

The exercise statements come from class assignments. The solutions are my own.
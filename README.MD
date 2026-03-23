# Pen System (LLD)


This project is a simple Low-Level Design of a Pen system.

It supports:
- Multiple pen types (Ball, Gel, Ink)
- Different start mechanisms (Click, Cap)
- Different refill types
- Grip feature
- Ink management

---

##  Design

- Pen is an abstract class
- Start and Refill are interfaces
- Composition is used for flexibility
- Factory is used for object creation

---

##  UML Diagram

![UML Diagram](uml.png)

---

## How to Run

```bash
javac *.java
java Main
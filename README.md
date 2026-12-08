# System Design Live Lectures

Whiteboard notes, Java examples, live-coding exercises, and quizzes for
learning Low-Level Design (LLD).

## Lectures

### 01: Introduction to LLD

- [Whiteboard notes](Lecture-01-Intro-to-LLD/Lecture-01-Whiteboard.excalidraw)
- [Food-ordering example](Lecture-01-Intro-to-LLD/code/src/com/foodapp)
- [Live-coding exercises](Lecture-01-Intro-to-LLD/code/live)
- [Quizzes](Lecture-01-Intro-to-LLD/code/src/com/foodapp/quiz)

Topics include LLD vs. HLD and DSA, classes and objects, constructors,
access modifiers, encapsulation, `static`, `final`, enums, and packages.

### 02: The four pillars of OOP

- [Whiteboard notes](Lecture-02-OOP-Pillars/Lecture-02-Whiteboard.excalidraw)
- [Food-ordering example](Lecture-02-OOP-Pillars/code/src/com/foodapp)
- [Live-coding exercises](Lecture-02-OOP-Pillars/code/live)
- [Quizzes](Lecture-02-OOP-Pillars/code/src/com/foodapp/quiz)

Topics include encapsulation, inheritance, `super` and constructors,
method overriding, abstract classes, interfaces, upcasting and
downcasting, overloading vs. overriding, and polymorphism.

### 03: The Java toolkit for LLD

- [Whiteboard notes](Lecture-03-Java-Toolkit/Lecture-03-Whiteboard.excalidraw)
- [Food-ordering example](Lecture-03-Java-Toolkit/code/src/com/foodapp)
- [Live-coding exercises](Lecture-03-Java-Toolkit/code/live)
- [Quizzes](Lecture-03-Java-Toolkit/code/src/com/foodapp/quiz)

Topics include choosing between `List`, `Set`, `Map` and `Queue`,
`equals()` and `hashCode()`, generics and a generic `Repository<T>`,
exceptions (checked, unchecked and custom), anonymous classes and
lambdas, and a first look at threads: race conditions, `synchronized`,
`AtomicInteger` and `ConcurrentHashMap`.

### 04: UML diagrams

- [Whiteboard notes](Lecture-04-UML-Diagrams/Lecture-04-Whiteboard.excalidraw)
- [Java examples](Lecture-04-UML-Diagrams/code/src)

Topics include class diagrams (attributes, methods, types and
visibility), interfaces, abstract classes and enums, is-a vs. has-a,
inheritance, implementation, association, aggregation, composition,
multiplicity, dependency, composition over inheritance (with the
Stack, Duck and Car examples), reading a full class diagram for a
library system, and sequence diagrams.

### 05: SOLID principles

- [Whiteboard notes](Lecture-05-SOLID/Lecture-05-Whiteboard.excalidraw)
- [Java examples](Lecture-05-SOLID/code/src): one folder per slide, each
  with a runnable `before` (the problem) and `after` (the fix)

Topics include the single responsibility, open/closed, Liskov
substitution (three ways to break it), interface segregation and
dependency inversion principles, each with a bad example and its fix;
dependency injection; DRY, KISS and YAGNI; and spotting violations in
code and class diagrams.

### 06: Approaching an LLD problem

- [Whiteboard notes](Lecture-06-Approaching-an-LLD-Problem/Lecture-06-Whiteboard.excalidraw)
- [Java code](Lecture-06-Approaching-an-LLD-Problem/code/src): `iteration1`
  (the first working version, plus `ProblemsDemo`) and `iteration2` (the
  improved design)

Topics include what "Design X" means in an interview, what interviewers
evaluate, and a five-step approach (clarify requirements, find entities,
define attributes and methods, draw relationships, write code), applied
live to a Library Management System. Along the way: how to decide whether
something needs its own class, relationship (association) classes like
`Loan`, and the common kinds of classes in an LLD (entity, enum, service,
strategy, repository, factory). The first version is then broken by
new requirements and fixed with Singleton and Strategy.

## Using the material

Open [Excalidraw](https://excalidraw.com) and use **Open** to load the
downloaded whiteboard file.

For the Java examples, install a JDK (Java 11 or newer). Open the
lecture's `code` folder in VS Code with the Extension Pack for Java.
The included build task compiles the main example and quizzes; the
**Food app (Main)** launch configuration runs the food-ordering example
(in Lecture 4, **Library system (Main)**; in Lectures 5 and 6, open the file
with `main` and use **Current file**).
The `live` folder contains practice exercises that may be incomplete
during a lecture.
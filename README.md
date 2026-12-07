# Javacs

A personal Java study workspace for learning the language, core APIs, concurrency, data structures, design principles, and small application experiments.

The repository is intentionally a **single Maven project**: exercises share one JDK/build configuration without premature multi-module overhead.

## Project layout

The repository follows Maven's standard source layout:

- `src/main/java` — Java examples, exercises, reusable experiments, and mini-projects.
- `src/test/java` — automated tests that verify selected exercises and project behavior.
- `docs` — repository documentation, conventions, and learning notes.
- `.github/workflows` — GitHub Actions workflows, including CI verification.
- `pom.xml` — Maven project configuration and dependencies.

### Main Java packages

All application code lives under `src/main/java/com/javacs`. Packages are grouped by topic:

| Package | Purpose |
| --- | --- |
| `algorithms` | Algorithmic problem solving and implementations. Its subpackages separate recursion, general problems, and other algorithm experiments. |
| `api` | Experiments with Java APIs and small helper abstractions: collections, functional interfaces, references, streams, I/O, files, nodes, annotations, and utilities. |
| `books` | Code examples and experiments based on books. `effectivejava` contains examples related to *Effective Java*. |
| `challenge` | Standalone coding challenges and practice exercises. `concurrency` contains thread-related challenges, with `exam` holding exam-style exercises. |
| `collections` | Data-structure practice and custom collection implementations, such as array lists, linked lists, sets, and iterators. |
| `concurrency` | Focused experiments with threads, executors, thread pools, synchronization, and locks. |
| `database` | Database-related learning examples. `jdbc` contains JDBC/SQL experiments. |
| `design` | Design principles and practical examples. `solid` covers SOLID; `examples` contains demonstrations such as the notification example and its channels/engine. |
| `exceptions` | Exception handling and stack-trace experiments. |
| `fundamentals` | Core language fundamentals, syntax, and operators. |
| `generics` | Generic types, methods, and related language concepts. |
| `hash` | Hashing-related experiments, including equality and hash-code behavior. |
| `image` | Image and graphics experiments using Java's graphics APIs. |
| `leetcode` | Solutions to LeetCode-style problems. |
| `log` | Logging API experiments and examples. |
| `network` | Networking exercises: addresses, sockets, client/server communication, chat, HTTP, and network information. |
| `objects` | Experiments with the `Object` API and object equality. |
| `oop` | Object-oriented programming examples, including encapsulation, abstract classes, and interfaces. |
| `projects` | Independent mini-projects. Each project has its own subpackage; examples include a calculator, download manager, media downloader, note manager, payment factory, notification system, pipeline, and experiments related to Monody and Morph. |
| `random` | Random-number and token-generation experiments. |
| `security` | Java security API experiments. |
| `system` | System-level information and system-property experiments. |
| `time` | Date, time, and age-related utilities and experiments. |
| `util` | General utility experiments, including Java properties. |

A few classes, such as `Main.java` and `GitCollisionTest.java`, currently live directly in the root `com.javacs` package rather than a topic-specific subpackage.

### Tests

Tests mirror the relevant package areas under `src/test/java/com/javacs`:

- `algorithms` — tests for algorithm exercises, including recursion.
- `projects` — tests for mini-projects, including the calculator.

Not every exercise has an automated test yet. Add tests when an example has deterministic behavior that is useful to verify.

### Documentation

- `docs/structure.md` — package organization principles and structural conventions.
- `docs/notes/` — learning notes, currently including Git notes and notes about `java.util.Map`.
- `docs/notes/git/` — Git concepts and command references.

## Build

Requirements: JDK 22 and Maven.

```shell
mvn clean verify
```

Run a specific lesson from its class in your IDE. The root `Main` class is deliberately neutral and does not launch one particular exercise.

## Repository conventions

- Keep this as one Maven module while the workspace remains a collection of related learning exercises.
- Group code by subject, not by the date it was written.
- Use lowercase Java package names matching directory names.
- Keep Java sources under `src/main/java`, tests under `src/test/java`, and Markdown notes under `docs/`.
- Give independent mini-projects their own subpackages under `projects`.
- When moving a class, update its package declaration and all affected imports together.

## Learning resources

- [Dev.java](https://dev.java/learn/)
- [Java roadmap](https://roadmap.sh/java)
- [Jenkov Java tutorials](https://jenkov.com/tutorials/java/index.html)
- [HowToDoInJava](https://howtodoinjava.com/)
- [TheAlgorithms/Java](https://github.com/TheAlgorithms/Java)

### Books

- *Core Java, Volume I & II* — Cay S. Horstmann
- *Data Structures and Algorithms in Java* — Michael T. Goodrich, Roberto Tamassia, and Michael H. Goldwasser
- *Effective Java* — Joshua Bloch

## Commit conventions

Prefer small, topic-focused commits:

- `concept:` explain or introduce a concept.
- `practice:` add an exercise or implementation.
- `note:` add learning notes.
- `refactor:` reorganize code without intentionally changing behavior.
- `test:` add or improve automated tests.
- `docs:` update documentation.

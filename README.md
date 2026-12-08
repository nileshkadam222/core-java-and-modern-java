# Core Java and Modern Java

Small, runnable examples covering core Java concepts and selected language
features from modern Java releases. Examples are grouped by concept, with
tests showing their expected behavior.

## Modules

| Module | What it demonstrates |
|---|---|
| `oop` | Encapsulation, objects, and defensive validation |
| `collections` | Generics and everyday collection operations |
| `streams` | Filtering, mapping, and collecting data |
| `records` | Compact immutable data carriers |
| `sealed` | Sealed hierarchies and pattern matching |
| `datetime` | Immutable date/time API usage |
| `exceptions` | Clear exception handling and validation |
| `docs/` | JVM fundamentals and Java release compatibility |
| `versions/` | Preserved examples grouped by Java release |

## Requirements

- JDK 21
- Maven 3.8 or later

## Run

From this directory, run `mvn test` to compile the examples and run the test
suite. To package the project, run `mvn package`.

## Preserved projects

The repository root is this directory. Earlier tutorial and application
folders, along with existing root-level files, are preserved under
[`legacy/`](legacy/README.md); they are separate from the Maven examples.

## Version notes

The Maven project targets Java 21. See
[`docs/compatibility.md`](docs/compatibility.md) for feature release notes and
[`versions/README.md`](versions/README.md) for the separately maintained
Java 8, 21, and 25 examples.

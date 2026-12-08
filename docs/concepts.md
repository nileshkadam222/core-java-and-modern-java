# Concept guide

Each package contains a small example and a matching test:

- `oop`: encapsulate mutable state and validate changes at the boundary.
- `collections`: use a generic method to count values without losing type
  information.
- `streams`: express a filter-map pipeline and return an unmodifiable result.
- `records`: model immutable data and validate it in a compact constructor.
- `sealed`: constrain implementations and let an exhaustive pattern `switch`
  handle the full hierarchy.
- `datetime`: use immutable `java.time` values for date arithmetic.
- `exceptions`: distinguish malformed input from values that violate a rule.

For JVM fundamentals, start with the runtime distinction between source code,
bytecode, the Java Virtual Machine, and the standard library. The JDK includes
development tools such as `javac`; a JRE-style runtime provides what is needed
to run compiled bytecode. Class loading, bytecode verification, and runtime
execution are JVM responsibilities.

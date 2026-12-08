# Compatibility and version notes

The examples compile with `--release 21`, so they use the Java 21 language and
library API baseline.

| Feature | First finalized release |
|---|---:|
| `java.time` date/time API | 8 |
| Streams and collection pipelines | 8 |
| Records | 16 |
| Sealed classes and interfaces | 17 |
| Pattern matching for `switch` | 21 |

The Maven source set does not use preview features. Release-specific examples
in `versions/` are separate from that build; some Java 21 examples use preview
features and may need `--enable-preview` with a matching JDK. Code using a
feature newer than a project's target release must be isolated or rewritten
before that project can compile on an older JDK. The `--release` compiler
option checks both language level and available standard-library APIs.

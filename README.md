# SingletonPattern

A Java project demonstrating various implementations of the **Singleton Design Pattern**. This pattern ensures that a class has only one instance and provides a global point of access to it.

## Implementations Included

- **Basic Singleton**: Standard lazy-initialization implementation.
- **Thread-Safe Logger**: A `Logger` class demonstrating singleton usage in a multi-threaded context.
- **Application Configuration**: `AppConfig` class showing how singletons can manage global settings.

## Project Structure

- `src/`:
  - `Singleton.java`: Basic singleton implementation.
  - `Logger.java` & `Log.java`: Examples of singleton loggers.
  - `AppConfig.java`: Configuration management using the singleton pattern.
  - `Main.java`: Entry point demonstrating the uniqueness of singleton instances.

## How to Run

1. Open the project in an IDE.
2. Run `Main.java` to verify that multiple calls to the singleton accessors return the same object instance.

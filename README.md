# Booktracker - PI6 Assignment 2

Command-line Java application with SQLite database for managing Booktracker reading habits data.

## How to run
1. Make sure you have Java JDK installed.
2. The SQLite JDBC driver is in the `lib` folder.
3. Open terminal in VSCode (Terminal → New Terminal).

**Windows:**
```bash
javac -cp ".;lib/sqlite-jdbc.jar" BookTracker.java
java -cp ".;lib/sqlite-jdbc.jar" BookTracker

**Mac or Linux:**
javac -cp ".:lib/sqlite-jdbc.jar" BookTracker.java
java -cp ".:lib/sqlite-jdbc.jar" BookTracker
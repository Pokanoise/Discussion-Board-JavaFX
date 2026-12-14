# Discussion Board (JavaFX)

A student discussion board desktop app built with JavaFX and an embedded H2 database. Students and admins log in with role based accounts, post questions, answer each other, and manage invitations.
[Live demo](https://pokanoise.github.io/Discussion-Board-JavaFX/)


## Features

- Role based users, including admin, student, instructor, reviewer, and staff roles
- Login, account setup, and password evaluation
- Questions and answers, with reviews and private messages
- Invitations for bringing new users into the board
- Admin home and user management, including flagged user handling
- Announcements for the whole board
- Reviewer profiles and scorecards, plus instructor scorecards
- Staff dashboard with flagged questions for moderation
- H2 database layer for users, questions, and answers
- Tests for staff and instructor flows, reviewer profiles, user roles, and regression checks, plus automation testing harnesses for passwords, usernames, and reviewer requests

## Tech stack

- Java 21
- JavaFX for the desktop interface
- H2 embedded database over JDBC
- Maven for the build
- JUnit and Mockito for tests

## How to run

You need JDK 21 or newer and Maven. The app is a desktop window, so run it on a machine with a display.

```bash
mvn javafx:run
```

Run the tests with:

```bash
mvn test
```

The compile was checked with Maven in a headless environment. The window itself was not launched there.

## Project structure

- `src/main/java/application` has the JavaFX pages and discussion board models.
- `src/main/java/databasePart1` has the H2 database helper.
- `src/test/java/application` has the unit tests.

## Links

- Screencast: [Watch the screencast](https://drive.google.com/file/d/1KtXWcljNl9rmGnTmTMK8lu27gmGBmqON/view?usp=sharing)
- Javadoc: [Read the Javadoc](https://drive.google.com/file/d/13qurMbH1RqKta3BbnVfTApZ-LjVrH21-/view?usp=sharing)

## Credits

Team project by Isaiah Thomas, liban-sanchez, YashMunshi, and Austin Franco, built on foundation starter code provided for the project.

# Java Task Manager

A Java task-management backend developed using object-oriented design principles. The project manages tasks, validates task data, supports filtering and searching, and saves/loads task data using file-based persistence.

## Features

- Create and add tasks
- Edit task title, description, and priority
- Delete tasks
- Mark tasks complete or incomplete
- Filter tasks by priority
- Filter tasks by completion status
- Search tasks by title
- Validate required task fields
- Save tasks to a local file
- Load saved tasks and restore completion status

## Technologies and Concepts

- Java
- Object-Oriented Programming (OOP)
- Enums and encapsulation
- Collections (`List` / `ArrayList`)
- Java File I/O
- `LocalDate`
- Input validation
- Separation of model and service responsibilities

## Project Structure

```text
src/
├── app/
│   └── Main.java
├── model/
│   ├── Priority.java
│   ├── Task.java
│   └── TaskStatus.java
└── service/
    ├── TaskFileHandler.java
    └── TaskManager.java
```

### Core Classes

- **Task** - stores a task's title, description, priority, status, and due date and validates required fields.
- **TaskManager** - manages task operations including add, delete, edit, completion tracking, filtering, and title search.
- **TaskFileHandler** - saves tasks to a text file and restores saved task data.
- **Priority / TaskStatus** - enums used to represent task priority and completion state.
- **Main** - console-based test driver that demonstrates the backend functionality.

## My Contributions

My work focused on the core backend and task-management logic. I implemented and tested:

- Task creation and validation
- Task editing and deletion
- Complete/incomplete status tracking
- Priority and status filtering
- Title-based search
- File-based save/load persistence
- Restoration of saved completion status
- Console testing of task operations, filtering, searching, saving, and loading

## Running the Project

### Requirements

- Java JDK 17 or newer recommended

### Compile

From the project root:

```bash
javac -d out src/model/*.java src/service/*.java src/app/Main.java
```

### Run

```bash
java -cp out app.Main
```

The demo creates sample tasks, marks a task complete, prints filtered/search results, saves the tasks to `tasks.txt`, and loads them back from the file.

## Current Scope

This repository contains the backend/core implementation and a console test driver. The `Main` class notes that the larger course project was intended to connect this backend to a JavaFX user interface; that UI is not included in this repository package.

## File Persistence Note

The current persistence format uses commas to separate fields. Task titles and descriptions therefore should not contain commas in this version.

## What I Learned

This project strengthened my understanding of object-oriented design, separation of responsibilities, validation, collections, filtering/search logic, and file persistence in Java.

# Ragelite — AI Research & Development Platform

A Java Swing desktop application built as a Java Programming course project. It demonstrates core OOP concepts, collections/generics, multithreading, and database connectivity (JDBC) through a role-based research platform with user authentication and background job processing.

## Team
- Raj Bundela — Development
- Dhwani Sharma — Presentation
- Diksha Rai — Presentation

## Tech Stack
- Java (Swing GUI)
- SQLite (via JDBC) for persistence
- NetBeans IDE

## Features
- User Login & Registration with role-based access (Admin / Researcher)
- Secure password storage (SHA-256 hashing — no plaintext passwords stored)
- Role-specific Dashboard showing permissions
- Research Project management — create, list, and delete projects (full database-backed CRUD workflow)
- Background "Training Job" simulation using multithreading
- Persistent data storage using SQLite database, with per-operation JDBC connections (no shared/static connection state)

## OOP Concepts Used
| Concept | Where |
|---|---|
| Abstraction & Inheritance | `User` (abstract) → `Admin`, `Researcher` |
| Polymorphism | `getDashboardTitle()`, `getPermissions()` overridden per role |
| Interfaces & Generics | `CrudOperations<T>` implemented by `UserDAO`, `ProjectDAO` |
| Exception Handling | Custom `InvalidCredentialsException` |
| Collections | `List<User>`, `List<Project>`, `DefaultListModel` for permissions/projects |
| Multithreading & Synchronization | `SwingWorker` background job + `synchronized` methods in `JobCounter` |
| JDBC / Database | `DBConnection`, `UserDAO`, `ProjectDAO` using `PreparedStatement`, fresh connection per operation |
| Security | `PasswordUtil` — SHA-256 password hashing on registration and login |

## Project Structure

src/
  Main.java
  com/ragelite/
    model/ → User, Admin, Researcher, Role, Project
    db/ → DBConnection, UserDAO, ProjectDAO
    service/ → CrudOperations (generic interface)
    ui/ → LoginFrame, RegisterDialog, DashboardFrame, ProjectsFrame
    util/ → InvalidCredentialsException, JobCounter, PasswordUtil
lib/
  sqlite-jdbc.jar
nbproject/
build.xml
manifest.mf


## Requirements
- Java JDK 8 or above
- NetBeans IDE (recommended) or any Java IDE with Ant support
- `sqlite-jdbc.jar` (included in `lib/`)

## How to Run
1. Clone this repository.
2. Open the project folder in NetBeans (`File → Open Project`).
3. Make sure `lib/sqlite-jdbc.jar` is on the classpath (already configured in `nbproject/project.properties`).
4. Run `Main.java` (right-click → Run File), or use `ant run`.
5. Register a new user, then log in to access the role-based dashboard.
6. From the dashboard, click "Manage Projects" to create or remove research projects.

## Status
Core features (authentication with hashed passwords, role-based dashboard, Projects module with full CRUD, background job with synchronization, SQLite persistence) are implemented and working. Resource, Dataset, Training Job, and Experiment tables exist in the schema and are planned for future iterations.

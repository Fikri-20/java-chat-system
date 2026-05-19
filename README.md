# Java Chat System

A console-based chat system built with Object-Oriented Programming in Java.

## Features

- Create users (Regular or Admin)
- Send messages between users
- View messages received by a user
- Delete messages
- Broadcast messages (Admin only)
- List all users

## Classes

| Class | Description |
|-------|-------------|
| `User` | Represents a regular user with a name |
| `AdminUser` | Extends `User`, can broadcast to all users |
| `Message` | Stores sender, receiver, and content |
| `ChatSystem` | Manages users and messages |
| `Main` | Interactive menu loop |

## How to Run

```bash
javac *.java
java Main
```

## Menu Options

1. **Create User** - Add a new user (regular or admin)
2. **Send Message** - Send a message from one user to another
3. **View Messages** - See all messages received by a user
4. **Delete Message** - Remove a message by index
5. **Broadcast** - Admin sends a message to all users
6. **List All Users** - Show all registered users
7. **Exit** - Quit the program

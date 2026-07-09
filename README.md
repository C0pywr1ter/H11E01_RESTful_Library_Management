# Library Management System

A RESTful library management system built with Spring Boot (Server) and JavaFX (Client). This project demonstrates CRUD operations, filtering, and status management (checkout/return) for books.

## Project Structure

The project is divided into three main parts:
- **Server**: A Spring Boot application providing the REST API.
- **Client**: A JavaFX application that interacts with the server.
- **Common**: Shared models used by both server and client.

## Technologies Used

- **Java 17+**
- **Spring Boot 3.x** (REST Controller, Service Layer)
- **JavaFX** (Client UI)
- **Gradle** (Build System)

## Getting Started

### Prerequisites

- JDK 17 or higher
- Gradle (included via `gradlew`)

### Running the Server

1. Navigate to the project root.
2. Run the server using Gradle:
   ```bash
   ./gradlew bootRun
   ```
   The server will start on `http://localhost:8080`.

### Running the Client

1. Ensure the server is running.
2. Run the client using Gradle:
   ```bash
   ./gradlew run
   ```
   *Note: Ensure your `build.gradle` is configured to run the `de.tum.ise.Starter` class.*

## REST API Endpoints

The server exposes the following endpoints under `/books`:

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET`  | `/books` | Get all books. Supports optional query params: `author` and `genre`. |
| `POST` | `/books` | Create a new book. |
| `PUT`  | `/books/{id}` | Update an existing book. |
| `DELETE` | `/books/{id}` | Delete a book. |
| `POST` | `/books/{id}/checkout` | Checkout a book (sets status to `CHECKED_OUT`). |
| `POST` | `/books/{id}/return` | Return a book (sets status to `AVAILABLE`). |

## Features

- **CRUD Operations**: Add, update, view, and delete books.
- **Filtering**: Search books by author (partial match) and genre.
- **Borrowing Logic**: 
    - Books are `AVAILABLE` by default when created.
    - `checkout` is only possible if the book is `AVAILABLE`.
    - `return` is only possible if the book is `CHECKED_OUT`.
- **In-Memory Storage**: The server uses an in-memory list to store books (resets on restart).

## Model: Book

Each book has the following properties:
- `id` (UUID)
- `title` (String)
- `author` (String)
- `isbn` (String)
- `publishedYear` (int)
- `genre` (`FICTION`, `NON_FICTION`, `SCIENCE`, `FANTASY`, `MYSTERY`, `BIOGRAPHY`)
- `status` (`AVAILABLE`, `CHECKED_OUT`)

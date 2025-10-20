# CollabNotes - Real-time Collaborative Notes App

## Project Overview

CollabNotes is a feature-rich, real-time collaborative note-taking application built using Spring Boot for the backend and React for the frontend. This application allows users to create, manage, and organize their notes efficiently while providing a seamless user experience.

## Features

- **User Authentication**: Users can log in to access their notes. The application uses mock JWT tokens for authentication.
- **Note Management**: Users can create, read, update, and delete their notes.
- **Note Organization**: Notes can be categorized and pinned for easy access.
- **Search & Filtering**: Users can search for notes by title or filter them by category.
- **Personalization**: Users can switch between light and dark themes, with preferences saved.
- **Data Persistence**: Notes and user settings are stored in `localStorage`, ensuring availability even after a refresh.

## Project Structure

```
collaborative-notes-backend
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── collaborative_notes_app
│   │   │               ├── CollaborativeNotesAppApplication.java
│   │   │               ├── controller
│   │   │               │   ├── AuthController.java
│   │   │               │   ├── NoteController.java
│   │   │               │   └── CategoryController.java
│   │   │               ├── service
│   │   │               │   ├── AuthService.java
│   │   │               │   ├── NoteService.java
│   │   │               │   └── CategoryService.java
│   │   │               ├── model
│   │   │               │   ├── Note.java
│   │   │               │   ├── User.java
│   │   │               │   └── Category.java
│   │   │               ├── repository
│   │   │               │   ├── NoteRepository.java
│   │   │               │   └── UserRepository.java
│   │   │               ├── dto
│   │   │               │   ├── NoteDto.java
│   │   │               │   └── AuthRequest.java
│   │   │               ├── config
│   │   │               │   └── WebConfig.java
│   │   │               ├── exception
│   │   │               │   └── ApiExceptionHandler.java
│   │   │               └── util
│   │   │                   └── MockJwtUtil.java
│   │   └── resources
│   │       ├── application.properties
│   │       └── data
│   │           └── notes.json
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── collaborative_notes_app
│                       └── CollaborativeNotesAppApplicationTests.java
├── pom.xml
├── .gitignore
└── README.md
```

## Setup Instructions

1. **Clone the Repository**: 
   ```
   git clone <repository-url>
   cd collaborative-notes-backend
   ```

2. **Build the Project**: 
   Ensure you have Maven installed, then run:
   ```
   mvn clean install
   ```

3. **Run the Application**: 
   Use the following command to start the Spring Boot application:
   ```
   mvn spring-boot:run
   ```

4. **Access the Application**: 
   Open your browser and navigate to `http://localhost:8080` to access the backend API.

## Usage Guidelines

- **Authentication**: Use the `/login` endpoint to authenticate users. Mock credentials can be used for testing.
- **Notes Management**: Access the `/notes` endpoint to perform CRUD operations on notes.
- **Categories Management**: Use the `/categories` endpoint to manage note categories.

## Contributing

Contributions are welcome! Please submit a pull request or open an issue for any enhancements or bug fixes.

## License

This project is licensed under the MIT License. See the LICENSE file for more details.
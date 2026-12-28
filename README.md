# Taskio Server

Taskio Server is the backend application for a Jira-like project management tool. It provides a robust REST API for managing users, projects, tasks, and comments, serving as the core engine for the Taskio platform.

> ⚠️ **Note**  
> This repository contains the **backend** part of a full-stack application.  
> 👉 Frontend repository: [Taskio Client](https://github.com/MustafaYavas/taskio-client)

## 🚀 Technologies Used

This project is built using a modern Java stack:

*   **Java 17**: The core programming language.
*   **Spring Boot 3**: Framework for building the application.
    *   **Spring Data JPA**: For database interactions.
    *   **Spring Security**: For authentication and authorization.
    *   **Spring Data Redis**: For caching.
*   **MySQL**: Relational database for persistent storage.
*   **Redis**: In-memory data store used for caching to improve performance.
*   **JWT (JSON Web Tokens)**: For secure stateless authentication.
*   **Swagger / OpenApi**: For API documentation and testing.
*   **Docker & Docker Compose**: For containerization and easy deployment.
*   **Maven**: Dependency management and build tool.

## 🛠️ How to Run (Docker)

The easiest way to run the application is using Docker Compose, which sets up the application along with MySQL and Redis containers.

### Prerequisites
*   [Docker](https://www.docker.com/get-started) installed.
*   [Docker Compose](https://docs.docker.com/compose/install/) installed.

### Steps

1.  **Clone the repository** and navigate to the project directory.

2.  **Start the services**:
    Run the following command to build and start the containers in detached mode:
    ```bash
    docker-compose up -d
    ```
    This will start:
    *   `taskio-mysql` (Port 3306)
    *   `taskio-redis` (Port 6379)
    *   `taskio-app` (Port 8080)

3.  **Access the Application**:
    *   API Base URL: `http://localhost:8080`
    *   Swagger UI (API Docs): `http://localhost:8080/swagger-ui.html`

4.  **Stop the services**:
    To stop the running containers:
    ```bash
    docker-compose down
    ```

For more detailed Docker instructions, environment variables, and troubleshooting, please refer to the [DOCKER.md](DOCKER.md) file.

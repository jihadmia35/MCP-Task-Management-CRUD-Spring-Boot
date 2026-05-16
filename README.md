# Task Manager MCP Server (MCP Servers Again)

This is a Spring Boot application that acts as a Model Context Protocol (MCP) server, providing task management capabilities. It connects to a PostgreSQL database (like Supabase) to manage tasks and exposes these operations as MCP tools over standard input/output (stdio).

## Features

The server provides the following MCP tools for interacting with tasks:
- `getAllTasks`: Get a list of all tasks.
- `getTaskById`: Get a specific task by its ID.
- `createTask`: Create a new task with a title and an optional description.
- `updateTask`: Update an existing task's title, description, and completion status.
- `deleteTask`: Delete a task by its ID.

## Tech Stack

- **Java 25**
- **Spring Boot 4.0.x**
- **Spring AI (MCP Server Integration)**
- **Spring Data JPA**
- **PostgreSQL Database**

## Prerequisites

- Java 25 or higher
- Maven
- A PostgreSQL database instance (e.g., Supabase)

## Configuration

The application requires a PostgreSQL database connection string to be provided via the `DB_URL` environment variable.

1. Set the following environment variable:
   ```bash
   export DB_URL="jdbc:postgresql://<your-db-host>:<port>/<dbname>?user=<your-username>&password=<your-password>"
   ```

## Running the Application

You can build and run the application using Maven:

```bash
mvn clean install
mvn spring-boot:run
```

Because this application is configured as an MCP server utilizing standard input/output (`spring.ai.mcp.server.stdio=true`), it will not start a typical web server on a port. Instead, it will listen on stdio for MCP protocol messages. This is the expected behavior when integrating with an MCP client.

## Client Integration (Stdio Method)

To use this server with an MCP client (such as Claude Desktop), you can configure the client to start the built jar file using the `java` command. 

First, make sure you have built the application using `mvn clean install` so that the `.jar` file is generated in the `target/` directory.

Then, add the following configuration to your client's settings file (e.g., `claude_desktop_config.json`):

```json
{
  "mcpServers": {
    "task-manager": {
      "command": "java",
      "args": [
        "-jar",
        "/home/user/target/MCP-Servers-Again-0.0.1-SNAPSHOT.jar"
      ],
      "env": {
        "DB_URL": "jdbc:postgresql://<your-db-host>:<port>/<dbname>?user=<your-username>&password=<your-password>"
      }
    }
  },
  "preferences": {}
}
```

*Note: You must include the `DB_URL` environment variable in the client configuration, substituting the placeholder values with your actual PostgreSQL database credentials.*

## Project Structure

- `src/main/java/bd/edu/seu/mcpserversagain/mcp/TaskMcpTools.java`: Contains the exposed MCP tools.
- `src/main/java/bd/edu/seu/mcpserversagain/model/Task.java`: JPA Entity representing a task.
- `src/main/java/bd/edu/seu/mcpserversagain/repository/TaskRepository.java`: JPA repository for database interactions.

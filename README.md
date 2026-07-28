# MagicFridgeAI 🧙‍♂️🧊

[![Build Status](https://img.shields.io/badge/build-passing-brightgreen)](https://github.com/luizf-lf/MagicFridgeAI)
[![Java Version](https://img.shields.io/badge/java-17-blue)](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green)](https://spring.io/projects/spring-boot)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

**MagicFridgeAI** is a smart recipe assistant powered by the Gemini API. Simply tell it the ingredients you have, and it will conjure up delicious recipe ideas for you!

## ✨ Features

*   **AI-Powered Recipes:** Get creative recipe suggestions from a powerful AI based on your available ingredients.
*   **Simple REST API:** Easy to integrate with any frontend or mobile application.
*   **Database Integration:** Stores ingredient and recipe data.
*   **Containerized:** Ready to run with Docker for easy setup and deployment.

## 🛠️ Technologies Used

*   **Backend:** Java 17, Spring Boot 3
*   **API:** RESTful, Documented with Swagger (SpringDoc)
*   **Database:** PostgreSQL with Flyway for migrations
*   **AI:** Google Gemini API
*   **Build:** Maven
*   **Containerization:** Docker & Docker Compose

## 🚀 Getting Started

Follow these instructions to get the project up and running on your local machine.

### Prerequisites

*   JDK 17 or newer
*   Maven 3.8+
*   Docker (optional, for containerized setup)
*   A Gemini API Key

### 1. Clone the Repository

```bash
git clone https://github.com/luizfernandoOliveiraa/MagicFridge-AI.git
cd MagicFridgeAI
```

### 2. Environment Configuration

To run the application, you need to configure your database credentials and your Gemini API key. The recommended way is to use environment variables.

You can create a `.env` file in the root of the project (this file is ignored by Git) and place your variables there. The `docker-compose.yml` is already configured to load it.

**Example `.env` file:**
```
# PostgreSQL Database Configuration
DB_URL=jdbc:postgresql://db:5432/magicfridge
DB_USER=admin
DB_PASSWORD=admin

# Gemini API Key
GEMINI_API_KEY=YOUR_GEMINI_API_KEY
```

Alternatively, you can modify the `src/main/resources/application.properties` file directly, but be careful not to commit sensitive information.

**`application.properties`:**
```properties
# Database Configuration
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}

# Gemini API Configuration
gemini.api.key=${GEMINI_API_KEY}
```

### 3. Running the Application

#### Using Docker Compose (Recommended)
The easiest way to get everything running, including the database.

```bash
docker-compose up --build
```

This command will build the application image, start a PostgreSQL container, and run the application, connecting it to the database using the variables from your `.env` file.

#### Using Maven
If you prefer to run the application directly using Maven, make sure you have a PostgreSQL instance running and have exported the environment variables.

```bash
export DB_URL=jdbc:postgresql://localhost:5432/magicfridge
export DB_USER=admin
export DB_PASSWORD=admin
export GEMINI_API_KEY=YOUR_GEMINI_API_KEY

./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`.

## 📖 API Documentation

The API is documented using **Swagger**. Once the application is running, you can explore and test the endpoints interactively in your browser.

*   **Swagger UI:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

### Main Endpoint

#### `POST /api/recipes`
Generates a recipe based on the provided ingredients.

**Request Body:**
```json
{
  "ingredients": ["chicken breast", "broccoli", "garlic", "soy sauce"]
}
```

**Example Response:**
```json
{
  "recipe": "Here is a delicious recipe for Chicken and Broccoli Stir-fry..."
}
```

## 🗄️ Database Migrations

Database schema and initial data are managed by **Flyway**. Migration scripts are located in `src/main/resources/db/migration`.

When the application starts, Flyway automatically checks for new migration scripts and applies them to the database, ensuring the schema is always up-to-date.

## 🐳 Dockerization

A `Dockerfile` is provided to containerize the application, and a `docker-compose.yml` orchestrates the application and database services.

*   **`Dockerfile`**: Defines the steps to build a lightweight, production-ready image for the Spring Boot application.
*   **`docker-compose.yml`**: Sets up the full application environment, including the `magicfridgeai` service and a `postgres` database service.

## 🤝 Contributing

Contributions are what make the open-source community such an amazing place to learn, inspire, and create. Any contributions you make are **greatly appreciated**.

1.  Fork the Project
2.  Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3.  Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4.  Push to the Branch (`git push origin feature/AmazingFeature`)
5.  Open a Pull Request

## 📄 License

Distributed under the MIT License. See `LICENSE` for more information.

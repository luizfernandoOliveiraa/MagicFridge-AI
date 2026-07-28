# MagicFridgeAI 🧙‍♂️🧊

[![Build Status](https://img.shields.io/badge/build-passing-brightgreen)](https://github.com/luizf-lf/MagicFridgeAI)
[![Java Version](https://img.shields.io/badge/java-17-blue)](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green)](https://spring.io/projects/spring-boot)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

**MagicFridgeAI** is a smart recipe assistant powered by the Gemini API. Simply tell it the ingredients you have, and it will conjure up delicious recipe ideas for you!

## ✨ Features

*   **AI-Powered Recipes:** Get creative recipe suggestions from a powerful AI based on your available ingredients.
*   **Simple REST API:** Easy to integrate with any frontend or mobile application.
*   **Database Integration:** Stores ingredient and recipe data (feature in development).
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

### 2. Configure the Application

You need to provide your Gemini API key. Open the `src/main/resources/application.properties` file and add your key:

```properties
# Gemini API Configuration
gemini.api.key=YOUR_GEMINI_API_KEY
```

### 3. Running the Application

#### Using Maven
You can run the application directly using the Spring Boot Maven plugin:

```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`.

#### Using Docker Compose
The easiest way to get everything running, including the database.

```bash
docker-compose up --build
```

This command will build the application image, start a PostgreSQL container, and run the application, connecting it to the database.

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

When the application starts, Flyway automatically checks for new migration scripts and applies them to the database, ensuring the schema is always up-to-date. A sample migration `V2__insert_initial_data.sql` is included to populate the database with some initial ingredients.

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

# JamYaps

## Project Description
An application that allows users to write and share reviews and share personal opinions of music, from full albums to individual tracks. The purpose of the project is to build a social hub for music conversations. 
Its potential impact lies in the creation of deeper connections between people through music. JamYaps is a Java-based application built with JavaFX, Hibernate ORM, PostgreSQL, and a custom Spotify API integration module.
The project provides a graphical interface, local database storage, and the ability to access Spotify data such as tracks, albums, artists, shows, and episodes using both application and user authentication flows. 
The project also includes automated startup of Docker containers (e.g., PostgreSQL) using docker-compose-maven-plugin. 

## Contributors
 - Maryna Korolova 
 - Jasen Drileck
 - David Vill
 - Carlos Corral

## Features
 - Retrieve Spotify information:
     - Tracks
     - Albums
     - Artists
     - Podcast Shows
     - Podcast Episodes
 - OAuth-based authentication (Application + Client tokens)
 - Search & recommendations using Spotify API
 - Pagination support through a generic `Paging<T>` model
 - JavaFX-based user interface
 - Hibernate ORM integration
 - Automatic Docker startup via Maven plugin (for PostgreSQL)


## Technologies Used
- Java 24
- JavaFX 21
- Gson
- Hibernate ORM
- PostgreSQL
- Jersey (JAX-RS)
- JUnit 4/5 & TestNG
- Maven
- Docker Compose (optional for PostgreSQL)
- Spotify Web API


## Get Started

### Prerequisites
 - [Java 24](https://www.oracle.com/java/technologies/downloads/)
 - [Maven 3+](https://maven.apache.org/download.cgi)
 - [Docker](https://www.docker.com/)
 - [Docker Compose](https://docs.docker.com/compose/)
 - An active internet connection (Spotify API access)
 - [Credentials to authenticate with Spotify](https://developer.spotify.com/documentation/web-api)

### Run the Project

Clone the repository from GitHub:

```bash
git clone https://github.com/UTSA-CS-3443-Fall25/7.The_Cooler-The_Group.git
cd 7.The_Cooler-The_Group
```

Configure your Spotify credentials.
Inside the project, create an `env` package under `src/main/java/org/example/jamyaps/`:

```bash
mkdir src/main/java/org/example/jamyaps/env
```

Create a class named `httpConnection.java` inside this package:

```bash
touch src/main/java/org/example/jamyaps/env/httpConnection.java
```

Add the following fields to the class:

```java
public class httpConnection {
    public static final String TOKEN_URL = "https://accounts.spotify.com/api/token";
    public static final String BASE_URL = "https://api.spotify.com/v1";
    public static final String CLIENT_ID = "YOUR_CLIENT_ID";
    public static final String CLIENT_SECRET = "YOUR_CLIENT_SECRET";
}
```

Run the JavaFX application using Maven (Docker daemon must run before execution of this command):

```bash
mvn javafx:run
```

## Known Issues
- Slow
- Spotify API rate limits may restrict the number of requests.
- Client authentication flow requires manual approval during OAuth.
- Docker plugin may fail if the Docker daemon is not running before Maven executes.
- Internet connection is mandatory for the application to function.

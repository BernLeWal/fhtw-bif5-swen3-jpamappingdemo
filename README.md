# JPA (Java Persistency API) with PostgreSQL

A sample showing how to use JPA with PostgreSQL in a SpringBoot application.

## Prerequisites

* Java 21 JDK + Maven
* docker environment (for running the PostgreSQL database server)

## Startup

### PostgreSQL + pgAdmin + SpringBoot (via docker-compose)
Start the docker-compose file
```shell
docker compose up -d
```
and then debug through the application.

Use the pgAdmin GUI for the PostgreSQL server at http://localhost:5050/

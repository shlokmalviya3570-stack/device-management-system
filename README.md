# device-management-system
device-management-system


Dockerized Execution (Production-Ready)
This method uses the provided Dockerfiles and Nginx configuration to create an isolated, multi-stage production environment.

Backend Docker Architecture
The backend uses a Multi-stage Build to minimize image size:

Build Stage: Uses maven:3.9-eclipse-temurin-21 to compile the source code into a .jar file.

Runtime Stage: Uses a slim eclipse-temurin:21-jre-alpine image. It runs under a non-root spring user for enhanced security.

Frontend Docker Architecture
The frontend also utilizes a two-stage approach:

Build Stage: Uses node:20-alpine to compile the Angular application into production-ready static files.

Serve Stage: Uses nginx:1.25-alpine. It injects a custom nginx.conf that acts as a Reverse Proxy, routing /api/ traffic to the backend while serving Angular files on /.

How to Run with Docker Compose
From the root directory, ensure docker-compose.yml is present.

Execute the following command:

Bash
docker-compose up --build
Access Points:

Web Application: http://localhost (Port 80)

API Endpoints: http://localhost/api

Health Check: http://localhost/health

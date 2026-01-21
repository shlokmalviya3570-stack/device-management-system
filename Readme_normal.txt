Device Management System (NMS)
1. Normal Application Execution (Development Mode)
This method requires manual installation of Java 21, Maven, Node.js, and Angular CLI on your local machine.

Backend (Spring Boot)
Navigate to the /backend directory.

Ensure you have Maven installed and run: mvn clean install

Run the application: mvn spring-boot:run

Port: 8080

Database: H2 (In-memory) available at /h2-console

Frontend (Angular 18)
Navigate to the /frontend directory.

Install dependencies: npm install

Start the development server: ng serve

Port: 4200

Proxy: Ensure requests to /api are redirected to localhost:8080.
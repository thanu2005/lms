Librario - Milestone 1 (Backend + Frontend)
------------------------------------------

This archive contains:
- backend/  -> Spring Boot 3 application (H2 in-memory DB for quick run)
- frontend/ -> React + Vite frontend

How to run:

1) Backend
   - Requirements: Java 17+, Maven
   - From /backend:
       mvn clean install
       mvn spring-boot:run
   - The backend starts on http://localhost:8080
   - H2 console: http://localhost:8080/h2-console (JDBC URL shown in application.properties)

   Default seeded admin:
     email: admin@librario.com
     password: admin123

2) Frontend
   - Requirements: Node 18+, npm
   - From /frontend:
       npm install
       npm run dev
   - Frontend runs on http://localhost:5173 and talks to backend at http://localhost:8080

Included user-uploaded milestones doc (if present): /mnt/data/Library Management-Milestones (1).docx

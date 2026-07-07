# QMessenger Service (mock providers)
## Prerequisites
- Java 21, Maven, Docker (optional)
## Quick run (Docker)
1. Build jar:
   mvn clean package -DskipTests
2. Build and up:
   docker-compose up --build
Service will be available at http://localhost:8998
## Endpoints
POST /api/qm/send
GET  /api/qm/status/{id}
GET  /api/qm/templates
## Example send (email):
curl -X POST http://localhost:8998/api/qm/send \
 -H "Content-Type: application/json" \
 -d '{"channel":"email","to":"user@example.com","subject":"Test","body":"Hello {{name}}","params":{"name":"Ahmad"}}'

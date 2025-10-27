# note-management-system-180219-180283

Notes Backend (Spring Boot) - CRUD API with H2 and Swagger

How to run:
- From the notes_backend folder:
  ./gradlew bootRun
- The server starts on port 3001.

Swagger/OpenAPI:
- Swagger UI: http://localhost:3001/swagger-ui.html
- OpenAPI JSON: http://localhost:3001/api-docs

Health/Docs:
- Health: http://localhost:3001/health
- Docs redirect: http://localhost:3001/docs

CRUD Endpoints (base: /api/notes):
- POST /api/notes
- GET /api/notes
- GET /api/notes/{id}
- PUT /api/notes/{id}
- DELETE /api/notes/{id}

Note fields:
- id (Long), title (required), content (optional), createdAt, updatedAt

Example curl:
- Create:
  curl -X POST http://localhost:3001/api/notes \
    -H "Content-Type: application/json" \
    -d '{"title":"Shopping List","content":"Eggs, Milk"}'
- List:
  curl http://localhost:3001/api/notes
- Get:
  curl http://localhost:3001/api/notes/1
- Update:
  curl -X PUT http://localhost:3001/api/notes/1 \
    -H "Content-Type: application/json" \
    -d '{"title":"Updated","content":"More items"}'
- Delete:
  curl -X DELETE http://localhost:3001/api/notes/1

Validation:
- Missing title returns 400 with body like: {"title":"title is required"}

Notes:
- Uses H2 in-memory DB, no external setup needed.
- Hibernate auto-creates schema (ddl-auto=update).

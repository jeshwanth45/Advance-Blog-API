# Advanced Blog API (Spring Boot)

Features:
- MySQL/H2 support (H2 enabled by default for quick testing)
- JWT authentication (register/login)
- Entities: User, Role, Post, Comment, Tag
- Advanced relationships: Many-to-Many (Post-Tag), One-to-Many (Post-Comment), Many-to-Many (User-Role)
- Flyway migration (basic script included)

## Run locally (H2)
1. Java 17+ and Maven installed.
2. mvn spring-boot:run
3. H2 console: http://localhost:8080/h2-console (jdbc:h2:mem:blogdb)

## Auth endpoints (example)
- POST /api/auth/register  { "username":"alice", "password":"pass" }
- POST /api/auth/login     { "username":"alice", "password":"pass" }
Use returned token as `Authorization: Bearer <token>` for protected endpoints.

## Posts
- CRUD at /api/posts
- Comments at /api/comments


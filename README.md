# Saikruthi Gorra Portfolio - Spring Boot + MySQL + Tailwind CSS

A production-ready Java Spring Boot portfolio application for **Saikruthi Gorra** with:

- Public portfolio rendered with Thymeleaf and Tailwind CSS
- Enterprise-style UI animations: hero entrance motion, floating cards, scroll reveal, animated gradients, button shine, and cursor spotlight cards
- Dynamic project section loaded from MySQL through Spring Data JPA
- Protected `/admin` dashboard with Spring Security
- CRUD forms for projects: title, tech stack, description, GitHub link, and display order
- Initial database seeding for three core projects
- Dockerfile and `render.yaml` for cloud deployment

---

## Tech Stack

- Java 17
- Spring Boot 3.3.x
- Spring MVC + Thymeleaf
- Spring Data JPA / Hibernate
- MySQL
- Spring Security
- Maven
- Tailwind CSS 3 + `frontend-maven-plugin`
- Docker

---

## Project Structure

```text
src/main/java/com/saikruthi/portfolio
├── PortfolioApplication.java
├── config
│   ├── DataInitializer.java
│   └── SecurityConfig.java
├── controller
│   ├── AdminProjectController.java
│   ├── AuthController.java
│   └── HomeController.java
├── exception
│   └── ProjectNotFoundException.java
├── model
│   └── Project.java
├── repository
│   └── ProjectRepository.java
└── service
    ├── ProjectService.java
    └── ProjectServiceImpl.java

src/main/resources
├── application.properties
├── application-prod.properties
├── static
│   ├── css
│   │   ├── input.css
│   │   └── app.css
│   └── js
│       └── animations.js
└── templates
    ├── index.html
    ├── login.html
    ├── error.html
    └── admin
        ├── projects.html
        └── project-form.html
```
project link : https://saikruthi-portfolio.onrender.com
---


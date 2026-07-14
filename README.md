# Saikruthi Gorra Portfolio - Spring Boot + MySQL + Tailwind CSS

A production-ready Java Spring Boot portfolio application for **Saikruthi Gorra** with:

- Public portfolio rendered with Thymeleaf and Tailwind CSS
- Enterprise-style UI animations: hero entrance motion, floating cards, scroll reveal, animated gradients, button shine, and cursor spotlight cards
- Dynamic project section loaded from MySQL through Spring Data JPA
- Protected `/admin` dashboard with Spring Security
- Admin-editable website content/CMS page for hero text, career headline, section descriptions, education, skills, CTA buttons, and footer
- CRUD forms for experiences: role, organization, location, type, period, summary, highlights, and display order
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
│   ├── AdminContentController.java
│   ├── AdminExperienceController.java
│   ├── AdminProjectController.java
│   ├── AuthController.java
│   └── HomeController.java
├── exception
│   └── ProjectNotFoundException.java
├── model
│   ├── Experience.java
│   ├── PortfolioContent.java
│   └── Project.java
├── repository
│   ├── ExperienceRepository.java
│   ├── PortfolioContentRepository.java
│   └── ProjectRepository.java
└── service
    ├── ExperienceService.java
    ├── ExperienceServiceImpl.java
    ├── PortfolioContentService.java
    ├── PortfolioContentServiceImpl.java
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
        ├── content-form.html
        ├── experience-form.html
        ├── experiences.html
        ├── projects.html
        └── project-form.html
```

---

## Environment Variables

The app reads deployment-sensitive values from environment variables.

| Variable | Required in production | Description |
|---|---:|---|
| `DB_URL` | Yes | MySQL JDBC URL |
| `DB_USERNAME` | Yes | MySQL username |
| `DB_PASSWORD` | Yes | MySQL password |
| `ADMIN_USERNAME` | Recommended | Admin username. Defaults to `admin`. |
| `ADMIN_PASSWORD` | Yes | Admin password. Never deploy with the default. |
| `LINKEDIN_URL` | Recommended | CTA link for business inquiries. |
| `GITHUB_URL` | Recommended | CTA link for technical proof. |
| `APP_SEED_ENABLED` | No | Defaults to `true`. Seeds starter projects only if the table is empty. |
| `JPA_DDL_AUTO` | No | Defaults to `update`. Use `validate` after managing schema separately. |
| `SPRING_PROFILES_ACTIVE` | Recommended | Use `prod` in cloud deployments. |

Copy `.env.example` and adjust values for your machine or cloud platform.

---

## Local MySQL Setup

Create a local database user/database, or allow the JDBC URL to create the database if your MySQL user has permission.

```sql
CREATE DATABASE IF NOT EXISTS saikruthi_portfolio;
CREATE USER IF NOT EXISTS 'portfolio_user'@'%' IDENTIFIED BY 'strong_password_here';
GRANT ALL PRIVILEGES ON saikruthi_portfolio.* TO 'portfolio_user'@'%';
FLUSH PRIVILEGES;
```

Example local environment:

```bash
export DB_URL='jdbc:mysql://localhost:3306/saikruthi_portfolio?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC'
export DB_USERNAME='portfolio_user'
export DB_PASSWORD='strong_password_here'
export ADMIN_USERNAME='admin'
export ADMIN_PASSWORD='replace_with_a_strong_password'
export LINKEDIN_URL='https://www.linkedin.com/in/saikruthigorra/'
export GITHUB_URL='https://github.com/saikruthigorra'
```

On Windows PowerShell:

```powershell
$env:DB_URL='jdbc:mysql://localhost:3306/saikruthi_portfolio?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC'
$env:DB_USERNAME='portfolio_user'
$env:DB_PASSWORD='strong_password_here'
$env:ADMIN_USERNAME='admin'
$env:ADMIN_PASSWORD='replace_with_a_strong_password'
```

---

## Build and Run Locally

### 1. Prerequisites

Install:

- Java 17+
- Maven 3.9+
- MySQL 8+

You do **not** need Node.js installed manually for the Maven build. The `frontend-maven-plugin` downloads Node/npm and builds Tailwind CSS during `generate-resources`.

### 2. Build the JAR

```bash
mvn clean package
```

This command:

1. Downloads Java dependencies.
2. Installs Node/npm through Maven.
3. Runs `npm ci` using `package-lock.json`.
4. Builds Tailwind CSS into `src/main/resources/static/css/app.css`.
5. Creates the executable Spring Boot JAR in `target/`.

### 3. Run the JAR

```bash
java -jar target/saikruthi-portfolio-0.0.1-SNAPSHOT.jar
```

Open:

- Public portfolio: <http://localhost:8080/>
- Admin login: <http://localhost:8080/login>
- Admin dashboard: <http://localhost:8080/admin>

---

## Admin Dashboard

The `/admin` route is protected by Spring Security.

Default local credentials are:

```text
Username: admin
Password: ChangeMeNow!
```

> Important: Set `ADMIN_PASSWORD` before deployment. The application logs a warning when the default password is used.

Admin features:

- Edit website/home page content from `/admin/content`
- Update hero heading, hero description, profile snapshot, section introductions, education, skills, CTA buttons, and footer
- Add, edit, reorder, and delete experience entries
- List all projects
- Create project
- Edit project
- Delete project
- Control display order

All admin forms include server-side validation and CSRF protection.

---

## Database Seeding

`DataInitializer` inserts one editable career-focused website content record when the `portfolio_content` table is empty.

It also inserts one starter experience entry when the `experiences` table is empty.

It also inserts these three projects on first startup **only when the `projects` table is empty**:

1. Portfolio Website
2. Fraud Detection System
3. ChildGuard System

To disable seeding:

```bash
export APP_SEED_ENABLED=false
```

---

## Tailwind CSS Workflow

Source CSS:

```text
src/main/resources/static/css/input.css
```

Compiled CSS:

```text
src/main/resources/static/css/app.css
```

Manual Tailwind development workflow:

```bash
npm install
npm run watch:css
```

Production/minified build:

```bash
npm run build:css
```

The Maven build already runs the production CSS build automatically.

---

## Docker Build and Run

Build the image:

```bash
docker build -t saikruthi-portfolio .
```

Run it:

```bash
docker run --rm -p 8080:8080 \
  -e DB_URL='jdbc:mysql://host.docker.internal:3306/saikruthi_portfolio?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC' \
  -e DB_USERNAME='portfolio_user' \
  -e DB_PASSWORD='strong_password_here' \
  -e ADMIN_PASSWORD='replace_with_a_strong_password' \
  saikruthi-portfolio
```

---

## Deploy to Render

This repository includes `render.yaml` and a Dockerfile.

### Steps

1. Push the project to GitHub.
2. Create or connect a MySQL database provider. Render's native database offering is commonly PostgreSQL, so for this MySQL-based app use an external MySQL provider such as Railway MySQL, Aiven, a managed cloud MySQL instance, or another MySQL-compatible host.
3. In Render, create a new Blueprint from this repo or create a Docker Web Service.
4. Set these environment variables in Render:

```text
SPRING_PROFILES_ACTIVE=prod
DB_URL=jdbc:mysql://YOUR_MYSQL_HOST:3306/YOUR_DB?useSSL=true&serverTimezone=UTC
DB_USERNAME=YOUR_DB_USERNAME
DB_PASSWORD=YOUR_DB_PASSWORD
ADMIN_USERNAME=admin
ADMIN_PASSWORD=YOUR_STRONG_ADMIN_PASSWORD
LINKEDIN_URL=https://www.linkedin.com/in/saikruthigorra/
GITHUB_URL=https://github.com/saikruthigorra
APP_SEED_ENABLED=true
JPA_DDL_AUTO=update
```

5. Deploy. Render will build the Docker image and start the Spring Boot app.
6. Visit the public URL, then open `/admin` to manage portfolio projects.

---

## Deploy to Railway

Railway can host both the app and MySQL.

### Option A: Dockerfile deployment

1. Push the project to GitHub.
2. Create a new Railway project.
3. Add a MySQL service.
4. Add an app service from your GitHub repo.
5. Railway will detect the Dockerfile.
6. Set app variables:

```text
SPRING_PROFILES_ACTIVE=prod
DB_URL=jdbc:mysql://${{MySQL.MYSQLHOST}}:${{MySQL.MYSQLPORT}}/${{MySQL.MYSQLDATABASE}}?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
DB_USERNAME=${{MySQL.MYSQLUSER}}
DB_PASSWORD=${{MySQL.MYSQLPASSWORD}}
ADMIN_USERNAME=admin
ADMIN_PASSWORD=YOUR_STRONG_ADMIN_PASSWORD
LINKEDIN_URL=https://www.linkedin.com/in/saikruthigorra/
GITHUB_URL=https://github.com/saikruthigorra
APP_SEED_ENABLED=true
JPA_DDL_AUTO=update
```

7. Deploy and open the generated Railway domain.

### Option B: Maven buildpack deployment

If Railway uses a Java buildpack instead of Docker, set:

```text
BUILD_COMMAND=mvn clean package -DskipTests
START_COMMAND=java -Dserver.port=$PORT -jar target/saikruthi-portfolio-0.0.1-SNAPSHOT.jar
```

---

## Important Production Notes

- Always set a strong `ADMIN_PASSWORD`.
- Use HTTPS in front of the app. Render/Railway provide HTTPS on public domains.
- Keep `spring.jpa.open-in-view=false`, already configured.
- Use `JPA_DDL_AUTO=update` for quick portfolio deployments. For stricter enterprise environments, manage schema changes through Flyway/Liquibase and set `JPA_DDL_AUTO=validate`.
- Keep MySQL credentials in environment variables, never in source control.
- Update `LINKEDIN_URL` and `GITHUB_URL` if your real profile handles differ from the defaults.

---

## Main Routes

| Route | Access | Description |
|---|---|---|
| `/` | Public | Portfolio home page |
| `/login` | Public | Admin login form |
| `/admin` | Protected | Redirects to project dashboard |
| `/admin/content` | Protected | Edit website text/content shown on the public home page |
| `/admin/experiences` | Protected | List/manage experience entries |
| `/admin/experiences/new` | Protected | Add experience form |
| `/admin/projects` | Protected | List/manage projects |
| `/admin/projects/new` | Protected | Create project form |
| `/admin/projects/{id}/edit` | Protected | Edit project form |

---

## License

This project is generated for Saikruthi Gorra's portfolio use. Customize and deploy freely.

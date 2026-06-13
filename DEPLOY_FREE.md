# Free Deployment Guide

This project is a Java Spring Boot + MySQL portfolio app. The simplest zero-cost setup is:

```text
GitHub repo -> Render free Docker web service -> TiDB Cloud Serverless free MySQL-compatible database
```

Free hosting usually has limits. The Render free web service may sleep when inactive, so the first request after inactivity can be slow. This is acceptable for a portfolio/demo site.

---

## 1. Push code to GitHub

Create a new GitHub repository named:

```text
saikruthi-portfolio
```

Do not add a README from GitHub because this project already includes one.

From the project folder:

```bash
git init
git add .
git commit -m "Initial commit - Spring Boot portfolio"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/saikruthi-portfolio.git
git push -u origin main
```

Replace `YOUR_USERNAME` with your GitHub username.

Important: never push `.env` files. This project has `.gitignore` configured to ignore them.

---

## 2. Create free MySQL-compatible database on TiDB Cloud

1. Go to TiDB Cloud.
2. Create a free Serverless cluster.
3. Create a database/user if prompted.
4. Copy the connection details:
   - host
   - port
   - database name
   - username
   - password

Your JDBC URL will look similar to this:

```text
jdbc:mysql://YOUR_TIDB_HOST:4000/YOUR_DATABASE?useSSL=true&serverTimezone=UTC
```

If TiDB gives you a full Java/JDBC connection string, use that exact string as `DB_URL`.

---

## 3. Deploy free on Render

1. Go to Render.
2. Click **New +**.
3. Choose **Web Service**.
4. Connect your GitHub repository.
5. Select **Docker** runtime/environment.
6. Choose the **Free** instance type.
7. Add these environment variables:

```text
SPRING_PROFILES_ACTIVE=prod
JAVA_TOOL_OPTIONS=-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0
DB_URL=jdbc:mysql://YOUR_TIDB_HOST:4000/YOUR_DATABASE?useSSL=true&serverTimezone=UTC
DB_USERNAME=YOUR_TIDB_USERNAME
DB_PASSWORD=YOUR_TIDB_PASSWORD
ADMIN_USERNAME=admin
ADMIN_PASSWORD=YOUR_STRONG_ADMIN_PASSWORD
LINKEDIN_URL=https://www.linkedin.com/in/saikruthi-gorra/
GITHUB_URL=https://github.com/YOUR_USERNAME
APP_SEED_ENABLED=true
JPA_DDL_AUTO=update
```

8. Click **Deploy Web Service**.

After deployment:

```text
Public site: https://your-app-name.onrender.com
Admin:       https://your-app-name.onrender.com/admin
```

---

## 4. First login

Use:

```text
Username: admin
Password: the ADMIN_PASSWORD you added in Render
```

After login, you can add/edit/delete projects from the dashboard.

---

## 5. Free deployment notes

- Free apps can sleep when inactive.
- First request after sleep can be slower.
- Keep database credentials only in Render environment variables.
- Do not commit `.env` files to GitHub.
- If deployment fails due to memory, keep `JAVA_TOOL_OPTIONS` exactly as shown above.

---

## 6. Common errors

### Access denied for database user

Check:

```text
DB_USERNAME
DB_PASSWORD
```

### Communications link failure

Check:

```text
DB_URL host, port, SSL options
```

### Admin login not working

Check:

```text
ADMIN_USERNAME
ADMIN_PASSWORD
```

Then redeploy/restart the Render service.

### Site opens but no projects show

Check:

```text
APP_SEED_ENABLED=true
JPA_DDL_AUTO=update
```

Also check Render logs for database connection errors.

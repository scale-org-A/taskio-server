# 🚢 Docker Deployment Guide

This document explains how to run the Taskio Server application using Docker.

## Requirements

- [Docker](https://www.docker.com/get-started) (version 20.10+)
- [Docker Compose](https://docs.docker.com/compose/install/) (version 2.0+)

## Quick Start

### 1. Clone or Download the Project

```bash
cd c:\ai-projects\Taskio-server
```

### 2. Start Docker Containers

```bash
docker-compose up -d
```

This command will:
- Start MySQL 8.0 database
- Start Redis 7 cache server
- Build and start the Spring Boot application

### 3. Log Control

To view all service logs:
```bash
docker-compose logs -f
```

To view only application logs:
```bash
docker-compose logs -f app
```

### 4. Access the Application

After the application starts successfully:
- **API**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html

## Environment Variables (Optional)

You can create a `.env` file in the project root directory to customize sensitive information:

```env
# MySQL
MYSQL_ROOT_PASSWORD=your_secure_root_password
MYSQL_PASSWORD=your_secure_password

# JWT
JWT_SECRET=your_base64_encoded_secret_key
JWT_EXPIRATION_MS=86400000
```

## Useful Commands

### Stop Containers

```bash
docker-compose down
```

### Stop Containers and Remove Volumes

⚠️ **Warning**: This command will remove all database data!

```bash
docker-compose down -v
```

### Rebuild the Application

After code changes:

```bash
docker-compose up -d --build app
```

### Container Status Control

```bash
docker-compose ps
```

### Connect to MySQL

```bash
docker exec -it taskio-mysql mysql -u taskio -p
# Password: taskio_password (or the password you set in the .env file)
```

### Connect to Redis

```bash
docker exec -it taskio-redis redis-cli
```

## Troubleshooting

### Application Not Starting

1. Check if all containers are running:
   ```bash
   docker-compose ps
   ```

2. Check if MySQL and Redis are healthy:
   ```bash
   docker-compose ps
   ```

3. Check application logs:
   ```bash
   docker-compose logs app
   ```

### Port Conflict

If ports 3306, 6379, or 8080 are already in use, you can change the port mappings in the `docker-compose.yml` file:

```yaml
ports:
  - "3307:3306"  # MySQL for different port
  - "6380:6379"  # Redis for different port
  - "8081:8080"  # Application for different port
```

### Database Connection Error

Make sure the MySQL container is fully started:
```bash
docker-compose logs mysql
```

If necessary, restart the containers:
```bash
docker-compose restart
```

## Production Deployment

For production environment:

1. Use strong passwords in the `.env` file
2. Change the JWT secret key
3. Set `spring.jpa.show-sql=false` in the `application-docker.properties` file
4. Consider using a reverse proxy (nginx)
5. Add SSL/TLS certificate
6. Create a volume backup strategy

## Backup and Restore

### MySQL Backup

```bash
docker exec taskio-mysql mysqldump -u taskio -p taskio > backup.sql
```

### MySQL Restore

```bash
docker exec -i taskio-mysql mysql -u taskio -p taskio < backup.sql
```

## More Information

- [Docker Documentation](https://docs.docker.com/)
- [Docker Compose Documentation](https://docs.docker.com/compose/)
- [Spring Boot Docker Guide](https://spring.io/guides/topicals/spring-boot-docker/)

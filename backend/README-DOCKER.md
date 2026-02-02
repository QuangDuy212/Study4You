# Docker Setup Guide - Study4You Backend

## 🚀 Quick Start

### Prerequisites
- Docker Desktop installed and running
- Docker Compose (included with Docker Desktop)

### Start the Services

```bash
# Start PostgreSQL and Redis in detached mode
docker-compose up -d

# Check if services are running
docker-compose ps

# View logs
docker-compose logs -f
```

### Stop the Services

```bash
# Stop all services
docker-compose down

# Stop and remove volumes (⚠️ This will delete all data)
docker-compose down -v
```

## 📦 Services Included

### PostgreSQL 15
- **Container Name**: `study4you-postgres`
- **Port**: `5432`
- **Database**: `study4you_db`
- **Username**: `study4you_user`
- **Password**: `1012004`
- **Volume**: `postgres_data` (persistent storage)

### Redis 7
- **Container Name**: `study4you-redis`
- **Port**: `6379`
- **Volume**: `redis_data` (persistent storage)
- **Mode**: AOF (Append Only File) enabled for data persistence

## 🔧 Useful Commands

### PostgreSQL

```bash
# Connect to PostgreSQL container
docker exec -it study4you-postgres psql -U study4you_user -d study4you_db

# Backup database
docker exec study4you-postgres pg_dump -U study4you_user study4you_db > backup.sql

# Restore database
docker exec -i study4you-postgres psql -U study4you_user -d study4you_db < backup.sql

# View PostgreSQL logs
docker-compose logs -f postgres
```

### Redis

```bash
# Connect to Redis CLI
docker exec -it study4you-redis redis-cli

# View Redis logs
docker-compose logs -f redis

# Monitor Redis commands in real-time
docker exec -it study4you-redis redis-cli MONITOR
```

### General

```bash
# Restart all services
docker-compose restart

# Restart specific service
docker-compose restart postgres

# View resource usage
docker stats study4you-postgres study4you-redis

# Remove all containers and volumes (clean slate)
docker-compose down -v
```

## 🔍 Health Checks

Both services include health checks:
- **PostgreSQL**: Checks if database is ready to accept connections
- **Redis**: Pings Redis server

Check health status:
```bash
docker-compose ps
```

## 🗄️ Data Persistence

Data is stored in Docker volumes:
- `postgres_data`: PostgreSQL database files
- `redis_data`: Redis persistence files

These volumes persist even when containers are stopped. To completely remove data, use:
```bash
docker-compose down -v
```

## 🌐 Connection from Spring Boot

Your `application.yml` is already configured to connect to these services:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/study4you_db
    username: study4you_user
    password: 1012004
  
  redis:
    host: localhost
    port: 6379
```

## 🐛 Troubleshooting

### Port Already in Use

If you get a port conflict error:

```bash
# Check what's using port 5432
netstat -ano | findstr :5432

# Or for Redis (port 6379)
netstat -ano | findstr :6379

# Stop the conflicting process or change the port in docker-compose.yml
```

### Container Won't Start

```bash
# View detailed logs
docker-compose logs postgres
docker-compose logs redis

# Remove and recreate containers
docker-compose down
docker-compose up -d
```

### Database Connection Refused

1. Ensure Docker containers are running: `docker-compose ps`
2. Check if PostgreSQL is healthy: `docker-compose ps` (should show "healthy")
3. Wait a few seconds for PostgreSQL to fully initialize
4. Check Spring Boot application.yml matches the credentials above

## 📝 Notes

- The first time you run `docker-compose up`, it will download the PostgreSQL and Redis images (~200MB total)
- Data is automatically persisted in Docker volumes
- Services are configured with health checks to ensure they're ready before your application connects
- Both services are on the same Docker network (`study4you-network`) for potential future microservices

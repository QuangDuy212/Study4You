# Study4You Backend - English Test Practice Platform

A comprehensive, enterprise-style Spring Boot backend application for an English online testing platform (TOEIC/IELTS). This project is designed for a university graduation defense, featuring real test-taking logic, automatic scoring, AI-ready modules, and an extensive admin management system.

## 🚀 Features

### Authentication & Authorization
- **JWT Security**: Secure stateless authentication with Access and Refresh tokens.
- **Role-Based Access Control**: Strict separation between `USER` and `ADMIN` capabilities.
- **Profile Management**: Users can update info, change passwords, and view personal statistics.

### Test & Question Management
- **Test Structure**: Supports TOEIC and IELTS formats with multi-part sections (Part 1–7).
- **Question Bank**: Admin can create, update, duplicate, and filter questions by difficulty and skill.
- **Rich Content**: Support for images, audio files, and multiple-choice options with automatic correctness tracking.

### Test Taking & Scoring
- **Real-time Attempts**: Start, save, and submit test attempts with timing.
- **Auto-Scoring**: Instant calculation of scores, correct/wrong answers, and percentage.
- **Review Mode**: Users can review their test history and bookmarked questions.

### User Experience
- **Bookmarks**: Save difficult questions for later review.
- **Favorites**: Mark practice tests as favorites.
- **Statistics**: Visual-ready data for personal progress and study streaks.

### Admin Dashboard & Analytics
- **User Management**: Control user roles, account status, and reset passwords.
- **Analytics**: Platform-wide statistics on users, tests, attempts, and average performance.
- **Monitoring**: Track all test attempts and system activity.

## 🛠️ Tech Stack

- **Java 17** (LTS)
- **Spring Boot 3.2.1**
- **Spring Security** (JWT + BCrypt)
- **Spring Data JPA** (Hibernate)
- **PostgreSQL** (Primary Database)
- **Redis** (Caching / Session management)
- **MapStruct** & **Lombok**
- **Swagger/OpenAPI 3.0**

## 📋 Prerequisites

- Java 17+
- PostgreSQL 12+
- Maven 3.6+
- Redis (Optional, used for caching)

## ⚙️ Setup Instructions

### 1. Configure Database
Create a PostgreSQL database named `study4you`. Adjust `src/main/resources/application.yml` with your local credentials.

### 2. Build & Run
```bash
mvn clean install
mvn spring-boot:run
```
The application will start on `http://localhost:8080`.

## 📚 API Documentation

Access the interactive Swagger UI to test endpoints:
`http://localhost:8080/swagger-ui.html`

## 🔑 Default Credentials

The `DataLoader` automatically populates the system with:

- **Admin**: `admin@study4you.com` / `admin123`
- **User**: `user@study4you.com` / `user123`

---

## 📡 API Endpoints

### 🔐 Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login & receive JWT
- `POST /api/auth/refresh` - Refresh access token
- `GET /api/auth/me` - Get current user simplified info

### 👤 User Profile (Authenticated)
- `GET /api/users/me` - Detailed profile
- `PUT /api/users/me` - Update profile info
- `PUT /api/users/me/change-password` - Change password
- `GET /api/users/me/statistics` - Personal performance stats

### 📝 Tests (User)
- `GET /api/tests` - List active tests
- `GET /api/tests/{id}` - Test details
- `GET /api/tests/{id}/parts` - Fetch content (parts/questions)
- `POST /api/tests/{id}/start` - Begin attempt
- `POST /api/tests/submit` - Submit answers & get score
- `GET /api/tests/attempts/{attemptId}/result` - Detailed result
- `GET /api/tests/my-attempts` - User attempt history

### 🔖 Bookmarks & Favorites
- `GET /api/bookmarks/questions` - List bookmarked questions
- `POST /api/bookmarks/questions/{id}` - Bookmark a question
- `GET /api/favorites/tests` - List favorite tests
- `POST /api/favorites/tests/{id}` - Add test to favorites

### 🎙️ Speaking
- `POST /api/speaking/submit` - Upload audio for evaluation
- `GET /api/speaking/history` - User speaking history

### 🛠️ Admin - Test Management
- `GET /api/admin/tests` - All tests
- `POST /api/admin/tests` - Create test
- `PUT /api/admin/tests/{id}` - Update test meta
- `POST /api/admin/tests/{testId}/parts` - Add new part
- `POST /api/admin/tests/{testId}/parts/{partId}/questions` - Assign question to part

### �️ Admin - Question Bank
- `GET /api/admin/questions` - List & filter questions
- `POST /api/admin/questions` - Create question with options
- `PUT /api/admin/questions/{id}` - Update question/options
- `POST /api/admin/questions/{id}/duplicate` - Duplicate question

### 🛠️ Admin - Users & Analytics
- `GET /api/admin/users` - User management list
- `PUT /api/admin/users/{id}/role` - Change user role
- `PUT /api/admin/users/{id}/status` - Block/Unblock user
- `GET /api/admin/analytics/overview` - Platform performance dashboard
- `GET /api/admin/attempts` - Monitor all test attempts

---

## 🗄️ Database Schema

### Core Entities
- **User**: Accounts, Roles (ADMIN/USER), Status (ACTIVE/INACTIVE).
- **Test**: TOEIC/IELTS metadata, Difficulty, Status.
- **Part**: Test sections (e.g., Reading Part 5).
- **Question**: Content, difficulty, score, media (audio/image).
- **Option**: Answer choices with correctness flag.
- **TestAttempt**: Start/End time, calculated scores.
- **QuestionBookmark** & **FavoriteTest**: User personalization.

## 📝 License

This project is part of a university graduation project. All rights reserved.

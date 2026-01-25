# Book Management System

REST API для управления книгами, авторами и арендой книг.
Проект реализован как backend-сервис с JWT-аутентификацией и ролевой моделью доступа.

---

### Stack

- Java 17
- Spring Boot 3
- Spring Security + JWT
- Spring Data JPA (Hibernate)
- PostgreSQL
- Swagger / OpenAPI
- Gradle

---

## Features

- Регистрация и аутентификация пользователей
- JWT-based авторизация
- Ролевая модель доступа (USER / EMPLOYEE / ADMIN)
- CRUD для книг и авторов
- Аренда и возврат книг
- Глобальная обработка ошибок
- Документированный REST API (Swagger)

## API Documentation

Swagger UI доступен по адресу: http://localhost:8080/swagger-ui.html

Для защищенных эндпоинтов используется кнопка **Authorize**
(JWT токен в формате 'Bearer <token>').

# SKILL-7: REST API - CRUD Operations using ResponseEntity

**Course:** 24SDCS02 - Full Stack Application Development  
**Department:** CSE / CS&IT / AI&DS

## Overview
University Course Management REST API using Spring Boot.  
Full CRUD with proper HTTP status codes via `ResponseEntity`.

## Project Structure
```
FSAD-Skill7-CRUD-ResponseEntity/
├── src/main/java/com/university/courses/
│   ├── CoursesApplication.java
│   ├── model/
│   │   └── Course.java
│   ├── service/
│   │   └── CourseService.java
│   └── controller/
│       └── CourseController.java
├── src/main/resources/
│   └── application.properties
└── pom.xml
```

## API Endpoints & Status Codes

| Method | URL | Success | Error |
|--------|-----|---------|-------|
| POST | `/courses` | 201 CREATED | 400 BAD_REQUEST |
| GET | `/courses` | 200 OK | 404 NOT_FOUND |
| GET | `/courses/{id}` | 200 OK | 404 NOT_FOUND |
| PUT | `/courses/{id}` | 200 OK | 404 NOT_FOUND |
| DELETE | `/courses/{id}` | 200 OK | 404 NOT_FOUND |
| GET | `/courses/search/{title}` | 200 OK | 404 NOT_FOUND |

## Postman - Sample POST Body
```json
{
  "courseId": 10,
  "title": "DevOps & Docker",
  "duration": "3 Months",
  "fee": 20000.00
}
```

## GitHub Push Commands
```bash
git init
git add .
git commit -m "SKILL-7: REST API CRUD Operations using ResponseEntity"
git remote add origin https://github.com/yourusername/FSAD-Skill7-CRUD-ResponseEntity.git
git branch -M main
git push -u origin main
```

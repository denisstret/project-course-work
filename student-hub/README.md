# Студенческий хаб

Веб-приложение для помощи студентам в организации учебного процесса.

## Структура проекта

```
student-hub/
├── pom.xml                          # Корневой POM файл
├── docker-compose.yml               # Docker Compose для баз данных
├── README.md                        # Этот файл
├── notes-service/                   # Сервис заметок (порт 8081)
│   ├── pom.xml
│   └── src/main/java/com/sakunov/notesservice/
│       ├── NotesServiceApplication.java
│       ├── controller/
│       │   └── NoteController.java
│       ├── service/
│       │   └── NoteService.java
│       ├── repository/
│       │   └── NoteRepository.java
│       ├── model/
│       │   └── Note.java
│       └── dto/
│           └── NoteDto.java
├── deadlines-service/               # Сервис дедлайнов (порт 8082)
│   ├── pom.xml
│   └── src/main/java/com/sakunov/deadlinesservice/
│       ├── DeadlinesServiceApplication.java
│       ├── controller/
│       │   └── DeadlineController.java
│       ├── service/
│       │   └── DeadlineService.java
│       ├── repository/
│       │   └── DeadlineRepository.java
│       ├── model/
│       │   └── Deadline.java
│       └── dto/
│           └── DeadlineDto.java
└── web-ui/                          # Веб-интерфейс (порт 8080)
    ├── pom.xml
    └── src/main/
        ├── java/com/sakunov/webui/
        │   ├── WebUiApplication.java
        │   ├── controller/
        │   │   └── MainController.java
        │   └── service/
        │       ├── NotesClientService.java
        │       └── DeadlinesClientService.java
        └── resources/
            ├── application.properties
            ├── templates/
            │   └── index.html
            └── static/
                ├── css/
                │   └── style.css
                └── js/
                    └── app.js
```

## Технологии

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **PostgreSQL**
- **Maven**
- **Docker & Docker Compose**
- **HTML/CSS/JavaScript**

## Функциональность

### Заметки
- Просмотр всех созданных заметок
- Добавление новой заметки (заголовок + текст)
- Удаление заметки

### Дедлайны
- Просмотр всех дедлайнов
- Добавление нового дедлайна (название задачи + дата)
- Удаление дедлайна

## Запуск проекта

### 1. Запуск баз данных

```bash
cd student-hub
docker-compose up -d
```

Базы данных будут доступны на портах:
- Notes DB: localhost:5433
- Deadlines DB: localhost:5434

### 2. Запуск сервисов

Запустите три сервиса в любом порядке (или одновременно в разных терминалах):

```bash
# Терминал 1 - Сервис заметок
cd notes-service
mvn spring-boot:run

# Терминал 2 - Сервис дедлайнов
cd deadlines-service
mvn spring-boot:run

# Терминал 3 - Веб-интерфейс
cd web-ui
mvn spring-boot:run
```

### 3. Открытие приложения

Откройте браузер и перейдите по адресу: http://localhost:8080

## Порты

| Сервис | Порт |
|--------|------|
| Web UI | 8080 |
| Notes Service | 8081 |
| Deadlines Service | 8082 |
| Notes DB | 5433 |
| Deadlines DB | 5434 |

## API

### Notes Service (http://localhost:8081/api/notes)

- `GET /` - Получить все заметки
- `GET /{id}` - Получить заметку по ID
- `POST /` - Создать заметку
  ```json
  {
    "title": "Заголовок",
    "content": "Текст заметки"
  }
  ```
- `DELETE /{id}` - Удалить заметку

### Deadlines Service (http://localhost:8082/api/deadlines)

- `GET /` - Получить все дедлайны
- `GET /{id}` - Получить дедлайн по ID
- `POST /` - Создать дедлайн
  ```json
  {
    "taskName": "Название задачи",
    "dueDate": "2024-12-31"
  }
  ```
- `DELETE /{id}` - Удалить дедлайн

## Авторы

- **Крючкова Дарья** - разработка сервиса дедлайнов
- **Сакунов Денис** - разработка сервиса заметок
- **Совместная работа** - интеграция и общая страница

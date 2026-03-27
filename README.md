ShelterHub 🐾 Spring Boot REST API

## Описание
REST API для приюта животных. Фильтрация по возрасту, характеру, подсчёт животных.

## Технологии
- Java 25 + Spring Boot 4.0.5
- REST API, `@PathVariable`, `@RestController`
- Stream API, `Collectors`
- JSON сериализация (Jackson)

## API Документация

| Endpoint | Описание | Пример ответа |
|----------|----------|---------------|
| `GET /api/shelter/animals` | Все животные | `[{"name":"Рекс","age":2,"temperament":"дружелюбный"}]`
| `GET /api/shelter/kids-friendly` | Дружелюбные для детей | `[{"name":"Рекс"},{"name":"Бим"}]`
| `GET /api/shelter/max-age/3` | До 3 лет | `[{"name":"Рекс","age":2},{"name":"Бим","age":1}]`
| `GET /api/shelter/count` | Общее количество | `4`

## Запуск
```bash
mvn spring-boot:run
```
**Demo:** http://localhost:8080/api/shelter/animals

## Структура проекта
src/main/java/com/example/shelterhub/
├── ShelterhubApplication.java ← Главный класс
├── ShelterController.java ← REST эндпоинты
├── service/
│ └── ShelterService.java ← Бизнес-логика
└── model/
└── Animal.java ← Модель данных

text

## Автор
Екатерина, Junior Java Developer  
📧 [dubnitskaya.katya@mail.ru]  
💼 [https://github.com/fesenkoekaterina2203-creator/ShelterHubSpring]
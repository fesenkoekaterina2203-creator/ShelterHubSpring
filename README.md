[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.5-green.svg)](https://spring.io/projects/spring-boot)
# ShelterHub 🐾 Spring Boot REST API

## Описание
REST API для приюта животных. Фильтрация по возрасту, характеру, скоупы бинов Spring.

## Технологии
- Java 25 + **Spring Boot 4.0.5**
- **Bean Scopes** (singleton/prototype)
- REST API, `@PathVariable`, `@RestController`
- **Stream API** + `Collectors`
- JSON (Jackson)

## API Документация
| Endpoint | Описание | Пример |
|----------|----------|--------|
| `GET /api/shelter/animals` | Все животные | `[{"name":"Рекс"}]`
| `GET /api/shelter/kids-friendly` | Для детей | `[{"name":"Рекс"}]` 
| `GET /api/shelter/max-age/3` | До 3 лет | `[{"name":"Рекс","age":2}]`
| `GET /api/shelter/count` | Количество | `4`
| `GET /api/shelter/scopes` | **Bean Scopes** | `Singleton: abc123`

## Запуск
```bash
mvn spring-boot:run
```
**Demo:** http://localhost:8080/api/shelter/animals

## Автор
**Екатерина**  
Junior Java Developer  
📧 dubnitskaya.katya@mail.ru  
💼 [GitHub](https://github.com/fesenkoekaterina2203-creator)
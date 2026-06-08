# My Market App

Учебное веб-приложение интернет-магазина на Spring Boot + Thymeleaf.

## Стек технологий

- **Java 21**, Spring Boot 3.3
- **Spring MVC** + **Thymeleaf** — серверный рендеринг страниц
- **Spring Data JPA** + **Hibernate** — работа с БД
- **PostgreSQL** — основная БД (продакшн)
- **H2** — in-memory БД для тестов
- **Docker / Docker Compose** — контейнеризация

## Функциональность

| Страница | URL |
|---|---|
| Витрина товаров (поиск, сортировка, пагинация) | `GET /items` |
| Страница товара | `GET /items/{id}` |
| Корзина | `GET /cart/items` |
| Список заказов | `GET /orders` |
| Страница заказа | `GET /orders/{id}` |

## Запуск через Docker Compose (рекомендуется)

Требования: установлен [Docker Desktop](https://www.docker.com/products/docker-desktop/).

```bash
# Клонировать репозиторий
git clone <url>
cd my-market-app

# Собрать и запустить оба контейнера (приложение + PostgreSQL)
docker compose up --build
```

Приложение будет доступно по адресу: **http://localhost:8080**

Для остановки:
```bash
docker compose down
```

Для полного сброса (включая данные БД):
```bash
docker compose down -v
```

## Запуск локально

Требования: Java 21+, Maven 3.8+, PostgreSQL 14+.

1. Создайте БД:
```sql
CREATE DATABASE mymarket;
```

2. При необходимости отредактируйте `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/mymarket
spring.datasource.username=postgres
spring.datasource.password=postgres
```

3. Запустите приложение:
```bash
mvn spring-boot:run
```

Приложение будет доступно по адресу: **http://localhost:8080**

## Запуск тестов

Тесты используют H2 in-memory БД — PostgreSQL не нужен.

```bash
mvn test
```

## Структура проекта

```
src/main/java/.../mymarket/
├── controller/   # MVC-контроллеры (ItemController, CartController, OrderController, ImageController)
├── service/      # Бизнес-логика (ItemService, CartService, OrderService)
├── repository/   # Spring Data JPA репозитории
├── model/        # JPA-сущности (Item, CartItem, Order, OrderItem)
└── dto/          # DTO и enum-ы (ItemDto, PageDto, OrderDto, SortType, ActionType)

src/main/resources/
├── templates/    # Thymeleaf-шаблоны (items, item, cart, order, orders)
├── static/images/# Изображения товаров
├── application.properties
└── data.sql      # Начальные данные (10 товаров)
```

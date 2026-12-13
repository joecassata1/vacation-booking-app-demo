# Vacation Booking Back End

A Spring Boot REST API behind an Angular vacation-booking site. You browse vacations, add excursions, and check out. The API saves the order, its items and its excursions to MySQL in one transaction and returns a tracking number.

I worked with a supplied Angular front end and MySQL schema. The Spring Boot back end is my work: the JPA entity mapping, the repositories, the checkout service and the REST configuration.

![Vacations page](docs/screenshots/1-vacations.jpg)

## What the back end does

- **Maps 7 JPA entities to an existing MySQL schema**, with one-to-many, many-to-one and many-to-many relationships.
- **Exposes 7 resources as REST endpoints** with Spring Data REST under `/api`: `countries`, `divisions`, `customers`, `vacations`, `excursions`, `carts`, `cartItems`.
- **Checkout API** (`POST /api/checkout/purchase`). One `@Transactional` call saves the customer's cart, its cart items and the chosen excursions, then returns a UUID tracking number.
- **Bean Validation** on customer fields, and **CORS** limited to the Angular client at `http://localhost:4200`.

## Stack

| # | Layer | Technology |
|---|-------|------------|
| 1 | API | Java 26, Spring Boot 4.1, Spring Data JPA, Spring Data REST, Hibernate Validator, Lombok |
| 2 | Database | MySQL 8.4 |
| 3 | Front end (supplied) | Angular 14, Angular Material |
| 4 | Run | Docker Compose |

## Run it

You need Docker Desktop (or Docker Engine with Compose v2).

```bash
git clone <this repo>
cd <this repo>
cp .env.example .env      # pick your own passwords in .env
docker compose up --build
```

Open http://localhost:4200 once the API logs `Started VacationBookingApplication`. The first build downloads the images and dependencies, so it takes a few minutes. Ports 8080 and 4200 must be free.

To place an order: open a vacation, choose **Select Excursions**, add an excursion, then **Checkout** twice. The confirmation page shows the tracking number.

Stop with `Ctrl+C`, then `docker compose down`. Add `-v` to also delete the database.

<details>
<summary>Run without Docker</summary>

Needs MySQL 8, JDK 26 and Node 18 (Angular 14 doesn't run on newer Node).

Set `DB_URL` to override the full JDBC URL for a local run. Otherwise the app uses `DB_HOST` (default `localhost`) on port 3306. Compose uses the service name `db`.

```bash
mysql -u root -p < create_and_populate_db.sql
mysql -u root -p -e "CREATE USER 'ecommerceapp'@'localhost' IDENTIFIED BY '<your password>'; GRANT SELECT, INSERT, UPDATE, DELETE ON \`full-stack-ecommerce\`.* TO 'ecommerceapp'@'localhost';"

cd vacation-booking-api
DB_PASSWORD='<your password>' ./mvnw spring-boot:run

cd "../frontend"
npm ci
npm start
```

</details>

## How checkout works

1. The Angular cart page posts `{ customer, cart, cartItems }` to `/api/checkout/purchase` (`CheckoutController`).
2. `CheckoutServiceImpl.placeOrder` runs in one transaction. It sets a UUID tracking number and `ordered` status on the cart, links each cart item to the cart, and links the cart to the customer.
3. One `customerRepository.save(customer)` call cascades customer → carts → cart items, and writes the `excursion_cartitem` join rows.
4. The response is `{ "orderTrackingNumber": "…" }`.

## Data model

```mermaid
erDiagram
    COUNTRIES ||--o{ DIVISIONS : has
    DIVISIONS ||--o{ CUSTOMERS : "lives in"
    CUSTOMERS ||--o{ CARTS : places
    CARTS ||--o{ CART_ITEMS : contains
    VACATIONS ||--o{ CART_ITEMS : "booked as"
    VACATIONS ||--o{ EXCURSIONS : offers
    CART_ITEMS }o--o{ EXCURSIONS : "excursion_cartitem"

    COUNTRIES {
        bigint country_id PK
        varchar country
    }
    DIVISIONS {
        bigint division_id PK
        varchar division
        bigint country_id FK
    }
    CUSTOMERS {
        bigint customer_id PK
        varchar customer_first_name
        varchar customer_last_name
        varchar address
        varchar postal_code
        varchar phone
        bigint division_id FK
    }
    CARTS {
        bigint cart_id PK
        varchar order_tracking_number
        decimal package_price
        int party_size
        enum status
        bigint customer_id FK
    }
    CART_ITEMS {
        bigint cart_item_id PK
        bigint cart_id FK
        bigint vacation_id FK
    }
    VACATIONS {
        bigint vacation_id PK
        varchar vacation_title
        varchar description
        decimal travel_fare_price
        varchar image_url
    }
    EXCURSIONS {
        bigint excursion_id PK
        varchar excursion_title
        decimal excursion_price
        varchar image_url
        bigint vacation_id FK
    }
```

Every table also has `create_date` and `last_update` timestamps.

## Screenshots

| # | Step | Screenshot |
|---|------|------------|
| 1 | Pick excursions | ![Excursions](docs/screenshots/2-excursions.jpg) |
| 2 | Cart summary | ![Cart summary](docs/screenshots/3-cart-summary.jpg) |
| 3 | Order placed, tracking number returned | ![Order confirmation](docs/screenshots/4-order-confirmation.jpg) |

## Known limits

This demo runs locally.

- There's no authentication, and Spring Data REST allows PUT, PATCH and DELETE on every resource. Compose binds the ports to `127.0.0.1` for that reason.
- Validation errors come back as HTTP 500 rather than 400.
- Angular 14 is end-of-life. The front end uses the supplied Angular code.
- Vacation and excursion images load from Unsplash.

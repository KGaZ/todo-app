# TODO API

Prosta aplikacja backendowa udostępniająca REST API do zarządzania zadaniami

## Stack Technologiczny
* **Język:** Java 17
* **Framework:** Spring Boot 3
* **Baza danych:** H2 Database (in-memory)
* **Dostęp do danych:** Spring Data JPA
* **Narzędzia:** Maven, Lombok, Swagger/OpenAPI (Springdoc)
* **Testy:** JUnit 5, Mockito

---

## Instrukcja uruchomienia

Projekt wykorzystuje wbudowaną bazę danych H2 w pamięci, więc nie wymaga instalacji żadnych zewnętrznych serwerów bazodanowych.

### Kroki do uruchomienia:
1. Sklonuj repozytorium na swój dysk:
2. Uruchom aplikację za pomocą terminala
```bash
./mvnw spring-boot:run
```
3. Aplikacja uruchamia się na porcie 8080

---

## Dokumentacja

### Funkcjonalności i Endpointy

Aplikacja umożliwia pełne zarządzanie zadaniami za pomocą następujących endpointów (komunikacja w formacie JSON):

* `POST /api/tasks` - Dodawanie nowego zadania.
* `GET /api/tasks` - Pobieranie listy zadań (wspiera paginację i filtrowanie po statusie).
* `GET /api/tasks/{id}` - Pobieranie pojedynczego zadania na podstawie ID.
* `PUT /api/tasks/{id}` - Edycja istniejącego zadania.
* `DELETE /api/tasks/{id}` - Usuwanie zadania.

Zadania posiadają statusy: `NEW`, `IN_PROGRESS`, `DONE`.

### Swagger

Dokumentacja endpointów znajduje się po uruchomieniu aplikacji pod adresem
http://localhost:8080/swagger-ui/index.html
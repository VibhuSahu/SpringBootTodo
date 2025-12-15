# 📝 TODO API – Spring Boot

A simple **Spring Boot REST API** for managing TODO items using **in-memory storage**.
This project demonstrates **CRUD operations**, bulk insert, and basic REST design.

---

## 🚀 Features

- Create TODO
- Read all TODOs
- Read TODO by ID
- Update TODO (ID is immutable)
- Delete TODO
- Bulk create TODOs
- In-memory data storage (no database)

---

## 🛠️ Tech Stack

- Java
- Spring Boot
- Spring Web
- Jackson (JSON)
- Maven
- Postman (for testing)

---

## 📦 Project Structure

```
com.polarbear.todo
├── controller
│   └── TodoController.java
├── routes
│   └── TodoRoutes.java
├── models
│   ├── TodoModel.java
│   └── TodoUpdateDTO.java
└── TodoApplication.java
```

---

## 📌 Base URL

```shell

http://localhost:8080/api
```

---

## 📖 API Endpoints

### 🔹 1. Hello World
**GET**
```shell

/
```

---

### 🔹 2. Get All TODOs
**GET**
```shell

/getAllData
```

**Response**
```json
[
  {
    "id": 1,
    "title": "Buy Groceries",
    "details": "Purchase milk, bread, and eggs"
  }
]
```

---

### 🔹 3. Get TODO by ID
**GET**
```shell

/getDataWithId/{id}
```

**Example**
```shell

/getDataWithId/1
```

---

### 🔹 4. Create TODO
**POST**
```shell

/createData
```

**Headers**
```shell

Content-Type: application/json
```

**Response**
```json
{
"id": 6,
"title": "Learn Spring Boot",
"details": "Practice CRUD APIs"
}
```

---

### 🔹 5. Bulk Create TODOs

**POST**
```shell

/CreateDataInBulk
```

**Body**
```json
[
  {
    "id": 7,
    "title": "Task One",
    "details": "First bulk task"
  },
  {
    "id": 8,
    "title": "Task Two",
    "details": "Second bulk task"
  }
]
```

---

### 🔹 6. Update TODO (ID is NOT changed)
**PUT**
```shell

/UpdataData/{id}
```

**Example**
```shell

/UpdataData/2
```

**Body**
```json
{
  "title": "Updated Title",
  "details": "Updated details"
}
```

📌 The `id` comes from the URL and is **not** included in the request body.

---

### 🔹 7. Delete TODO
**DELETE**
```shell

/DeleteDataWithID/{id}
```

**Example**
```shell

/DeleteDataWithID/3
```

---

## ⚠️ Important Notes

* Data is stored **in memory** (`ArrayList`)
* Restarting the app will reset all TODOs
* IDs must be unique
* This project is for **learning/demo purposes**

---

## ▶️ Running the Application

1. Clone the repository
2. Open the project in IntelliJ / Eclipse
3. Run:

   ```bash
   mvn spring-boot:run
   ```
4. Test APIs using **Postman**

---

## 🧠 Best Practices Used

* RESTful endpoints
* Controller–Service separation
* DTO for update operation
* ID immutability during update

---

## 🚀 Future Improvements

* Add database (JPA + MySQL/PostgreSQL)
* Auto-generate IDs
* Validation (`@NotNull`, `@Size`)
* Proper HTTP status codes (`ResponseEntity`)
* Swagger / OpenAPI documentation
* Authentication & Authorization

---

## 📄 License

This project is open-source and free to use for learning purposes.

```


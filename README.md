# 🚗 Dealer Inventory Service (Multi-Tenant Modular Monolith)

A Spring Boot backend system for managing dealers and vehicle inventory with **multi-tenant architecture**, role-based security, and clean layered design.

---

## 📌 Tech Stack

- Java 17+
- Spring Boot
- Spring Data JPA (Hibernate)
- Spring Security
- MySQL
- Lombok
- Springdoc OpenAPI (Swagger)
- Maven

---

## 🧱 Architecture


Controller → Service → Repository → Database
↓
Tenant Context (Interceptor)
↓
Spring Security (Role Based Access)


---

## 🏢 Multi-Tenancy

Every request must include:


X-Tenant-Id: tenant_1


### ✔ Features:
- Tenant isolation at request level
- Interceptor-based enforcement
- No cross-tenant data access

### ❌ Missing header:

400 Bad Request - Missing X-Tenant-Id


---

## 🔐 Roles

| Role | Access |
|------|--------|
| USER | Dealer & Vehicle APIs |
| GLOBAL_ADMIN | Admin APIs |

---

## 🏢 Dealer Module

### Endpoints:

#### Create Dealer

POST /dealers


#### Get Dealer by ID

GET /dealers/{id}


#### List Dealers

GET /dealers?page=0&size=10


#### Update Dealer

PATCH /dealers/{id}


#### Delete Dealer

DELETE /dealers/{id}


---

## 🚗 Vehicle Module

### Endpoints:

#### Create Vehicle

POST /vehicles


#### Get Vehicle

GET /vehicles/{id}


#### List Vehicles (Filters Supported)

GET /vehicles?model=&status=&priceMin=&priceMax=


### ✔ Subscription Filter (Important)

GET /vehicles?subscription=PREMIUM


👉 Returns vehicles whose dealer has PREMIUM subscription  
👉 Fully tenant-scoped

#### Update Vehicle

PATCH /vehicles/{id}


#### Delete Vehicle

DELETE /vehicles/{id}


---

## 📊 Admin Module (GLOBAL_ADMIN ONLY)

### Get Dealer Count by Subscription


GET /admin/dealers/countBySubscription


### Response:
```json
{
  "BASIC": 10,
  "PREMIUM": 5
}

📌 Scope: Global (across all tenants)

🔒 Security
Spring Security enabled
Basic Auth authentication
Role-based authorization

Admin Access:
/admin/** → GLOBAL_ADMIN only
🔑 Authentication
Example Request:
Authorization: Basic base64(username:password)
X-Tenant-Id: tenant_1

📄 Swagger UI
http://localhost:8080/swagger-ui/index.html
⚙️ Setup Instructions
1. Clone Project
git clone https://github.com/talibansari0104/dealer-inventory-service
2. Configure Database
spring.datasource.url=jdbc:mysql://localhost:3306/dealer_db
spring.datasource.username=root
spring.datasource.password=your_password
3. Run Application
mvn spring-boot:run

❗ Error Handling
Error	Status Code
Missing Tenant	400
Forbidden	403
Not Found	404
Server Error	500

🧠 Key Design Highlights
Clean layered architecture
DTO-based API design
JPA Specification for dynamic filtering
Interceptor-based tenant isolation
Role-based security
Swagger documentation

👨‍💻 Author
Talib Ansari
Java Spring Boot Developer
Backend | Microservices | DevOps | System Design



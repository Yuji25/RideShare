# 🚗 RideShare Backend - Spring Boot REST API

A complete ride-sharing platform backend built with **Spring Boot**, **MongoDB Atlas**, and **JWT Authentication**.

---

## ✨ Features

### Implemented
- ✅ User Registration & Login (JWT Authentication)
- ✅ Role-based Authorization (ROLE_USER, ROLE_DRIVER)
- ✅ Request Ride (Passenger)
- ✅ View Pending Requests (Driver)
- ✅ Accept Ride (Driver)
- ✅ Complete Ride (Passenger/Driver)
- ✅ View User's Ride History
- ✅ Global Exception Handling
- ✅ Input Validation (Jakarta)
- ✅ BCrypt Password Encryption

---

## 🛠️ Tech Stack

- **Spring Boot 3.x** - Backend framework
- **Spring Data MongoDB** - Database integration
- **Spring Security** - BCrypt password encoding
- **JWT (JJWT 0.11.5)** - Token-based authentication
- **MongoDB Atlas** - Cloud NoSQL database
- **Jakarta Validation** - Input validation
- **Lombok** - Code generation
- **Maven** - Dependency management

---

## 📁 Project Structure

```
src/main/java/org/example/rideshare/
├── config/          # Security & JWT configuration
├── controller/      # REST API endpoints
├── dto/             # Data Transfer Objects
├── exception/       # Custom exceptions & global handler
├── model/           # MongoDB entities (User, Ride)
├── repository/      # Database repositories
├── service/         # Business logic layer
└── util/            # JWT utility class
```

---

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven 3.6+
- MongoDB Atlas account
- IDE (IntelliJ IDEA recommended)

### Installation

1. **Clone repository**
   ```bash
   git clone https://github.com/Yuji25/RideShare.git
   ```

2. **Configure MongoDB**
   - Create MongoDB Atlas account at [mongodb.com/cloud/atlas](https://www.mongodb.com/cloud/atlas)
   - Get your connection string
   - Whitelist your IP (0.0.0.0/0 for development)

3. **Set up application.properties**
   ```bash
   cp application.properties.example src/main/resources/application.properties
   ```
   
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.data.mongodb.uri=mongodb+srv://YOUR_USERNAME:YOUR_PASSWORD@YOUR_CLUSTER.mongodb.net/RideShare
   spring.data.mongodb.database=RideShare
   jwt.secret=YOUR_64_CHARACTER_SECRET_KEY_HERE
   jwt.expiration=86400000
   server.port=8081
   ```

4. **Build & Run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

5. **Verify**
   ```bash
   curl http://localhost:8081/api/health
   ```

---

## 📚 API Endpoints

### Authentication (Public)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register user |
| POST | `/api/auth/login` | Login & get JWT |

### Passenger (ROLE_USER)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/rides` | Request ride |
| GET | `/api/v1/rides/user/rides` | View my rides |
| POST | `/api/v1/rides/{id}/complete` | Complete ride |

### Driver (ROLE_DRIVER)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/driver/rides/requests` | View pending |
| POST | `/api/v1/driver/rides/{id}/accept` | Accept ride |
| POST | `/api/v1/rides/{id}/complete` | Complete ride |

### Health Check (Public)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/health` | Server status |
| GET | `/api/health/check` | MongoDB check |

---

## 🧪 Testing the API

### 1. Register Users

**Passenger:**
```bash
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"john","password":"pass123","role":"ROLE_USER"}'
```

**Driver:**
```bash
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"driver1","password":"drive123","role":"ROLE_DRIVER"}'
```

### 2. Login & Get Token

```bash
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"john","password":"pass123"}'
```

Response includes JWT token - save it!

### 3. Create Ride (as Passenger)

```bash
curl -X POST http://localhost:8081/api/v1/rides \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"pickupLocation":"Airport","dropLocation":"Hotel"}'
```

### 4. View Pending (as Driver)

```bash
curl -X GET http://localhost:8081/api/v1/driver/rides/requests \
  -H "Authorization: Bearer DRIVER_TOKEN"
```

### 5. Accept Ride (as Driver)

```bash
curl -X POST http://localhost:8081/api/v1/driver/rides/RIDE_ID/accept \
  -H "Authorization: Bearer DRIVER_TOKEN"
```

### 6. Complete Ride

```bash
curl -X POST http://localhost:8081/api/v1/rides/RIDE_ID/complete \
  -H "Authorization: Bearer TOKEN"
```

---

## 🔒 Security

- **Authentication:** JWT tokens in `Authorization: Bearer <token>` header
- **Password:** BCrypt encrypted before storage
- **Token Expiry:** 24 hours
- **Role-based Access:** SERVICE LAYER VALIDATION
- **Authorization:** Only authorized users can complete rides

---

## 📋 Assignment Requirements

### Mandatory Features ✅
- ✅ User Registration with JWT
- ✅ User Login with JWT
- ✅ Passenger can request rides
- ✅ Driver can view pending requests
- ✅ Driver can accept rides
- ✅ Both can complete rides
- ✅ Users see only their rides

### Technical Requirements ✅
- ✅ Spring Boot backend
- ✅ MongoDB integration
- ✅ JWT authentication
- ✅ Input validation (Jakarta)
- ✅ Global exception handling
- ✅ Clean architecture
- ✅ DTOs for requests/responses
- ✅ RESTful API design

### Bonus Features ⭐
- ✅ Health check endpoints
- ✅ MongoDB connection verification
- ✅ Audit timestamps
- ✅ Unique username constraint
- ✅ Service-level authorization

---

## 🐛 Troubleshooting

### MongoDB Connection Failed
- Whitelist your IP in MongoDB Atlas
- Verify connection string
- Check username/password

### Port 8081 in Use
```powershell
# Windows
netstat -ano | findstr :8081
taskkill /PID <PID> /F
```

### JWT Token Issues
- Token expires after 24 hours - login again
- Format: `Authorization: Bearer TOKEN`

---

**Built with ❤️ using Spring Boot**




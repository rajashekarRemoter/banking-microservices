# Banking Microservices Project

## 🏦 Overview
A simplified digital banking system built using Microservices Architecture.

Tech Stack:
- Java 17
- Spring Boot
- Spring Cloud (Eureka + Gateway)
- JWT Authentication
- H2 In-Memory Database
- React (Vite)
- Maven

---

## 🏗 Architecture

| Service | Port |
|----------|------|
| Eureka Server | 8761 |
| API Gateway | 8080 |
| User Service | 8081 |
| Account Service | 8082 |
| Transaction Service | 8083 |
| Frontend | 3000 |

---

## 🚀 How To Run

### 1️⃣ Start Eureka Server
cd eureka-server  
mvn spring-boot:run

Open: http://localhost:8761

---

### 2️⃣ Start User Service
cd user-service  
mvn spring-boot:run

---

### 3️⃣ Start Account Service
cd account-service  
mvn spring-boot:run

---

### 4️⃣ Start Transaction Service
cd transaction-service  
mvn spring-boot:run

---

### 5️⃣ Start API Gateway
cd api-gateway  
mvn spring-boot:run

---

### 6️⃣ Start Frontend
cd frontend  
npm install  
npm run dev

Open: http://localhost:3000

---

## 🔐 Sample Test Credentials

User 1:
email: user1@test.com  
password: password123

User 2:
email: user2@test.com  
password: password123

---

## 📌 API Endpoints

### User Service
POST /api/users/register  
POST /api/users/login  

### Account Service
POST /api/accounts  
GET /api/accounts/user/{userId}

### Transaction Service
POST /api/transactions/transfer  
GET /api/transactions/account/{accountId}

---

## 💾 Database
H2 In-memory database used for simplicity.

Each service runs its own database instance.


🚀 Enterprise Security Enhancements Added

This project has been upgraded with security features:

🔐 Multi-Factor Authentication

Username + Password

OTP verification before JWT issuance

🔄 Refresh Token Mechanism

Short-lived access tokens

Rotating refresh tokens

💸 Idempotent Transaction API

Prevents duplicate money transfer

Uses unique Idempotency-Key

📜 Structured JSON Logging

SIEM-ready log format

Compatible with ELK, Splunk, QRadar

🤖 AI-Powered Financial Report

Integrated OpenAI API

Generates financial summary insights

Displayed in React dashboard

# 🎫 Event Registration System - Microservices Architecture

This is a microservices-based Event Registration System built using **Java Spring Boot**, **Kafka**, **Docker**, and **MySQL**, with a simple HTML/JS frontend.

---

## 📦 Project Architecture

### 🧩 Services

| Service               | Description                                        |
|-----------------------|----------------------------------------------------|
| `event-service`        | Manages events: create, cancel, reschedule         |
| `registration-service`| Handles participant registration                   |
| `notification-service`| Saves notifications after successful registration  |
| `api-gateway`         | Routes and exposes unified APIs for frontend       |
| `eureka-server`       | Service discovery and registry                     |
| `kafka`               | Event broker for async communication               |
| `mysql`               | Shared database for all services                   |
| `frontend`            | Basic HTML/CSS/JS UI for Organizer & Participant   |

---

## ⚙️ Tech Stack

- **Java Spring Boot**
- **Apache Kafka**
- **Spring Cloud Gateway**
- **Spring Eureka (Discovery Server)**
- **Docker & Docker Compose**
- **MySQL**
- **HTML, CSS, JavaScript (Vanilla)**

---

## 🔄 Communication

- Services communicate **asynchronously** using **Kafka**:
  - `registration-service` publishes to `registration-topic`
  - `notification-service` consumes from `registration-topic`

---

## 🧪 Example Flow

1. Organizer creates a new event via frontend (or API).
2. Participant registers for an event.
3. `registration-service`:
   - Saves participant.
   - Decreases available seats in event.
   - Publishes registration to Kafka.
4. `notification-service`:
   - Listens to Kafka.
   - Saves a notification entry in DB.

---

## 🚀 Running the System

### ✅ Prerequisites

- Docker
- Docker Compose

### ▶️ Start All Services

```bash
docker-compose up --build

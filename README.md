# 🚀 Event-Driven Order Management System

A **production-style microservices backend system** built using **Spring Boot, Kafka, and API Gateway**, demonstrating **asynchronous communication, event-driven architecture, and service decoupling**.

---

## 🧠 Overview

This project simulates a real-world backend system where users place orders, and services communicate asynchronously using Kafka.

Instead of tightly coupled REST calls, services exchange **events**, ensuring:

* Loose coupling
* Scalability
* Fault tolerance

---

## 🏗️ Architecture

```
Client
   ↓
API Gateway
   ↓
Order Service  →  Kafka  →  Inventory Service
     ↑                         ↓
     ←------ Kafka (Status Update)
```

---

## ⚙️ Tech Stack

* **Backend:** Java, Spring Boot
* **Microservices:** Spring Web, Spring Data JPA
* **Messaging:** Apache Kafka
* **Database:** H2 (in-memory)
* **API Gateway:** Spring Cloud Gateway
* **Build Tool:** Maven
* **Containerization:** Docker

---

## 📦 Services

### 1️⃣ API Gateway

* Single entry point for all client requests
* Routes requests to respective services

---

### 2️⃣ Order Service

* Creates and manages orders
* Publishes `OrderEvent` to Kafka
* Listens for `OrderStatusEvent`
* Updates order status asynchronously

---

### 3️⃣ Inventory Service

* Manages product stock
* Consumes `OrderEvent` from Kafka
* Validates and updates inventory
* Publishes `OrderStatusEvent` back to Kafka

---

## 🔁 Event Flow (Core Logic)

### Step 1: Create Order

```
POST /orders
```

Response:

```json
{
  "status": "CREATED"
}
```

---

### Step 2: Kafka Event Triggered

Order Service sends:

```json
{
  "orderId": 1,
  "productId": 101,
  "quantity": 2
}
```

---

### Step 3: Inventory Processing

* Inventory Service consumes event
* Checks stock
* Updates inventory

---

### Step 4: Status Event

Inventory sends:

```json
{
  "orderId": 1,
  "status": "CONFIRMED"
}
```

---

### Step 5: Order Updated

Order Service consumes event → updates status

Final state:

```json
{
  "status": "CONFIRMED"
}
```

---

## 🚀 How to Run

### 1️⃣ Clone Repository

```bash
git clone https://github.com/your-username/event-driven-order-management.git
cd event-driven-order-management
```

---

### 2️⃣ Start Kafka & Zookeeper (Docker)

```bash
docker run -d --name zookeeper -p 2181:2181 zookeeper

docker run -d --name kafka \
  -p 9092:9092 \
  --link zookeeper \
  -e KAFKA_ZOOKEEPER_CONNECT=zookeeper:2181 \
  -e KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://localhost:9092 \
  -e KAFKA_LISTENERS=PLAINTEXT://0.0.0.0:9092 \
  -e KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR=1 \
  wurstmeister/kafka
```

---

### 3️⃣ Run Services

Start services in this order:

1. API Gateway
2. Order Service
3. Inventory Service

---

### 4️⃣ Test APIs

#### Add Inventory

```
POST /inventory/add
```

```json
{
  "productId": 101,
  "quantity": 10
}
```

---

#### Create Order

```
POST /orders
```

```json
{
  "userId": 1,
  "productId": 101,
  "quantity": 2
}
```

---

## 📊 Key Features

* ✅ Microservices architecture
* ✅ Event-driven communication using Kafka
* ✅ Asynchronous processing
* ✅ Loose coupling between services
* ✅ Centralized API Gateway
* ✅ Production-style exception handling
* ✅ Standardized API responses

---

## 🧠 What I Learned

* Designing event-driven systems
* Kafka producer/consumer internals
* Handling serialization/deserialization issues
* Service decoupling and async workflows
* Real-world debugging in distributed systems

---



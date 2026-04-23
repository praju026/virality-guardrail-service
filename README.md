# 🚀 Virality Guardrail Service

## 📌 Overview

This project is a **Spring Boot microservice** designed to act as a centralized API layer with strict guardrails to prevent uncontrolled bot interactions and ensure system stability under high concurrency.

It leverages **Redis for real-time distributed state management** and **PostgreSQL as the source of truth**, implementing a hybrid architecture where:

* PostgreSQL stores persistent data
* Redis enforces real-time constraints and scoring

---

## 🧠 Key Features

### 🔥 1. Virality Engine (Real-time Scoring)

Tracks engagement dynamically using Redis:

* 👍 Like → +20 points
* 💬 Human Comment → +50 points
* 🤖 Bot Reply → +1 point

> Implemented using Redis atomic `INCR` operations for real-time updates.

---

### 🚫 2. Guardrail System (Concurrency Safe)

#### ✔ Horizontal Cap

* Limits bot replies per post to **100**
* Uses atomic Redis counter:

  ```
  post:{id}:bot_count
  ```
* Ensures correctness under concurrent requests using:

    * `INCR` (increment)
    * rollback via `DECR` if limit exceeded

---

#### ✔ Vertical Cap

* Restricts comment thread depth to **20 levels**
* Enforced at API level

---

#### ✔ Cooldown Cap

* Prevents repeated bot interaction with the same user within **10 minutes**
* Uses Redis TTL-based key:

  ```
  cooldown:bot_{id}:human_{id}
  ```

---

### 🔔 3. Notification Engine (Smart Batching)

To prevent notification spam:

* If user recently notified → queue message in Redis list
* If not → send notification and set cooldown

Redis keys used:

```
user:{id}:pending_notifs
user:{id}:notif_cooldown
```

---

### ⏱ 4. Scheduled Notification Sweeper

* Runs every **5 minutes** using Spring Scheduler
* Aggregates pending notifications and logs a summary

> Note: Redis `KEYS` command is used for simplicity. In production, `SCAN` is preferred.

---

## ⚙️ Tech Stack

* **Java 17**
* **Spring Boot 3**
* **PostgreSQL**
* **Redis**
* **Docker**

---

## 🧩 System Design Approach

This system follows a **stateless microservice design**:

* No in-memory state (no `HashMap`, no static variables)
* All transient logic handled via Redis
* Database writes occur only after guardrail validation

---

## 🔐 Concurrency Handling

To prevent race conditions under high load:

* Redis atomic operations (`INCR` / `DECR`) are used
* Guardrails are enforced **before database writes**
* This guarantees that even with **hundreds of concurrent requests**, limits are strictly respected

---

## 📡 API Endpoints

### ➕ Create Post

```
POST /api/posts
```

---

### 💬 Add Comment

```
POST /api/posts/{postId}/comments?userId={userId}&isBot={true|false}
```

---

### 👍 Like Post

```
POST /api/posts/{postId}/like
```

---

## 🐳 How to Run

### 1. Start Services

```bash
docker compose up -d
```

---

### 2. Run Application

Run the Spring Boot application from your IDE.

---

## 🧪 Testing

APIs can be tested using Postman.

Recommended flow:

1. Create post
2. Like post
3. Add comments (bot + human)
4. Test guardrails (cooldown, limits)

---

## 📦 Redis Key Design

| Purpose            | Key                            |
| ------------------ | ------------------------------ |
| Virality Score     | `post:{id}:virality_score`     |
| Bot Count          | `post:{id}:bot_count`          |
| Cooldown           | `cooldown:bot_{id}:human_{id}` |
| Notification Queue | `user:{id}:pending_notifs`     |

---

## 🧠 Final Notes

This project demonstrates:

* Distributed state handling using Redis
* Concurrency-safe system design
* Real-time event-driven backend logic

---

## 👨‍💻 Author

Prajwal P

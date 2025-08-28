# AuctionSystem API

This is a simple AuctionSystem API implement an Online Auction System that allows users to create auctions, place bids on items, track auction status, and determine winners.

---

## 🚀 Getting Started

### 1. Generate Project with Spring Initializr
1. Go to [Spring Initializr](https://start.spring.io/).
2. Fill in the details:
   - Project: Maven
   - Language: Java
   - Spring Boot Version: (latest stable, e.g., 3.x.x)
   - Group: onlineauctionsystem
   - Artifact: 
   - Name: onlineauctionsystem
   - Packaging: Jar
   - Java: 17 (or your installed version)
3. Add dependencies:
   - Spring Web
   - - Lombok
4. Click Generate, and extract the downloaded project.

---

### 2. Open in IntelliJ IDEA
1. Open IntelliJ IDEA.
2. Import the project by selecting the extracted folder.
3. Wait until Maven builds the project and dependencies are downloaded.

---

### 3. Run the Application
1. Locate the main class:  
   src/main/java/onlineauctionsystem.java
2. Right-click and select Run 'OnlineAuctionApplication'.
3. The application will start on http://localhost:8080 by default.
---

## 🛠️ Tech Stack
- Java 17+
- Spring Boot
- Maven
- REST API

Perfect 👍 I’ll extend the **Auction System README** by adding **example request URLs** for each endpoint (just like we did in the Parking Lot one).

---

# 🏷️ Online Auction System APIs

This project is a **Spring Boot REST API** that simulates an **Online Auction System**.

It allows users to register, create auctions, place bids, view auctions, and manage the auction lifecycle.

---

## 🚀 Base URL

```
http://localhost:8080/auction
```

---

## 📝 API Endpoints

### 1️⃣ Create User

**POST** `/users`

#### Query Params:

* `name` → Name of the user

#### Example:

```
http://localhost:8080/auction/users?name=Rahman
```

📌 **Description:** Registers a new user in the auction system.

---
<img width="1366" height="768" alt="Screenshot (374)" src="https://github.com/user-attachments/assets/bbe856e2-888e-4498-8527-ebda21b2fb31" />

### 2️⃣ Create Auction

**POST** `/create`

#### Query Params:

* `itemName` → Name of the item being auctioned
* `description` → Short description of the item
* `startingPrice` → Starting price for bidding (BigDecimal)
* `endTime` → Auction end time (ISO format, e.g., `2025-08-25T15:30:00`)

#### Example:

```
http://localhost:8080/auction/create?itemName=Macbook&description=Apple Laptop&startingPrice=50000&endTime=2025-08-30T15:30:00
```
<img width="1366" height="768" alt="Screenshot (373)" src="https://github.com/user-attachments/assets/37a9b2a8-8e81-4173-8b39-3a5c7b9af1c5" />

📌 **Description:** Creates a new auction with given details and schedules its closing time.

---

### 3️⃣ View Active Auctions

**GET** `/active`

#### Example:

```
http://localhost:8080/auction/active
```

📌 **Description:** Retrieves a list of all currently active auctions (those not yet ended).

---

### 4️⃣ Place a Bid

**POST** `/bid`

#### Query Params:

* `auctionId` → ID of the auction
* `bidderId` → ID of the user placing the bid
* `amount` → Bid amount (BigDecimal)

#### Example:

```
http://localhost:8080/auction/bid?auctionId=123&bidderId=U-001&amount=60000
```
<img width="1366" height="768" alt="Screenshot (375)" src="https://github.com/user-attachments/assets/6a0762e6-cc40-4786-8216-bf0539c457e8" />

📌 **Description:** Places a bid on an active auction. The highest valid bid wins when the auction ends.

---

### 5️⃣ End Auction (Manual Override)

**POST** `/end`

#### Query Params:

* `auctionId` → ID of the auction

#### Example:

```
http://localhost:8080/auction/end?auctionId=123
```
<img width="1366" height="768" alt="Screenshot (376)" src="https://github.com/user-attachments/assets/6af78ad3-b5da-44e0-9ae7-af6adbfa9253" />

📌 **Description:** Ends an auction manually before its scheduled end time.

---

### 6️⃣ Get Auction Details

**GET** `/{auctionId}`

#### Path Variable:

* `auctionId` → ID of the auction

#### Example:

```
http://localhost:8080/auction/123
```

📌 **Description:** Fetches full details of a specific auction, including bids and status.

---

### 7️⃣ Shutdown Auction System

**POST** `/shutdown`

#### Example:

```
http://localhost:8080/auction/shutdown
```
<img width="1366" height="768" alt="Screenshot (377)" src="https://github.com/user-attachments/assets/e2f7c527-6363-4acd-90b8-733870dd935b" />

📌 **Description:** Shuts down the entire auction system (no further auctions or bids can be made).

---





# Hotel Booking Application

Production-ready full-stack hotel booking application with Spring Boot + MongoDB backend and React + Tailwind frontend.

## 1) Backend (Complete)

### Tech Used
- Spring Boot 3.3
- Spring Security + JWT
- Spring Data MongoDB
- Jakarta Validation
- Lombok
- Swagger OpenAPI (`/swagger-ui.html`)
- JavaMailSender

### Backend Layers
- Controller -> Service -> Repository -> Model -> DTO

### Implemented Backend Features
- Auth: register/login with JWT
- Role-based auth: `ROLE_USER`, `ROLE_ADMIN`
- Hotels: add/edit/delete/list/get
- Rooms: list by hotel, create room
- Bookings: create, cancel, my bookings, all bookings (admin)
- Double-booking prevention by overlapping range query
- Total price calculation (`price * days`)
- Global exception handling + meaningful responses
- API request logging filter
- Email hooks for registration/booking/cancellation

### Backend APIs
- `POST /auth/register`
- `POST /auth/login`
- `GET /hotels`
- `GET /hotels/{id}`
- `POST /hotels` (ADMIN)
- `PUT /hotels/{id}` (ADMIN)
- `DELETE /hotels/{id}` (ADMIN)
- `GET /rooms/hotel/{hotelId}`
- `POST /rooms` (ADMIN)
- `POST /bookings`
- `GET /bookings/user`
- `GET /bookings/all` (ADMIN)
- `DELETE /bookings/{id}`

---

## 2) MongoDB Schema

Database: `hotel_booking_db`

### `users`
```json
{
  "_id": "ObjectId",
  "name": "Ayesha",
  "email": "ayesha@example.com",
  "password": "bcrypt_hash",
  "role": "ROLE_USER"
}
```

### `hotels`
```json
{
  "_id": "ObjectId",
  "name": "Ocean View",
  "location": "Goa",
  "description": "Beachfront hotel",
  "amenities": ["Pool", "WiFi", "Gym"]
}
```

### `rooms`
```json
{
  "_id": "ObjectId",
  "hotelId": "hotel_object_id",
  "type": "Deluxe",
  "price": 2500,
  "capacity": 2
}
```

### `bookings`
```json
{
  "_id": "ObjectId",
  "userId": "user_object_id",
  "roomId": "room_object_id",
  "checkIn": "2026-04-20",
  "checkOut": "2026-04-24",
  "totalPrice": 10000,
  "bookingId": "uuid-string"
}
```

---

## 3) Frontend (Complete)

### Tech Used
- React (Vite)
- Tailwind CSS
- Axios
- React Router DOM

### Frontend Architecture
- Pages -> Components -> Services API layer

### Pages Implemented
- Home
- Hotel Listing
- Hotel Details
- Booking Page
- Login/Register
- User Dashboard
- Admin Dashboard

### Components Implemented
- Navbar
- HotelCard
- SearchFilters
- BookingForm
- ProtectedRoute
- Loader/Alert helper component

### Frontend Highlights
- Modern card-based responsive UI with Tailwind
- JWT stored in `localStorage`
- Axios interceptor automatically injects bearer token
- Protected routes for user/admin pages

---

## 4) Integration (Backend + Frontend)

### Environment / Config
Backend (`src/main/resources/application.properties`):
- Mongo URI: `MONGODB_URI`
- JWT secret and expiry
- Mail host/port credentials

Frontend API base URL:
- `http://localhost:8080` in `frontend/src/services/api.js`

### CORS
Backend allows frontend origin:
- `http://localhost:5173`

### Run Sequence
1. Start MongoDB locally
2. Start backend
3. Start frontend
4. Open `http://localhost:5173`

---

## 5) Testing Guide (Postman + Manual)

### Postman Flow
1. Register user (`POST /auth/register`)
2. Login user (`POST /auth/login`) and copy token
3. Set Authorization bearer token in Postman collection
4. Create hotel/room with admin token
5. Search hotels + fetch rooms
6. Create booking (`POST /bookings`)
7. Validate history (`GET /bookings/user`)
8. Cancel booking (`DELETE /bookings/{id}`)
9. Test conflict by trying overlapping booking dates

### Sample Requests/Responses

#### Register
`POST /auth/register`
```json
{
  "name": "Ayesha",
  "email": "ayesha@example.com",
  "password": "Password@123"
}
```
Response:
```json
{
  "token": "jwt-token",
  "userId": "...",
  "email": "ayesha@example.com",
  "role": "ROLE_USER"
}
```

#### Login
`POST /auth/login`
```json
{
  "email": "ayesha@example.com",
  "password": "Password@123"
}
```

#### Create Booking
`POST /bookings`
```json
{
  "roomId": "room_id",
  "checkIn": "2026-04-20",
  "checkOut": "2026-04-23"
}
```
Response:
```json
{
  "id": "...",
  "bookingId": "uuid",
  "userId": "...",
  "roomId": "...",
  "checkIn": "2026-04-20",
  "checkOut": "2026-04-23",
  "totalPrice": 7500
}
```

### Swagger Testing
- Start backend and open: `http://localhost:8080/swagger-ui.html`

---

## Folder Structure (GitHub Ready)

```text
Hotel-Booking-App/
  src/main/java/com/hotel/Hotel_Booking_App/
    config/
    controller/
    dto/
    exception/
    model/
    repository/
    security/
    service/
  src/main/resources/application.properties
  pom.xml
  frontend/
    src/
      components/
      pages/
      services/
    package.json
    vite.config.js
    tailwind.config.js
```

## Setup Instructions (VS Code)

### Prerequisites
- Java 21
- Maven wrapper (included)
- Node.js 18+
- MongoDB running

### Run Backend
```bash
./mvnw spring-boot:run
```
(Windows PowerShell)
```powershell
.\mvnw spring-boot:run
```

### Run Frontend
```bash
cd frontend
npm install
npm run dev
```

### Build Verification
- Backend compile verified: `mvnw -DskipTests compile`
- Frontend build verified: `npm run build`

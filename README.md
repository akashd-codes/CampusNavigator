# CampusNavigator — Smart Indoor Campus Navigation

A runnable full-stack starter application for simulated indoor navigation at **BMS College of Engineering, Bengaluru**. The included PJ Block floor layouts and coordinates are configurable sample data and **are not representations of the college's verified physical layout**.

## Architecture
- `frontend/`: React + Vite, React Router, Axios, Lucide, SVG floor maps
- `backend/`: Java 17, Spring Boot 3, Spring Security, JWT, Spring Data MongoDB
- MongoDB collections: `users`, `buildings`, `floors`, `locations`, `navigation_nodes`, `navigation_edges`, `faculties`

## Prerequisites
- Java 17+
- Maven 3.9+
- Node.js 20+
- MongoDB local or Atlas

## Windows PowerShell setup

1. Start MongoDB locally (or create an Atlas database).
2. Copy environment templates:
   ```powershell
   Copy-Item backend\.env.example backend\.env
   Copy-Item frontend\.env.example frontend\.env
   ```
3. Edit `backend\.env` and set `MONGODB_URI` and a long random `JWT_SECRET` (at least 32 characters). Spring Boot imports this file on startup. For local MongoDB, the default URI is suitable.
4. Open terminal 1:
   ```powershell
   cd backend
   mvn spring-boot:run
   ```
5. Open terminal 2:
   ```powershell
   cd frontend
   npm install
   npm run dev
   ```
6. Open http://localhost:5173. API runs at http://localhost:8080.

The backend loads sample PJ Block data on first startup when the collections are empty. Sample users are not created with a known password. Register a student from the UI. To create the first admin, register normally and promote the user directly in MongoDB:
```javascript
use campusnavigator
db.users.updateOne({email:"your-email@example.com"}, {$set:{role:"ADMIN"}})
```
Do this only for a trusted account. Never expose database credentials or JWT secrets in frontend code.

## Features
- Student registration/login, BCrypt password hashing, JWT bearer authentication
- Faculty directory with department, designation, cabin location, office hours and admin-maintained availability
- Student/admin role enforcement in backend and protected frontend routes
- Admin CRUD for buildings, floors, locations, navigation nodes, edges, and users
- Weighted graph navigation using Dijkstra in Java
- Multi-floor lift/stair transitions, avoid-stairs preference, distance/time estimates, text directions
- SVG floor plans, highlighted path, simulated animated marker, floor switching, play/pause/replay/reset
- Sample seed data, validation, centralized API error handling, unit/integration tests

## Important
This is **simulated navigation**. The marker animates along configured graph coordinates; it does not use GPS, BLE, Wi-Fi positioning, camera tracking, or physical-device localization. Replace the sample layout with surveyed floor plans and verified coordinates before real deployment.

## API overview
- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/auth/me`
- `GET /api/locations`
- `GET /api/locations/{id}`
- `POST /api/navigation/route` body: `{ "startNodeId":"...", "destinationNodeId":"...", "avoidStairs":false }`
- Admin CRUD: `/api/admin/{buildings|floors|locations|nodes|edges|faculties|users}`
- Faculty directory: `GET /api/faculties`; faculty CRUD: `/api/admin/faculties`

All admin endpoints require `ROLE_ADMIN`. All non-auth APIs require a valid JWT.

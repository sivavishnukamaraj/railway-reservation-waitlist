# Railway Reservation & Waitinglist Management System

A menu-driven Java console application that demonstrates basic railway ticket
booking with **CONFIRMED** and **WAITING LIST** statuses.

> **Academic project** – SIWS College, Mumbai · Dept. of Information Technology  
> **Student:** Siva Vishnu Udaya · **Roll No:** 18054 · **Class:** SYIT · **Year:** 2026–2027  
> **Guide:** Prof. Prathamesh

⚠️ This is a learning demo. It is **not** connected to Indian Railways, live
timetables, real seat inventory, or payment services. Train data and seat
counts are sample values only.

## Features
- View sample trains with remaining seats
- Book a ticket with validation (train number, non-empty name, age 1–120)
- Auto-generated booking IDs (`RS1001`, `RS1002`, …)
- Seat available → `CONFIRMED` (seat count reduces); none left → `WAITING LIST`
- View all bookings and search by booking ID (case-insensitive)
- Safe numeric input handling (re-prompts on invalid input)

## Project Structure
```
railway-reservation-waitinglist-system/
├── src/RailwayReservationSystem.java   # Main source code
├── docs/Project_Documentation.pdf      # Full project report
├── sample-output/                      # Sample run output
├── run_demo.sh                         # Runs a scripted demo (Linux/macOS)
├── .gitignore
├── LICENSE
└── README.md
```

## Requirements
- JDK 8 or later
- Any terminal / command prompt

## Compile & Run
```bash
cd src
javac RailwayReservationSystem.java
java RailwayReservationSystem
```

## Sample Session
```
=== RAILWAY RESERVATION & WAITINGLIST SYSTEM ===
1. View trains
2. Book ticket
3. View all bookings
4. Search booking by ID
5. Exit
Enter choice: 2
Enter train number: 12601
Passenger name: Arun Kumar
Passenger age: 20

--- BOOKING RESULT ---
Booking ID : RS1001
Status     : CONFIRMED
```
See `sample-output/demo_run.txt` for a full run including a waiting-list case.

## Limitations
Data lives in memory only (lost on exit). No cancellation, waiting-list
promotion, authentication, payments or database.

## Future Scope
MySQL/file persistence, cancellation and history, automatic waiting-list
promotion, GUI, login, and authorised railway data integration.

## License
MIT – see [LICENSE](LICENSE).

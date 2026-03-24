# Smart Attendance System (QR Based)

A professional full-stack web application for automated attendance tracking using dynamic QR codes.

## Features
- **Admin Dashboard**: Manage students, classes, and generate time-limited QR codes.
- **Student Module**: Register, login, and scan QR codes to mark attendance.
- **Dynamic QR Codes**: Sessions expire after a set duration to prevent misuse.
- **Excel Reports**: Download attendance records in `.xlsx` format.
- **Real-time Analytics**: View history and attendance status.

## Technology Stack
- **Backend**: Java 17, Spring Boot 3, Spring Data JPA
- **Frontend**: HTML, CSS, JavaScript, Bootstrap 5
- **Database**: MySQL 8
- **Libraries**: 
  - `ZXing` (QR Code Generation)
  - `Instascan` (Browser-based Scanning)
  - `Apache POI` (Excel Export)

## Setup Instructions

### 1. Database Setup
- Install MySQL if not already installed.
- Create a database named `smart_attendance`.
- You can run the script in `src/main/resources/DatabaseSchema.sql` to initialize tables and mock data.
- Update `src/main/resources/application.properties` with your MySQL username and password.

### 2. Backend Setup
- Ensure you have Maven installed.
- Open the project in your IDE (IntelliJ/Eclipse/VS Code).
- Run the command:
  ```bash
  mvn clean install
  mvn spring-boot:run
  ```
- The server will start at `http://localhost:8080`.

### 3. Usage
- **Login**:
  - **Admin**: Username: `admin`, Password: `admin123`
  - **Student**: Email: `john@example.com`, Password: `pass123`
- **Mark Attendance**:
  - Admin generates a QR code from the dashboard.
  - Student scans the QR code using the "Scan QR Code" button while a session is active.

## Project Structure
```
smart-attendance-system/
├── src/
│   ├── main/
│   │   ├── java/com/smartattendance/core/
│   │   │   ├── config/      # Configuration & Mock Data
│   │   │   ├── controller/  # REST APIs
│   │   │   ├── entity/      # JPA Entities
│   │   │   ├── repository/  # Database Repositories
│   │   │   └── service/     # Business Logic (QR, Auth, Reports)
│   │   └── resources/
│   │       ├── static/      # Frontend (HTML, CSS, JS)
│   │       └── application.properties
└── pom.xml
```
# student_attandence

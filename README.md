Smart Campus API

A RESTful API built with JAX-RS (Jersey) for managing campus rooms and sensors.

Technology Stack
- Java 11
- JAX-RS (Jersey 3.1.3)
- Grizzly HTTP Server
- Maven

How to Build and Run

 Prerequisites
- Java 11+
- Maven
- NetBeans IDE

 Steps
1. Clone the repository:

git clone https://github.com/MewanyaN05/smart-campus-api.git

2. Open project in NetBeans
3. Run Clean and Build
4. Run Project (F6)
5. Server starts at: http://localhost:8081/api/v1

 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/v1 | API Discovery |
| GET | /api/v1/rooms | Get all rooms |
| POST | /api/v1/rooms | Create a room |
| GET | /api/v1/rooms/{id} | Get a room |
| DELETE | /api/v1/rooms/{id} | Delete a room |
| GET | /api/v1/sensors | Get all sensors |
| POST | /api/v1/sensors | Create a sensor |
| GET | /api/v1/sensors?type=CO2 | Filter sensors |
| GET | /api/v1/sensors/{id}/readings | Get readings |
| POST | /api/v1/sensors/{id}/readings | Add reading |


 Sample curl Commands

1. Get API Info

curl http://localhost:8081/api/v1


 2. Create a Room

curl -X POST http://localhost:8081/api/v1/rooms \
-H "Content-Type: application/json" \
-d "{\"id\":\"LIB-301\",\"name\":\"Library\",\"capacity\":50}"

 3. Get All Rooms

curl http://localhost:8081/api/v1/rooms


 4. Create a Sensor

curl -X POST http://localhost:8081/api/v1/sensors \
-H "Content-Type: application/json" \
-d "{\"id\":\"TEMP-001\",\"type\":\"Temperature\",\"status\":\"ACTIVE\",\"currentValue\":22.5,\"roomId\":\"LIB-301\"}"


5. Add a Sensor Reading

curl -X POST http://localhost:8081/api/v1/sensors/TEMP-001/readings \
-H "Content-Type: application/json" \
-d "{\"id\":\"READ-001\",\"timestamp\":1712345678000,\"value\":24.5}"

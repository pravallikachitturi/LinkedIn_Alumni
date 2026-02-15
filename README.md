📘 LinkedIn Alumni Search Backend
📌 Overview

LinkedIn Alumni Search Backend is a Spring Boot application that allows users to search alumni profiles based on:

University

Designation

Passout Year

The system integrates with PhantomBuster’s LinkedIn Search Export API to fetch real-time data and stores results in a database for persistence and fallback retrieval.

🏗 Architecture

Layered Architecture (Clean Backend Design):

Controller Layer
        ↓
Service Layer
        ↓
External Integration (PhantomBuster API)
        ↓
JSON Parsing
        ↓
Database Persistence (JPA Repository)
        ↓
Fallback Retrieval

🚀 Features

REST API for alumni search

Integration with PhantomBuster API

JSON response parsing using Jackson

Data persistence using Spring Data JPA

Graceful fallback mechanism

Clean DTO usage

Layered architecture

Environment-based configuration

Secure secret handling

🔗 API Endpoints
1️⃣ Search Alumni

POST /api/alumni/search

Request Body:

{
  "university": "University of XYZ",
  "designation": "Software Engineer",
  "passoutYear": 2020
}


Behavior:

Triggers PhantomBuster agent

Parses API response

Saves results to DB

Returns structured response

If Phantom execution fails → Falls back to stored DB results

2️⃣ Get All Stored Alumni

GET /api/alumni/all

Returns all alumni stored in database.

🔐 Environment Configuration

This project does NOT hardcode secrets.

You must configure the following:
set DB_PASSWORD=yourpassword
set PHANTOM_API_KEY=yourkey
set PHANTOM_AGENT_ID=youragentid

phantombuster.api.key=YOUR_API_KEY
phantombuster.api.url=https://api.phantombuster.com/api/v2/agents/launch
phantombuster.fetch.url=https://api.phantombuster.com/api/v2/containers/fetch-output


These values can be provided via:

application.properties

Environment variables

System environment config

⚠️ API keys are intentionally excluded from version control.

⚠️ Important Note on PhantomBuster Integration

This project integrates with PhantomBuster's LinkedIn Search Export agent.

Successful execution depends on:

Valid LinkedIn session cookie

Proper Phantom configuration

Active Phantom subscription

Available monthly quota

LinkedIn search limits

If Phantom returns:

exitCode != 0


The system automatically triggers a fallback mechanism:

✔ Fetches existing alumni data from database
✔ Prevents application crash
✔ Maintains API availability

This ensures fault tolerance and service continuity.

🛡 Fallback Strategy

If Phantom execution fails (due to quota, missing cookie, or authentication issues):

System logs Phantom response

Skips parsing

Returns previously stored results from DB

Does not crash the API

This design demonstrates resilience and production-grade handling of external API dependencies.

🗃 Database

Uses:

Spring Data JPA

Hibernate

Relational database (H2/MySQL configurable)

Stores:

Name

Current Role

University

Location

Headline

Passout Year

🛠 Technologies Used

Java 17

Spring Boot

Spring Web

Spring Data JPA

Jackson

Lombok

RestTemplate

PhantomBuster API

H2 / MySQL

📂 Project Structure
controller/
service/
repository/
entity/
dto/
config/


Clean separation of concerns maintained.

🧪 Testing

APIs tested using:

Postman
APIs :
## API Endpoints

### 1. Search Alumni (Triggers PhantomBuster)

POST /api/alumni/search

Sample Request Body:
{
  "university": "IIT Madras",
  "designation": "Software Engineer",
  "passoutYear": 2022
}

Description:
Triggers PhantomBuster agent, fetches alumni profiles,
stores them in PostgreSQL, and returns results.


### 2. Get All Alumni

GET /api/alumni/all

Description:
Returns all stored alumni records from the database.


📌 Design Highlights

✔ Clean layered architecture
✔ DTO-based API responses
✔ External API integration
✔ Error handling
✔ Fallback mechanism
✔ Secrets externalized
✔ Production-ready structure

🔮 Future Improvements

Async execution with polling

Retry mechanism with backoff

Swagger documentation

Caching layer

Role-based authentication

Dockerization

🧠 Engineering Considerations

PhantomBuster is an external dependency with platform-level constraints (LinkedIn limits, cookie expiration, subscription quota).

This project is built with defensive programming principles to ensure:

Reliability

Stability

Scalability

Secure configuration management

👩‍💻 Author

Pravallika Chitturi
Java Backend Developer


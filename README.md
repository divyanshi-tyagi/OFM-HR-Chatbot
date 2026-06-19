# Offline HR Assistant Chatbot for Ordnance Factory Muradnagar

## Project Overview

The Offline HR Assistant Chatbot is an internship project developed for Ordnance Factory Muradnagar. The chatbot provides employees and interns with quick access to HR-related information without requiring an internet connection.

The system uses a local knowledge base stored in JSON format and a Java Spring Boot backend to process user queries and provide relevant responses.

---

## Objectives

* Provide instant HR assistance to employees and interns.
* Reduce dependency on manual HR support for common queries.
* Enable completely offline operation.
* Offer a user-friendly chatbot interface.
* Store chat history locally for future reference.

---

## Key Features

### Chatbot Features

* Offline operation (No Internet Required)
* HR FAQ Knowledge Base
* Exact Question Matching
* Keyword-Based Matching
* Similarity-Based Matching
* Intelligent Fallback Responses
* Typing Animation
* Message Timestamps
* Local Chat History Storage
* Export Chat History to Text File

### User Interface Features

* Modern ChatGPT-style Interface
* Professional Defense Theme
* Ordnance Factory Logo Integration
* Dark Mode / Light Mode Toggle
* Sidebar Navigation
* FAQ Quick Buttons
* Search Functionality
* Mobile Responsive Design

---

## Technology Stack

### Frontend

* HTML5
* CSS3
* Vanilla JavaScript

### Backend

* Java 17
* Spring Boot
* Maven

### Data Storage

* JSON File Based Knowledge Base

---

## Project Structure

src/main/

├── java/

│   └── com/ofm/hrassistant/

│       ├── config/

│       ├── controller/

│       ├── model/

│       ├── service/

│       ├── util/

│       └── HrAssistantApplication.java

│

├── resources/

│   ├── data/

│   │   └── faqs.json

│   ├── static/

│   │   ├── images/

│   │   │   └── logo.png

│   │   ├── index.html

│   │   ├── style.css

│   │   └── script.js

│   │

│   └── application.properties

---

## Working of the System

### Level 1 – Exact Match

The chatbot first checks whether the user's question exactly matches a stored FAQ.

### Level 2 – Keyword Match

If no exact match is found, the chatbot searches using predefined keywords.

### Level 3 – Similarity Match

The chatbot compares the user query with stored questions and finds the closest match.

### Level 4 – Fallback Response

If no suitable answer is found, the chatbot provides a default response and asks the user to contact HR.

---

## Sample Questions

* How many casual leaves do I get?
* What is earned leave?
* How can I apply for medical leave?
* What are office timings?
* How do I obtain an internship certificate?
* How can I get a No Objection Certificate?
* What is Provident Fund?
* How can I claim medical reimbursement?

---

## Installation Steps

### Prerequisites

* Java 17
* Maven
* VS Code or IntelliJ IDEA

### Clone/Open Project

Open the project folder in your IDE.

### Build Project

mvn clean install

### Run Project

mvn spring-boot:run

### Open Application

http://localhost:8080

---

## Screenshots

Add screenshots of:

1. Home Screen
2. Chat Interface
3. Dark Mode
4. FAQ Suggestions
5. Export Chat Feature

---

## Future Enhancements

* Database Integration (MySQL)
* Admin Dashboard
* Voice-Based Queries
* User Authentication
* Advanced NLP Processing
* Department-wise Knowledge Base
* PDF Export Support

---

## Benefits

* Fast HR Information Access
* Reduced HR Workload
* Offline Availability
* Easy Maintenance
* User-Friendly Interface

---

## Conclusion

The Offline HR Assistant Chatbot successfully provides HR-related information through a simple and efficient chatbot interface. The system operates entirely offline, making it suitable for secure organizational environments such as Ordnance Factory Muradnagar.

---

## Developer

Internship Project

Offline HR Assistant Chatbot

Ordnance Factory Muradnagar

Developed using Java Spring Boot, HTML, CSS, JavaScript, and JSON.

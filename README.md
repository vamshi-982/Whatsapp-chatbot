
# WhatsApp Chatbot Backend Simulation

### Jarurat Care – Java Developer Internship Assignment

This project is a simple backend service that mimics how a WhatsApp chatbot works. It receives messages via an API, processes them, and returns appropriate responses based on predefined logic.

---

## Tech Stack

* Java 17
* Spring Boot
* Maven

---

## About the Project

The idea behind this project is to simulate a basic chatbot system. When a message is sent to the API, the backend checks the content and replies accordingly (like “Hi” → greeting response).

It also logs incoming messages, which helps in understanding how requests are being handled.

---

## Project Structure

```
whatsapp-chatbot/
├── controller/       -> Handles incoming API requests
├── model/            -> Request & response classes
├── service/          -> Core chatbot logic
├── resources/        -> Config files
├── test/             -> Unit tests
```

---

## How to Run

Make sure you have Java and Maven installed.

```bash
git clone https://github.com/YOUR_USERNAME/whatsapp-chatbot.git
cd whatsapp-chatbot

mvn clean install
mvn spring-boot:run
```

Once started, the app will run on:

```
http://localhost:8080
```

---

## How to Test

You can test the API using curl or Postman.

### Example Request

```bash
curl -X POST http://localhost:8080/webhook \
-H "Content-Type: application/json" \
-d '{"from": "919876543210", "message": "Hi", "timestamp": "2026-03-25T10:00:00"}'
```

---

## Sample Response

```json
{
  "status": "success",
  "to": "919876543210",
  "reply": "Hello! 👋 How can I help you today?",
  "originalMessage": "Hi"
}
```

---

## Supported Messages

Some basic inputs the bot understands:

* Hi / Hello
* Bye / Goodbye
* Help
* Hours
* Location
* Contact
* Thanks

If something else is sent, it returns a default fallback message.


## Author

Submitted as part of the Jarurat Care Java Developer Internship assignment.


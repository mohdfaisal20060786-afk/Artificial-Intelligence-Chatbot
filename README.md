# Artificial Intelligence Chatbot

A Java-based Artificial Intelligence Chatbot developed using Java Swing, Natural Language Processing (NLP) techniques, rule-based response matching, and MySQL database integration.

The chatbot interacts with users in real time, understands basic text queries through NLP preprocessing, and provides relevant answers using a predefined FAQ database.

## Features

- Interactive chatbot GUI using Java Swing
- Real-time text-based communication
- NLP text cleaning and preprocessing
- Tokenization and stopword removal
- Basic stemming technique
- Keyword-based matching and scoring
- Rule-based FAQ response system
- MySQL database integration
- Chat history storage
- Predefined frequently asked questions

## Technologies Used

- Java
- Java Swing
- Natural Language Processing (NLP)
- MySQL
- JDBC
- MySQL Connector/J
- Visual Studio Code
- MySQL Workbench

## Project Structure

```text
Artificial-Intelligence-Chatbot/
│
├── src/
│   ├── Main.java
│   ├── DBConnection.java
│   ├── NLPProcessor.java
│   ├── ChatbotService.java
│   └── ChatbotGUI.java
│
├── lib/
│   └── mysql-connector-j.jar
│
├── screenshots/
│   ├── chatbot-home.png
│   ├── chatbot-conversation.png
│   ├── faq-data.png
│   └── chat-history.png
│
├── README.md
└── .gitignore
```

## Database Structure

Database Name: `chatbot_db`

Tables:

1. `faqs` – Stores frequently asked questions, answers, and keywords.
2. `chat_history` – Stores user messages and chatbot responses with timestamps.

## NLP Techniques

- Text normalization and cleaning
- Tokenization
- Stopword removal
- Basic suffix-based stemming
- Keyword matching and similarity scoring

## How to Run

### 1. Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### 2. Configure MySQL

- Start MySQL Server.
- Create the `chatbot_db` database.
- Create the `faqs` and `chat_history` tables.
- Insert the FAQ records.

### 3. Configure Database Credentials

Set the following environment variables in PowerShell:

```powershell
$env:DB_USER = 'root'
$env:DB_PASSWORD = 'YOUR_MYSQL_PASSWORD'
```

### 4. Compile Java Files

```powershell
javac -cp "lib/*" -d out src/*.java
```

### 5. Test Database Connection

```powershell
java -cp "out;lib/*" DBConnection
```

### 6. Run the Application

```powershell
java -cp "out;lib/*" Main
```

## Screenshots

### Chatbot Home
![Chatbot Home](screenshots/chatbot-home.png)

### Chatbot Conversation
![Chatbot Conversation](screenshots/chatbot-conversation.png)

### FAQ Database
![FAQ Data](screenshots/faq-data.png)

### Chat History
![Chat History](screenshots/chat-history.png)

## Learning Outcomes

Through this project, I gained practical experience in:

- Java GUI application development
- Database connectivity using JDBC
- Basic NLP implementation
- Rule-based chatbot logic
- SQL queries and data persistence
- Real-time user interaction

## Developer

**Muhammad Faisal**  
B.Tech Computer Science and Engineering

